package br.com.ifal.conexao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexao {

    private static final String URL_PADRAO =
            "jdbc:mysql://localhost:3306/Condominios?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";

    public static Connection conectar() throws SQLException {
        String url = System.getenv("DB_URL");
        String usuario = System.getenv("DB_USER");
        String senha = System.getenv("DB_PASSWORD");

        if (url == null || url.trim().isEmpty()) {
            url = URL_PADRAO;
        }
        if (usuario == null || usuario.trim().isEmpty()) {
            throw new SQLException("A variável de ambiente DB_USER não foi configurada. "
                    + "Informe o usuário do MySQL antes de iniciar o sistema.");
        }
        if (senha == null) {
            throw new SQLException("A variável de ambiente DB_PASSWORD não foi configurada. "
                    + "Informe a senha do MySQL antes de iniciar o sistema.");
        }

        return DriverManager.getConnection(url, usuario, senha);
    }
}
