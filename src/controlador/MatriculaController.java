/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import modelo.Estudante;
import modelo.Matricula;
import modelo.Turma;
import persistencia.MatriculaDao;
import persistencia.PessoaDao;
import persistencia.TurmaDao;

/**
 *
 * @author Pichau
 */
public class MatriculaController {
    
    private final MatriculaDao matriculaDao = new MatriculaDao();
    private final TurmaDao turmaDao = new TurmaDao();
    private final PessoaDao pessoaDao = new PessoaDao();

    private final DateTimeFormatter formatoData = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    // REGISTRA a operacao: liga um Estudante a uma Turma, com data
    public void matricular(Estudante estudante, Turma turmaSelecionada, String dataTexto) {
        if (estudante == null) {
            throw new IllegalArgumentException("Selecione o estudante.");
        }
        if (turmaSelecionada == null) {
            throw new IllegalArgumentException("Selecione a turma.");
        }
        LocalDate data = converterData(dataTexto);
        if (data.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("A data da matrícula não pode ser no futuro.");
        }

        try {
            // busca a turma de novo no banco para ter as vagas atualizadas
            Turma turma = turmaDao.buscarPorId(turmaSelecionada.getId());
            if (turma == null) {
                throw new IllegalArgumentException("Turma não encontrada.");
            }

            // BLOQUEIO de operacoes invalidas
            if (turma.isLotada()) {
                throw new IllegalArgumentException("Essa turma está lotada. Escolha outra turma.");
            }
            if (matriculaDao.existeMatriculaAtiva(estudante.getId(), turma.getId())) {
                throw new IllegalArgumentException("Esse estudante já está matriculado nessa turma.");
            }

            Matricula matricula = new Matricula(estudante, turma, data);
            matriculaDao.inserir(matricula);

            // atualiza a situacao da entidade principal (ocupa uma vaga)
            turma.setVagasOcupadas(turma.getVagasOcupadas() + 1);
            turmaDao.atualizar(turma);

        } catch (SQLException e) {
            System.out.println("[ERRO] " + e.getMessage());
            throw new RuntimeException("Não foi possível registrar a matrícula. Verifique a conexão com o banco.");
        }
    }

    // ENCERRA a operacao  e libera a vaga
    public void encerrarMatricula(int idMatricula) {
        try {
            Matricula matricula = matriculaDao.buscarPorId(idMatricula);
            if (matricula == null) {
                throw new IllegalArgumentException("Matrícula não encontrada.");
            }
            if (!matricula.isAtiva()) {
                throw new IllegalArgumentException("Essa matrícula já foi encerrada.");
            }

            matriculaDao.encerrar(idMatricula, LocalDate.now());

            // atualiza a situacao da entidade principal (libera uma vaga)
            Turma turma = turmaDao.buscarPorId(matricula.getTurma().getId());
            turma.setVagasOcupadas(turma.getVagasOcupadas() - 1);
            turmaDao.atualizar(turma);

        } catch (SQLException e) {
            System.out.println("[ERRO] " + e.getMessage());
            throw new RuntimeException("Não foi possível encerrar a matrícula. Verifique a conexão com o banco.");
        }
    }

    public List<Matricula> listarMatriculas() {
        try {
            return matriculaDao.listar();
        } catch (SQLException e) {
            System.out.println("[ERRO] " + e.getMessage());
            throw new RuntimeException("Não foi possível carregar as matrículas. Verifique a conexão com o banco.");
        }
    }

    // usados para preencher os combos da tela de matriculas
    public List<Estudante> listarEstudantes() {
        try {
            return pessoaDao.listarEstudantes();
        } catch (SQLException e) {
            System.out.println("[ERRO] " + e.getMessage());
            throw new RuntimeException("Não foi possível carregar os estudantes. Verifique a conexão com o banco.");
        }
    }

    public List<Turma> listarTurmas() {
        try {
            return turmaDao.listar();
        } catch (SQLException e) {
            System.out.println("[ERRO] " + e.getMessage());
            throw new RuntimeException("Não foi possível carregar as turmas. Verifique a conexão com o banco.");
        }
    }

    // transforma LocalDate em texto dd/MM/yyyy para mostrar na tela
    public String formatarData(LocalDate data) {
        if (data == null) {
            return "-";
        }
        return data.format(formatoData);
    }

    private LocalDate converterData(String dataTexto) {
        try {
            return LocalDate.parse(dataTexto.trim(), formatoData);
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("Data inválida. Use o formato dd/mm/aaaa, por exemplo 09/12/2026.");
        }
    }
    
}
