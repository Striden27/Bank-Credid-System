package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


public class DatabaseConnection {

    private static final String URL      = "jdbc:postgresql://localhost:5432/bank_credit_db";
    private static final String USER     = "postgres";
    private static final String PASSWORD = " ";  // Сюда надо вставлять пароль от СУбД.

    private static Connection connection = null;

    private DatabaseConnection() {}


    public static Connection getConnection() throws SQLException {
        if (connection == null || connection.isClosed()) {
            connection = DriverManager.getConnection(URL, USER, PASSWORD);
        }
        return connection;
    }
}
