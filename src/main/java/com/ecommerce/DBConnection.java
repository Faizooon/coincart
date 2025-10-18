package com.ecommerce;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Database connection utility class for MySQL
 * Handles connection creation and management
 */
public class DBConnection {
    // Default values (fallback)
    private static final String DEFAULT_DB_URL = "jdbc:mysql://localhost:3306/ecommerce_quiz";
    private static final String DEFAULT_DB_USERNAME = "root";
    private static final String DEFAULT_DB_PASSWORD = "Minha@123";
    private static final String DB_DRIVER = "com.mysql.cj.jdbc.Driver";
    
    private static Connection connection = null;

    // Read credentials from environment variables if available
    private static final String DB_URL = (System.getenv("ECOMMERCE_DB_URL") != null && !System.getenv("ECOMMERCE_DB_URL").isEmpty())
        ? System.getenv("ECOMMERCE_DB_URL") : DEFAULT_DB_URL;
    private static final String DB_USERNAME = (System.getenv("ECOMMERCE_DB_USERNAME") != null && !System.getenv("ECOMMERCE_DB_USERNAME").isEmpty())
        ? System.getenv("ECOMMERCE_DB_USERNAME") : DEFAULT_DB_USERNAME;
    private static final String DB_PASSWORD = (System.getenv("ECOMMERCE_DB_PASSWORD") != null && !System.getenv("ECOMMERCE_DB_PASSWORD").isEmpty())
        ? System.getenv("ECOMMERCE_DB_PASSWORD") : DEFAULT_DB_PASSWORD;
    
    /**
     * Get database connection
     * @return Connection object
     * @throws SQLException if connection fails
     */
    public static Connection getConnection() throws SQLException {
        try {
            // Load MySQL JDBC driver
            Class.forName(DB_DRIVER);
            
            // Create connection if not exists or is closed
            if (connection == null || connection.isClosed()) {
                connection = DriverManager.getConnection(DB_URL, DB_USERNAME, DB_PASSWORD);
                System.out.println("Database connection established successfully!");
            }
            
            return connection;
        } catch (ClassNotFoundException e) {
            System.err.println("MySQL JDBC Driver not found!");
            throw new SQLException("Database driver not found", e);
        } catch (SQLException e) {
            System.err.println("Database connection failed: " + e.getMessage());
            throw e;
        }
    }
    
    /**
     * Close database connection
     */
    public static void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                System.out.println("Database connection closed successfully!");
            }
        } catch (SQLException e) {
            System.err.println("Error closing database connection: " + e.getMessage());
        }
    }
    
    /**
     * Test database connection
     * @return true if connection is successful, false otherwise
     */
    public static boolean testConnection() {
        try {
            Connection conn = getConnection();
            return conn != null && !conn.isClosed();
        } catch (SQLException e) {
            System.err.println("Connection test failed: " + e.getMessage());
            return false;
        }
    }
}
