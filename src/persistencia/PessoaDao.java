/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package persistencia;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;
import modelo.Estudante;
import modelo.Pessoa;
import modelo.Professor;

public class PessoaDao {

    public void inserir(Pessoa pessoa) throws SQLException {
        String sql = "INSERT INTO pessoas (nome, cpf, tipo, nivel, idioma) VALUES (?, ?, ?, ?, ?)";

        try (Connection c = ConexaoBD.conectar();
             PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, pessoa.getNome());
            ps.setString(2, pessoa.getCpf());
            preencherTipo(ps, pessoa, 3);
            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    pessoa.setId(rs.getInt(1));
                }
            }
        }
    }

    public List<Pessoa> listar() throws SQLException {
        String sql = "SELECT id, nome, cpf, tipo, nivel, idioma FROM pessoas ORDER BY nome";
        return executarConsulta(sql, null);
    }

    public List<Pessoa> buscarPorNome(String texto) throws SQLException {
        String sql = "SELECT id, nome, cpf, tipo, nivel, idioma FROM pessoas WHERE nome LIKE ? ORDER BY nome";
        return executarConsulta(sql, "%" + texto + "%");
    }

    public List<Estudante> listarEstudantes() throws SQLException {
        List<Estudante> estudantes = new ArrayList<>();
        String sql = "SELECT id, nome, cpf, tipo, nivel, idioma FROM pessoas WHERE tipo = 'ESTUDANTE' ORDER BY nome";

        for (Pessoa p : executarConsulta(sql, null)) {
            estudantes.add((Estudante) p);
        }
        return estudantes;
    }

    public List<Professor> listarProfessores() throws SQLException {
        List<Professor> professores = new ArrayList<>();
        String sql = "SELECT id, nome, cpf, tipo, nivel, idioma FROM pessoas WHERE tipo = 'PROFESSOR' ORDER BY nome";

        for (Pessoa p : executarConsulta(sql, null)) {
            professores.add((Professor) p);
        }
        return professores;
    }

    public void atualizar(Pessoa pessoa) throws SQLException {
        String sql = "UPDATE pessoas SET nome = ?, cpf = ?, tipo = ?, nivel = ?, idioma = ? WHERE id = ?";

        try (Connection c = ConexaoBD.conectar();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, pessoa.getNome());
            ps.setString(2, pessoa.getCpf());
            preencherTipo(ps, pessoa, 3);
            ps.setInt(6, pessoa.getId());
            ps.executeUpdate();
        }
    }

    public void remover(int id) throws SQLException {
        String sql = "DELETE FROM pessoas WHERE id = ?";

        try (Connection c = ConexaoBD.conectar();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    // Preenche as colunas tipo, nivel e idioma conforme o tipo do objeto
    
    private void preencherTipo(PreparedStatement ps, Pessoa pessoa, int posicao) throws SQLException {
        if (pessoa instanceof Estudante e) {
            ps.setString(posicao, "ESTUDANTE");
            ps.setString(posicao + 1, e.getNivel());
            ps.setNull(posicao + 2, Types.VARCHAR);
        } else if (pessoa instanceof Professor p) {
            ps.setString(posicao, "PROFESSOR");
            ps.setNull(posicao + 1, Types.VARCHAR);
            ps.setString(posicao + 2, p.getIdioma());
        }
    }

    // Roda um SELECT e transforma cada linha em Estudante ou Professor
    private List<Pessoa> executarConsulta(String sql, String parametro) throws SQLException {
        List<Pessoa> pessoas = new ArrayList<>();

        try (Connection c = ConexaoBD.conectar();
             PreparedStatement ps = c.prepareStatement(sql)) {

            if (parametro != null) {
                ps.setString(1, parametro);
            }

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    String tipo = rs.getString("tipo");
                    if (tipo.equals("ESTUDANTE")) {
                        pessoas.add(new Estudante(rs.getInt("id"), rs.getString("nome"),
                                rs.getString("cpf"), rs.getString("nivel")));
                    } else {
                        pessoas.add(new Professor(rs.getInt("id"), rs.getString("nome"),
                                rs.getString("cpf"), rs.getString("idioma")));
                    }
                }
            }
        }
        return pessoas;
    }
}