/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.sql.SQLException;
import java.util.List;
import modelo.Professor;
import modelo.Turma;
import persistencia.PessoaDao;
import persistencia.TurmaDao;

/**
 *
 * @author Pichau
 */
public class TurmaController {
    
    private final TurmaDao turmaDao = new TurmaDao();
    private final PessoaDao pessoaDao = new PessoaDao();

    public void cadastrarTurma(String idioma, String nivel, String horario,
                               String capacidadeTexto, Professor professor) {
        validarCampos(idioma, horario, professor);
        int capacidade = converterCapacidade(capacidadeTexto);

        Turma turma = new Turma(idioma.trim(), nivel, horario.trim(), capacidade, professor);
        try {
            turmaDao.inserir(turma);
        } catch (SQLException e) {
            System.out.println("[ERRO] " + e.getMessage());
            throw new RuntimeException("Não foi possível salvar a turma. Verifique a conexão com o banco.");
        }
    }

    public void atualizarTurma(int id, String idioma, String nivel, String horario,
                               String capacidadeTexto, Professor professor) {
        validarCampos(idioma, horario, professor);
        int capacidade = converterCapacidade(capacidadeTexto);

        try {
            // busca a turma no banco para manter as vagas ja ocupadas
            Turma turma = turmaDao.buscarPorId(id);
            if (turma == null) {
                throw new IllegalArgumentException("Turma não encontrada.");
            }
            if (capacidade < turma.getVagasOcupadas()) {
                throw new IllegalArgumentException("A capacidade não pode ser menor que o número de "
                        + "estudantes já matriculados (" + turma.getVagasOcupadas() + ").");
            }

            turma.setIdioma(idioma.trim());
            turma.setNivel(nivel);
            turma.setHorario(horario.trim());
            turma.setCapacidade(capacidade);
            turma.setProfessor(professor);
            turmaDao.atualizar(turma);
        } catch (SQLException e) {
            System.out.println("[ERRO] " + e.getMessage());
            throw new RuntimeException("Não foi possível atualizar a turma. Verifique a conexão com o banco.");
        }
    }

    public void excluirTurma(int id) {
        try {
            turmaDao.remover(id);
        } catch (SQLException e) {
            System.out.println("[ERRO] " + e.getMessage());
            if (e.getErrorCode() == 1451) { // 1451 = turma usada na tabela matriculas
                throw new IllegalArgumentException(
                    "Essa turma não pode ser excluída porque tem matrículas registradas.");
            }
            throw new RuntimeException("Não foi possível excluir a turma. Verifique a conexão com o banco.");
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

    public List<Turma> buscarTurmas(String idioma) {
        if (idioma == null || idioma.trim().isEmpty()) {
            return listarTurmas();
        }
        try {
            return turmaDao.buscarPorIdioma(idioma.trim());
        } catch (SQLException e) {
            System.out.println("[ERRO] " + e.getMessage());
            throw new RuntimeException("Não foi possível fazer a busca. Verifique a conexão com o banco.");
        }
    }

    // usado para preencher o combo de professores na tela de turmas
    public List<Professor> listarProfessores() {
        try {
            return pessoaDao.listarProfessores();
        } catch (SQLException e) {
            System.out.println("[ERRO] " + e.getMessage());
            throw new RuntimeException("Não foi possível carregar os professores. Verifique a conexão com o banco.");
        }
    }

    // ---------- validacoes ----------

    private void validarCampos(String idioma, String horario, Professor professor) {
        if (idioma == null || idioma.trim().isEmpty()) {
            throw new IllegalArgumentException("Informe o idioma da turma.");
        }
        if (horario == null || horario.trim().isEmpty()) {
            throw new IllegalArgumentException("Informe o horário da turma.");
        }
        if (professor == null) {
            throw new IllegalArgumentException("Selecione o professor da turma. "
                    + "Se a lista estiver vazia, cadastre um professor primeiro.");
        }
    }

    private int converterCapacidade(String capacidadeTexto) {
        int capacidade;
        try {
            capacidade = Integer.parseInt(capacidadeTexto.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("A capacidade deve ser um número inteiro.");
        }
        if (capacidade <= 0) {
            throw new IllegalArgumentException("A capacidade deve ser maior que zero.");
        }
        return capacidade;
    }
    
}
