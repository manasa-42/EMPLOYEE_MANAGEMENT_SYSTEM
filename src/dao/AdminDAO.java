package dao;

import model.Admin;
import util.DBConnection;
import java.sql.*;

/**
 * Data Access Object (DAO) for Admin entity.
 * This class handles all database operations related to administrators.
 * Uses PreparedStatement to prevent SQL injection.
 * 
 * @author Employee Management System
 * @version 1.0
 */
public class AdminDAO {
    
    /**
     * Authenticates an admin by verifying username and password.
     * 
     * @param username the admin username
     * @param password the admin password
     * @return Admin object if credentials match, null otherwise
     */
    public Admin authenticate(String username, String password) {
        // Admin object to store result
        Admin admin = null;
        // SQL query to fetch admin by username and password
        String query = "SELECT * FROM admins WHERE username = ? AND password = ?";
        
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {
            
            // Set parameters to prevent SQL injection
            preparedStatement.setString(1, username);
            preparedStatement.setString(2, password);
            
            // Execute the query and get ResultSet
            ResultSet resultSet = preparedStatement.executeQuery();
            
            // If record found, create Admin object
            if (resultSet.next()) {
                admin = new Admin(
                    resultSet.getInt("adminId"),
                    resultSet.getString("username"),
                    resultSet.getString("password")
                );
                System.out.println("✓ Admin authenticated successfully: " + username);
            } else {
                System.out.println("✗ Authentication failed: Invalid credentials for user " + username);
            }
            
        } catch (SQLException e) {
            // Log error with full details
            System.err.println("✗ Authentication error for user: " + username);
            System.err.println("  Error message: " + e.getMessage());
            System.err.println("  SQL State: " + e.getSQLState());
            e.printStackTrace();
        }
        
        return admin;
    }
    
    /**
     * Checks if the provided username already exists in the database.
     * 
     * @param username the username to check
     * @return true if username exists, false otherwise
     */
    public boolean isUsernameExists(String username) {
        // SQL query to check if username exists
        String query = "SELECT COUNT(*) FROM admins WHERE username = ?";
        
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {
            
            // Set the username parameter
            preparedStatement.setString(1, username);
            
            // Execute the query and get ResultSet
            ResultSet resultSet = preparedStatement.executeQuery();
            
            // Check if count is greater than 0
            if (resultSet.next()) {
                return resultSet.getInt(1) > 0;
            }
            
        } catch (SQLException e) {
            // Print stack trace for debugging
            e.printStackTrace();
        }
        
        return false;
    }
}
