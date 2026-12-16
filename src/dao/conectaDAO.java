package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class conectaDAO {

    public Connection connectDB() throws SQLException {
        String url = "jdbc:mysql://localhost:3306/leiloes";
        String user = "root";
        String senha = "@Lara32632140@";
        return DriverManager.getConnection(url, user, senha);
    }
}