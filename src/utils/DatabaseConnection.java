package utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/training_app";

    private static String requiredEnv(String name) throws SQLException {
        String value = System.getenv(name);
        if (value == null || value.isEmpty()) {
            throw new SQLException("Missing environment variable: " + name);
        }
        return value;
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL,
                requiredEnv("FITNESS_DB_USER"), requiredEnv("FITNESS_DB_PASSWORD"));
    }
}
