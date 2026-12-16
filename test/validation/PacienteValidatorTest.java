
package validation;

import java.util.Calendar;
import model.Paciente;
import org.junit.Test;
import static org.junit.Assert.*;

public class PacienteValidatorTest {

    private final PacienteValidator validator =
            new PacienteValidator();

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
    public void deveAceitarPacienteValido() {
        Paciente paciente = criarPacienteValido();
        validator.validar(paciente);
    }

    @Test(expected = IllegalArgumentException.class)
    public void deveRejeitarCpfInvalido() {
        Paciente paciente = criarPacienteValido();
        paciente.setCpf("111.111.111-11");
        validator.validar(paciente);
    }

    @Test(expected = IllegalArgumentException.class)
    public void deveRejeitarNomeVazio() {
        Paciente paciente = criarPacienteValido();
        paciente.setNome("");
        validator.validar(paciente);
    }

    @Test(expected = IllegalArgumentException.class)
    public void deveRejeitarTelefoneInvalido() {
        Paciente paciente = criarPacienteValido();
        paciente.setTelefone("123");
        validator.validar(paciente);
    }

    @Test(expected = IllegalArgumentException.class)
    public void deveRejeitarEmailInvalido() {
        Paciente paciente = criarPacienteValido();
        paciente.setEmail("email-invalido");
        validator.validar(paciente);
    }

    @Test(expected = IllegalArgumentException.class)
    public void deveRejeitarConvenioNaoSelecionado() {
        Paciente paciente = criarPacienteValido();
        paciente.setIdConvenio(0);
        validator.validar(paciente);
    }

    @Test(expected = IllegalArgumentException.class)
    public void deveRejeitarDataNascimentoFutura() {
        Paciente paciente = criarPacienteValido();

        Calendar data = Calendar.getInstance();
        data.add(Calendar.YEAR, 1);
        paciente.setDataNascimento(data.getTime());

        validator.validar(paciente);
    }
}
