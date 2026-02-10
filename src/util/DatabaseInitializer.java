package util;

import java.sql.Connection;
import java.sql.Statement;
import java.sql.SQLException;

/**
 * Database initialization utility for setting up tables and initial data.
 * Run this class once to initialize the database for the Employee Management System.
 * 
 * @author Employee Management System
 * @version 1.0
 */
public class DatabaseInitializer {
    
    /**
     * Creates all required tables and inserts initial data.
     */
    public static void initializeDatabase() {
        String createTablesSQL = 
            "CREATE TABLE IF NOT EXISTS admins ( " +
            "    adminId SERIAL PRIMARY KEY, " +
            "    username VARCHAR(100) NOT NULL UNIQUE, " +
            "    password VARCHAR(100) NOT NULL, " +
            "    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP " +
            "); " +
            "" +
            "CREATE TABLE IF NOT EXISTS employees ( " +
            "    employeeId SERIAL PRIMARY KEY, " +
            "    fullName VARCHAR(100) NOT NULL, " +
            "    email VARCHAR(100) UNIQUE NOT NULL, " +
            "    phoneNumber VARCHAR(20), " +
            "    department VARCHAR(50), " +
            "    designation VARCHAR(50), " +
            "    salary DOUBLE PRECISION, " +
            "    dateOfJoining DATE, " +
            "    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP " +
            ");";
        
        String insertAdminSQL = 
            "INSERT INTO admins (username, password) " +
            "VALUES ('admin', 'admin123') " +
            "ON CONFLICT (username) DO NOTHING;";
        
        try (Connection connection = DBConnection.getConnection();
             Statement statement = connection.createStatement()) {
            
            System.out.println("Creating database tables...");
            
            // Split and execute table creation statements
            for (String sql : createTablesSQL.split(";")) {
                if (!sql.trim().isEmpty()) {
                    statement.execute(sql.trim());
                    System.out.println("✓ Table created/verified");
                }
            }
            
            System.out.println("\nInserting initial data...");
            statement.execute(insertAdminSQL);
            System.out.println("✓ Admin user created");
            
            System.out.println("\n✓✓✓ DATABASE INITIALIZATION SUCCESSFUL ✓✓✓");
            System.out.println("\nLogin credentials:");
            System.out.println("  Username: admin");
            System.out.println("  Password: admin123");
            
        } catch (SQLException e) {
            System.err.println("Error initializing database:");
            e.printStackTrace();
        }
    }
    
    /**
     * Main method to run database initialization.
     */
    public static void main(String[] args) {
        System.out.println("=== Employee Management System - Database Initializer ===\n");
        initializeDatabase();
    }
}
