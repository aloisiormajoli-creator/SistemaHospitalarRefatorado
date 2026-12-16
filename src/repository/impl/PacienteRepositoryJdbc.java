
package repository.impl;

import config.ConexaoFactory;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.Paciente;
import repository.PacienteRepository;

public class PacienteRepositoryJdbc implements PacienteRepository {

    @Override
    public void cadastrar(Paciente paciente) throws SQLException {

        String cpf = paciente.getCpf().replaceAll("[^0-9]", "");

        String sqlDuplicidade = "SELECT COUNT(*) FROM PACIENTE "
                + "WHERE REPLACE(REPLACE(REPLACE(CPF,'.',''),'-',''),' ','') = ?";

        String sql = "INSERT INTO PACIENTE "
                + "(NOME, ENDERECO, DATA_NASC, TELEFONE, CPF, RG, EMAIL, ID_CONVENIO_FK) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = ConexaoFactory.getConexao();
             PreparedStatement duplicidade = con.prepareStatement(sqlDuplicidade)) {

            duplicidade.setString(1, cpf);

            try (ResultSet rs = duplicidade.executeQuery()) {
                if (rs.next() && rs.getInt(1) > 0) {
                    throw new SQLException(
                            "Já existe paciente cadastrado com este CPF.");
                }
            }

            try (PreparedStatement pst = con.prepareStatement(sql)) {

                pst.setString(1, paciente.getNome().trim());
                pst.setString(2, paciente.getEndereco().trim());
                pst.setDate(3, new java.sql.Date(
                        paciente.getDataNascimento().getTime()));
                pst.setString(4, paciente.getTelefone().trim());
                pst.setString(5, cpf);
                pst.setString(6, paciente.getRg());

                if (paciente.getEmail() == null
                        || paciente.getEmail().trim().isEmpty()) {
                    pst.setNull(7, java.sql.Types.VARCHAR);
                } else {
                    pst.setString(7, paciente.getEmail().trim());
                }

                pst.setInt(8, paciente.getIdConvenio());
                pst.executeUpdate();
            }
        }
    }

    @Override
    public List<Paciente> buscarPorFiltro(String tipo, String valor)
            throws SQLException {

        String sql;

        if ("id".equals(tipo)) {
            sql = "SELECT * FROM PACIENTE WHERE ID_PACIENTE = ?";
        } else if ("cpf".equals(tipo)) {
            sql = "SELECT * FROM PACIENTE WHERE "
                    + "REPLACE(REPLACE(REPLACE(CPF,'.',''),'-',''),' ','') = ?";
        } else if ("nome".equals(tipo)) {
            sql = "SELECT * FROM PACIENTE WHERE NOME LIKE ?";
        } else {
            throw new IllegalArgumentException("Tipo de pesquisa inválido.");
        }

        try (Connection con = ConexaoFactory.getConexao();
             PreparedStatement pst = con.prepareStatement(sql)) {

            if ("nome".equals(tipo)) {
                pst.setString(1, "%" + valor + "%");
            } else if ("cpf".equals(tipo)) {
                pst.setString(1, valor.replaceAll("[^0-9]", ""));
            } else {
                pst.setInt(1, Integer.parseInt(valor));
            }

            try (ResultSet rs = pst.executeQuery()) {
                return mapearPacientes(rs);
            }
        }
    }

    @Override
    public List<Paciente> buscarTodos() throws SQLException {

        String sql = "SELECT * FROM PACIENTE";

        try (Connection con = ConexaoFactory.getConexao();
             PreparedStatement pst = con.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {

            return mapearPacientes(rs);
        }
    }

    private List<Paciente> mapearPacientes(ResultSet rs)
            throws SQLException {

        List<Paciente> pacientes = new ArrayList<>();

        while (rs.next()) {
            Paciente paciente = new Paciente();

            paciente.setIdPaciente(rs.getInt("ID_PACIENTE"));
            paciente.setNome(rs.getString("NOME"));
            paciente.setEndereco(rs.getString("ENDERECO"));
            paciente.setDataNascimento(rs.getDate("DATA_NASC"));
            paciente.setTelefone(rs.getString("TELEFONE"));
            paciente.setCpf(rs.getString("CPF"));
            paciente.setRg(rs.getString("RG"));
            paciente.setEmail(rs.getString("EMAIL"));
            paciente.setIdConvenio(rs.getInt("ID_CONVENIO_FK"));

            pacientes.add(paciente);
        }

        return pacientes;
    }
}
