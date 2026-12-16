
package repository.impl;

import config.ConexaoFactory;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.Convenio;
import repository.ConvenioRepository;
import repository.ConvenioRepository;

public class ConvenioRepositoryJdbc implements ConvenioRepository {

    @Override
    public List<Convenio> buscarTodos() throws SQLException {

        String sql = "SELECT * FROM CONVENIO";
        List<Convenio> convenios = new ArrayList<>();

        try (Connection con = ConexaoFactory.getConexao();
             PreparedStatement pst = con.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {
                convenios.add(mapearConvenio(rs));
            }
        }

        return convenios;
    }

    @Override
    public Convenio buscarPorNome(String nome) throws SQLException {

        String sql = "SELECT * FROM CONVENIO "
                + "WHERE NOME_CONVENIO LIKE ?";

        try (Connection con = ConexaoFactory.getConexao();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, "%" + nome + "%");

            try (ResultSet rs = pst.executeQuery()) {

                if (rs.next()) {
                    return mapearConvenio(rs);
                }
            }
        }

        return null;
    }

    private Convenio mapearConvenio(ResultSet rs)
            throws SQLException {

        Convenio convenio = new Convenio();

        convenio.setIdConvenio(rs.getInt("ID_CONVENIO"));
        convenio.setNomeConvenio(rs.getString("NOME_CONVENIO"));
        convenio.setTempoCarencia(rs.getString("TEMPO_CARENCIA"));
        convenio.setCnpj(rs.getString("CNPJ"));

        return convenio;
    }
}

