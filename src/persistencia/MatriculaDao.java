/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package persistencia;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import modelo.Estudante;
import modelo.Matricula;
import modelo.Professor;
import modelo.Turma;

/**
 *
 * @author Pichau
 */
public class MatriculaDao {
    
    // JOIN das 3 tabelas: matricula + estudante + turma + professor da turma
    private static final String SELECT_MATRICULAS =
          "SELECT m.id, m.data_matricula, m.data_encerramento, "
        + "e.id AS id_estudante, e.nome AS nome_estudante, e.cpf AS cpf_estudante, e.nivel AS nivel_estudante, "
        + "t.id AS id_turma, t.idioma, t.nivel, t.horario, t.capacidade, t.vagas_ocupadas, "
        + "p.id AS id_professor, p.nome AS nome_professor, p.cpf AS cpf_professor, p.idioma AS idioma_professor "
        + "FROM matriculas m "
        + "JOIN pessoas e ON m.id_estudante = e.id "
        + "JOIN turmas t ON m.id_turma = t.id "
        + "JOIN pessoas p ON t.id_professor = p.id ";

    public void inserir(Matricula matricula) throws SQLException {
        String sql = "INSERT INTO matriculas (id_estudante, id_turma, data_matricula) VALUES (?, ?, ?)";

        try (Connection c = ConexaoBD.conectar();
             PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setInt(1, matricula.getEstudante().getId());
            ps.setInt(2, matricula.getTurma().getId());
            ps.setDate(3, Date.valueOf(matricula.getDataMatricula()));
            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    matricula.setId(rs.getInt(1));
                }
            }
        }
    }

    public List<Matricula> listar() throws SQLException {
        List<Matricula> matriculas = new ArrayList<>();
        String sql = SELECT_MATRICULAS + "ORDER BY m.data_matricula DESC, m.id DESC";

        try (Connection c = ConexaoBD.conectar();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                matriculas.add(criarMatricula(rs));
            }
        }
        return matriculas;
    }

    public Matricula buscarPorId(int id) throws SQLException {
        String sql = SELECT_MATRICULAS + "WHERE m.id = ?";

        try (Connection c = ConexaoBD.conectar();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return criarMatricula(rs);
                }
            }
        }
        return null;
    }

    // Verifica se o estudante ja tem matricula ATIVA nessa turma
    public boolean existeMatriculaAtiva(int idEstudante, int idTurma) throws SQLException {
        String sql = "SELECT id FROM matriculas "
                   + "WHERE id_estudante = ? AND id_turma = ? AND data_encerramento IS NULL";

        try (Connection c = ConexaoBD.conectar();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, idEstudante);
            ps.setInt(2, idTurma);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next(); // true se encontrou alguma linha
            }
        }
    }

    // Encerramento da operacao 
    public void encerrar(int idMatricula, LocalDate dataEncerramento) throws SQLException {
        String sql = "UPDATE matriculas SET data_encerramento = ? WHERE id = ?";

        try (Connection c = ConexaoBD.conectar();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setDate(1, Date.valueOf(dataEncerramento));
            ps.setInt(2, idMatricula);
            ps.executeUpdate();
        }
    }

    // Transforma a linha atual do ResultSet em um objeto Matricula
    private Matricula criarMatricula(ResultSet rs) throws SQLException {
        Estudante estudante = new Estudante(
                rs.getInt("id_estudante"),
                rs.getString("nome_estudante"),
                rs.getString("cpf_estudante"),
                rs.getString("nivel_estudante"));

        Professor professor = new Professor(
                rs.getInt("id_professor"),
                rs.getString("nome_professor"),
                rs.getString("cpf_professor"),
                rs.getString("idioma_professor"));

        Turma turma = new Turma(
                rs.getInt("id_turma"),
                rs.getString("idioma"),
                rs.getString("nivel"),
                rs.getString("horario"),
                rs.getInt("capacidade"),
                rs.getInt("vagas_ocupadas"),
                professor);

        LocalDate dataMatricula = rs.getDate("data_matricula").toLocalDate();

        LocalDate dataEncerramento = null;
        if (rs.getDate("data_encerramento") != null) {
            dataEncerramento = rs.getDate("data_encerramento").toLocalDate();
        }

        return new Matricula(rs.getInt("id"), estudante, turma, dataMatricula, dataEncerramento);
    }
    
}
