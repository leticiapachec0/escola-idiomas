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
import java.util.ArrayList;
import java.util.List;
import modelo.Professor;
import modelo.Turma;

/**
 *
 * @author Pichau
 */
public class TurmaDao {
    
    // SELECT com JOIN: junta a turma com os dados do professor dela
    private static final String SELECT_TURMAS =
          "SELECT t.id, t.idioma, t.nivel, t.horario, t.capacidade, t.vagas_ocupadas, "
        + "p.id AS id_professor, p.nome AS nome_professor, p.cpf AS cpf_professor, "
        + "p.idioma AS idioma_professor "
        + "FROM turmas t JOIN pessoas p ON t.id_professor = p.id ";

    public void inserir(Turma turma) throws SQLException {
        String sql = "INSERT INTO turmas (idioma, nivel, horario, capacidade, vagas_ocupadas, id_professor) "
                   + "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection c = ConexaoBD.conectar();
             PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, turma.getIdioma());
            ps.setString(2, turma.getNivel());
            ps.setString(3, turma.getHorario());
            ps.setInt(4, turma.getCapacidade());
            ps.setInt(5, turma.getVagasOcupadas());
            ps.setInt(6, turma.getProfessor().getId());
            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    turma.setId(rs.getInt(1));
                }
            }
        }
    }

    public List<Turma> listar() throws SQLException {
        List<Turma> turmas = new ArrayList<>();
        String sql = SELECT_TURMAS + "ORDER BY t.idioma, t.nivel";

        try (Connection c = ConexaoBD.conectar();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                turmas.add(criarTurma(rs));
            }
        }
        return turmas;
    }

    public List<Turma> buscarPorIdioma(String texto) throws SQLException {
        List<Turma> turmas = new ArrayList<>();
        String sql = SELECT_TURMAS + "WHERE t.idioma LIKE ? ORDER BY t.idioma, t.nivel";

        try (Connection c = ConexaoBD.conectar();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, "%" + texto + "%");

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    turmas.add(criarTurma(rs));
                }
            }
        }
        return turmas;
    }

    public Turma buscarPorId(int id) throws SQLException {
        String sql = SELECT_TURMAS + "WHERE t.id = ?";

        try (Connection c = ConexaoBD.conectar();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return criarTurma(rs);
                }
            }
        }
        return null;
    }

    public void atualizar(Turma turma) throws SQLException {
        String sql = "UPDATE turmas SET idioma = ?, nivel = ?, horario = ?, capacidade = ?, "
                   + "vagas_ocupadas = ?, id_professor = ? WHERE id = ?";

        try (Connection c = ConexaoBD.conectar();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, turma.getIdioma());
            ps.setString(2, turma.getNivel());
            ps.setString(3, turma.getHorario());
            ps.setInt(4, turma.getCapacidade());
            ps.setInt(5, turma.getVagasOcupadas());
            ps.setInt(6, turma.getProfessor().getId());
            ps.setInt(7, turma.getId());
            ps.executeUpdate();
        }
    }

    public void remover(int id) throws SQLException {
        String sql = "DELETE FROM turmas WHERE id = ?";

        try (Connection c = ConexaoBD.conectar();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    // Transforma a linha atual do ResultSet em um objeto Turma (com o Professor dentro)
    private Turma criarTurma(ResultSet rs) throws SQLException {
        Professor professor = new Professor(
                rs.getInt("id_professor"),
                rs.getString("nome_professor"),
                rs.getString("cpf_professor"),
                rs.getString("idioma_professor"));

        return new Turma(
                rs.getInt("id"),
                rs.getString("idioma"),
                rs.getString("nivel"),
                rs.getString("horario"),
                rs.getInt("capacidade"),
                rs.getInt("vagas_ocupadas"),
                professor);
    }
    
    
    
}
