
package repository;

import java.sql.SQLException;
import java.util.List;
import model.Paciente;

public interface PacienteRepository {

    void cadastrar(Paciente paciente) throws SQLException;

    List<Paciente> buscarPorFiltro(String tipo, String valor)
            throws SQLException;

    List<Paciente> buscarTodos() throws SQLException;
}

