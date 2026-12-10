/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;


import java.sql.SQLException;
import java.util.List;
import modelo.Estudante;
import modelo.Pessoa;
import modelo.Professor;
import persistencia.PessoaDao;
/**
 *
 * @author Pichau
 */

// O controlador recebe o pedido da tela, VALIDA, chama o DAO e devolve o resultado.
// Erros de validacao viram IllegalArgumentException com uma mensagem clara.
// Erros do banco sao mostrados no console e viram uma mensagem amigavel para a tela.

public class PessoaController {
    
    private final PessoaDao pessoaDao = new PessoaDao();

    public void cadastrarEstudante(String nome, String cpf, String nivel) {
        cpf = validarNomeECpf(nome, cpf);
        Estudante estudante = new Estudante(nome.trim(), cpf, nivel);
        try {
            pessoaDao.inserir(estudante);
        } catch (SQLException e) {
            tratarErroAoSalvar(e);
        }
    }

    public void cadastrarProfessor(String nome, String cpf, String idioma) {
        cpf = validarNomeECpf(nome, cpf);
        validarIdioma(idioma);
        Professor professor = new Professor(nome.trim(), cpf, idioma.trim());
        try {
            pessoaDao.inserir(professor);
        } catch (SQLException e) {
            tratarErroAoSalvar(e);
        }
    }

    public void atualizarEstudante(int id, String nome, String cpf, String nivel) {
        cpf = validarNomeECpf(nome, cpf);
        Estudante estudante = new Estudante(id, nome.trim(), cpf, nivel);
        try {
            pessoaDao.atualizar(estudante);
        } catch (SQLException e) {
            tratarErroAoSalvar(e);
        }
    }

    public void atualizarProfessor(int id, String nome, String cpf, String idioma) {
        cpf = validarNomeECpf(nome, cpf);
        validarIdioma(idioma);
        Professor professor = new Professor(id, nome.trim(), cpf, idioma.trim());
        try {
            pessoaDao.atualizar(professor);
        } catch (SQLException e) {
            tratarErroAoSalvar(e);
        }
    }

    public void excluirPessoa(int id) {
        try {
            pessoaDao.remover(id);
        } catch (SQLException e) {
            System.out.println("[ERRO] " + e.getMessage());
            if (e.getErrorCode() == 1451) { // 1451 = registro usado em outra tabela (chave estrangeira)
                throw new IllegalArgumentException(
                    "Essa pessoa não pode ser excluída porque tem matrículas ou turmas ligadas a ela.");
            }
            throw new RuntimeException("Não foi possível excluir. Verifique a conexão com o banco.");
        }
    }

    public List<Pessoa> listarPessoas() {
        try {
            return pessoaDao.listar();
        } catch (SQLException e) {
            System.out.println("[ERRO] " + e.getMessage());
            throw new RuntimeException("Não foi possível carregar as pessoas. Verifique a conexão com o banco.");
        }
    }

    public List<Pessoa> buscarPessoas(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            return listarPessoas();
        }
        try {
            return pessoaDao.buscarPorNome(nome.trim());
        } catch (SQLException e) {
            System.out.println("[ERRO] " + e.getMessage());
            throw new RuntimeException("Não foi possível fazer a busca. Verifique a conexão com o banco.");
        }
    }

    // ---------- validacoes ----------

    // Confere nome e CPF e devolve o CPF so com numeros
    private String validarNomeECpf(String nome, String cpf) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Informe o nome.");
        }
        if (cpf == null) {
            cpf = "";
        }
        cpf = cpf.replace(".", "").replace("-", "").trim();

        if (cpf.length() != 11) {
            throw new IllegalArgumentException("O CPF deve ter 11 números.");
        }
        for (int i = 0; i < cpf.length(); i++) {
            if (!Character.isDigit(cpf.charAt(i))) {
                throw new IllegalArgumentException("O CPF deve conter apenas números.");
            }
        }
        return cpf;
    }

    private void validarIdioma(String idioma) {
        if (idioma == null || idioma.trim().isEmpty()) {
            throw new IllegalArgumentException("Informe o idioma que o professor ensina.");
        }
    }

    private void tratarErroAoSalvar(SQLException e) {
        System.out.println("[ERRO] " + e.getMessage());
        if (e.getErrorCode() == 1062) { // 1062 = valor repetido em campo UNIQUE
            throw new IllegalArgumentException("Já existe uma pessoa cadastrada com esse CPF.");
        }
        throw new RuntimeException("Não foi possível salvar. Verifique a conexão com o banco.");
    }
    
}
