
package repository;

import java.sql.SQLException;
import java.util.List;
import model.Convenio;

public interface ConvenioRepository {

    List<Convenio> buscarTodos() throws SQLException;

    Convenio buscarPorNome(String nome) throws SQLException;
}
