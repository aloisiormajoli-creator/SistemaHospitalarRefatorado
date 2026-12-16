
package validation;

import java.util.Calendar;
import model.Paciente;

public class PacienteValidator {

    public void validar(Paciente paciente) {

        if (paciente == null) {
            throw new IllegalArgumentException(
                    "Paciente não informado.");
        }

        if (paciente.getNome() == null
                || paciente.getNome().trim().isEmpty()
                || paciente.getNome().trim().length() > 45) {
            throw new IllegalArgumentException(
                    "Informe um nome válido (máximo de 45 caracteres).");
        }

        if (!validarCpf(paciente.getCpf())) {
            throw new IllegalArgumentException("CPF inválido.");
        }

        if (paciente.getEndereco() == null
                || paciente.getEndereco().trim().isEmpty()
                || paciente.getEndereco().trim().length() > 45) {
            throw new IllegalArgumentException("Endereço inválido.");
        }

        if (paciente.getTelefone() == null
        || !paciente.getTelefone().matches(
                "^\\([0-9]{2}\\) ?[0-9]{4,5}-[0-9]{4}$")) {
    throw new IllegalArgumentException(
            "Telefone deve seguir o formato (xx)xxxx-xxxx ou (xx)xxxxx-xxxx.");
}

        if (!validarData(paciente)) {
            throw new IllegalArgumentException(
                    "Informe uma data de nascimento válida e não futura.");
        }

        if (paciente.getEmail() != null
                && !paciente.getEmail().trim().isEmpty()
                && !paciente.getEmail().matches(
                        "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
            throw new IllegalArgumentException("E-mail inválido.");
        }

        if (paciente.getIdConvenio() <= 0) {
            throw new IllegalArgumentException(
                    "Selecione um convênio cadastrado.");
        }
    }

    private boolean validarCpf(String cpf) {

        if (cpf == null) {
            return false;
        }

        cpf = cpf.replaceAll("[^0-9]", "");

        if (!cpf.matches("[0-9]{11}")
                || cpf.matches("(\\d)\\1{10}")) {
            return false;
        }

        int soma = 0;

        for (int i = 0; i < 9; i++) {
            soma += Character.getNumericValue(cpf.charAt(i))
                    * (10 - i);
        }

        int primeiro = (soma * 10) % 11;
        if (primeiro == 10) primeiro = 0;

        if (primeiro != Character.getNumericValue(cpf.charAt(9))) {
            return false;
        }

        soma = 0;

        for (int i = 0; i < 10; i++) {
            soma += Character.getNumericValue(cpf.charAt(i))
                    * (11 - i);
        }

        int segundo = (soma * 10) % 11;
        if (segundo == 10) segundo = 0;

        return segundo == Character.getNumericValue(cpf.charAt(10));
    }

    private boolean validarData(Paciente paciente) {

        if (paciente.getDataNascimento() == null) {
            return false;
        }

        Calendar nascimento = Calendar.getInstance();
        nascimento.setTime(paciente.getDataNascimento());

        Calendar hoje = Calendar.getInstance();

        nascimento.set(Calendar.HOUR_OF_DAY, 0);
        nascimento.set(Calendar.MINUTE, 0);
        nascimento.set(Calendar.SECOND, 0);
        nascimento.set(Calendar.MILLISECOND, 0);

        hoje.set(Calendar.HOUR_OF_DAY, 0);
        hoje.set(Calendar.MINUTE, 0);
        hoje.set(Calendar.SECOND, 0);
        hoje.set(Calendar.MILLISECOND, 0);

        return !nascimento.after(hoje);
    }
}
