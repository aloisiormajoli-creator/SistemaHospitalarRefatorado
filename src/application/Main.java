package application;

import config.ConexaoFactory;
import java.sql.Connection;

public class Main {

    public static void main(String[] args) {

        try (Connection conexao = ConexaoFactory.getConexao()) {

            if (conexao != null && !conexao.isClosed()) {
                System.out.println("Conexão com MySQL realizada com sucesso!");
                System.out.println("Banco: " +
                        conexao.getCatalog());
            }

        } catch (Exception e) {
            System.out.println("Erro ao conectar:");
            e.printStackTrace();
        }
    }
}
