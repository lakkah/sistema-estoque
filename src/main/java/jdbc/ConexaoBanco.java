package jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexaoBanco {
    final private String URL = "jdbc:mysql://localhost:3306/estoque";
    final private String USUARIO = "root";
    final private String SENHA = "adminadmin";

    public Connection pegarConexao() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, SENHA);
    }
}