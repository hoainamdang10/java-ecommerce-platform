package config;

import java.sql.*;

public class ConnectionSQL {
    // NOTE: For security in a production environment, avoid hardcoding credentials.
    // Configure these via environment variables or an external properties file.
    private static final String URL = "jdbc:mysql://localhost:3306/webshop";
    private static final String USER = "root";
    private static final String PASSWORD = "";
    
    public static Connection getConnection() {
    	Connection connection = null;
        try {
        	Class.forName("com.mysql.cj.jdbc.Driver");
        	connection = DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (ClassNotFoundException e) {
            System.err.println("JDBC Driver not found: " + e.getMessage());
        } catch (SQLException e) {
            System.err.println("Database connection failed: " + e.getMessage());
        }
        
        if (connection == null) {
            System.err.println("Connection failed! Please verify your database configuration.");
        }

        return connection;
    }
}
