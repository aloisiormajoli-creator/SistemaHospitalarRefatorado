
package service;

import java.sql.SQLException;
import java.util.List;
import model.Convenio;
import repository.ConvenioRepository;

public class ConvenioService {

    private final ConvenioRepository repository;

    public ConvenioService(ConvenioRepository repository) {
        this.repository = repository;
    }

    public List<Convenio> buscarTodos() throws SQLException {
        return repository.buscarTodos();
    }

    public Convenio buscarPorNome(String nome) throws SQLException {

        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Informe o nome do convênio.");
        }

        return repository.buscarPorNome(nome.trim());
    }
}

