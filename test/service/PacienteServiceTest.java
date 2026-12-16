
package service;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import model.Paciente;
import org.junit.Test;
import static org.junit.Assert.*;
import repository.PacienteRepository;
import validation.PacienteValidator;

public class PacienteServiceTest {

    private static class FakePacienteRepository
            implements PacienteRepository {

        private int quantidadeCadastros = 0;

        @Override
        public void cadastrar(Paciente paciente) throws SQLException {
            quantidadeCadastros++;
        }

        @Override
        public List<Paciente> buscarPorFiltro(
                String tipo, String valor) {
            return new ArrayList<>();
        }

        @Override
        public List<Paciente> buscarTodos() {
            return new ArrayList<>();
        }
    }

    private Paciente criarPacienteValido() {

        Paciente paciente = new Paciente();

        paciente.setNome("João da Silva");
        paciente.setEndereco("Rua das Flores, 100");
        paciente.setCpf("529.982.247-25");
        paciente.setTelefone("(19) 9999-9999");
        paciente.setEmail("joao@email.com");
        paciente.setIdConvenio(1);

        Calendar data = Calendar.getInstance();
        data.set(1990, Calendar.JANUARY, 15);
        paciente.setDataNascimento(data.getTime());

        return paciente;
    }

    @Test
    public void deveCadastrarPacienteValido()
            throws SQLException {

        FakePacienteRepository repository =
                new FakePacienteRepository();

        PacienteService service = new PacienteService(
                repository, new PacienteValidator());

        service.cadastrar(criarPacienteValido());

        assertEquals(1, repository.quantidadeCadastros);
    }

    @Test
    public void naoDeveCadastrarPacienteComCpfInvalido()
            throws SQLException {

        FakePacienteRepository repository =
                new FakePacienteRepository();

        PacienteService service = new PacienteService(
                repository, new PacienteValidator());

        Paciente paciente = criarPacienteValido();
        paciente.setCpf("111.111.111-11");

        try {
            service.cadastrar(paciente);
            fail("Deveria rejeitar o CPF inválido.");
        } catch (IllegalArgumentException e) {
            assertEquals(0, repository.quantidadeCadastros);
        }
    }
}
