package conexao;

import java.sql.Connection;
import java.sql.DriverManager;


/**
 * @author Cosme Teixeira da Silva - Novembro 2026 - Senac/MG
 */
public class Conexao {

    public static Connection conectar() {

        try {

            String url = "jdbc:sqlite:banco/banco4.db";

            Connection conexao
                    = DriverManager.getConnection(url);

            System.out.println("Banco conectado!");

            return conexao;

        } catch (Exception e) {

            System.out.println("Erro: " + e.getMessage());

            return null;
        }
    }

}
