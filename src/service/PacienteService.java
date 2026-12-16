
package service;

import java.sql.SQLException;
import java.util.List;
import model.Paciente;
import repository.PacienteRepository;
import validation.PacienteValidator;

public class PacienteService {

    private final PacienteRepository repository;
    private final PacienteValidator validator;

    public PacienteService(PacienteRepository repository,
            PacienteValidator validator) {
        this.repository = repository;
        this.validator = validator;
    }

    public void cadastrar(Paciente paciente) throws SQLException {

        validator.validar(paciente);
        repository.cadastrar(paciente);
    }

    public List<Paciente> buscarPorFiltro(String tipo, String valor)
            throws SQLException {

        if (valor == null || valor.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Informe um valor para a pesquisa.");
        }

        return repository.buscarPorFiltro(tipo, valor.trim());
    }

    public List<Paciente> buscarTodos() throws SQLException {
        return repository.buscarTodos();
    }
}

