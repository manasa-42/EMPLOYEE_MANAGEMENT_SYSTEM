package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Utility class for managing database connections.
 * This class provides a single connection to the MySQL database.
 * 
 * @author Employee Management System
 * @version 1.0
 */
public class DBConnection {
    
    // Database configuration constants for PostgreSQL (Neon)
    // Connection Details for Neon PostgreSQL Database
    private static final String DB_DRIVER = "org.postgresql.Driver";
    private static final String DB_URL = "jdbc:postgresql://ep-mute-leaf-aiacnxov-pooler.c-4.us-east-1.aws.neon.tech/neondb?sslmode=require&channelBinding=require";
    private static final String DB_USER = "neondb_owner";
    private static final String DB_PASSWORD = "npg_6sSmBe0ycvlO";
    
    /**
     * Establishes and returns a connection to the PostgreSQL database.
     * Uses Neon PostgreSQL cloud database with SSL enabled.
     * 
     * @return Connection object to the PostgreSQL database
     * @throws SQLException if the database connection fails
     */
    public static Connection getConnection() throws SQLException {
        try {
            // Load the PostgreSQL JDBC driver
            Class.forName(DB_DRIVER);
            System.out.println("✓ PostgreSQL Driver loaded successfully");
            System.out.println("Attempting connection to: " + DB_URL);
            
            // Create and return the database connection to Neon PostgreSQL
            Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
            System.out.println("✓ Database connection successful!");
            return conn;
        } catch (ClassNotFoundException e) {
            // Thrown if the PostgreSQL JDBC driver is not found
            System.err.println("✗ PostgreSQL JDBC Driver not found: " + e.getMessage());
            e.printStackTrace();
            throw new SQLException("PostgreSQL JDBC Driver not found: " + e.getMessage());
        } catch (SQLException e) {
            // Database connection failed
            System.err.println("✗ Database connection failed:");
            System.err.println("  URL: " + DB_URL);
            System.err.println("  User: " + DB_USER);
            System.err.println("  Error: " + e.getMessage());
            e.printStackTrace();
            throw e;
        }
    }
}
