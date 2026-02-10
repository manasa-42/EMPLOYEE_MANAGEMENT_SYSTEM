package model;

import java.io.Serializable;

/**
 * Admin model class representing an administrator in the system.
 * This class handles admin authentication information.
 * 
 * @author Employee Management System
 * @version 1.0
 */
public class Admin implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    // Admin attributes
    private int adminId;
    private String username;
    private String password;
    
    /**
     * Default constructor for Admin class.
     */
    public Admin() {
        super();
    }
    
    /**
     * Constructor to initialize Admin with all details.
     * 
     * @param adminId the unique admin ID
     * @param username the admin username
     * @param password the admin password
     */
    public Admin(int adminId, String username, String password) {
        this.adminId = adminId;
        this.username = username;
        this.password = password;
    }
    
    /**
     * Constructor for creating admin without ID.
     * 
     * @param username the admin username
     * @param password the admin password
     */
    public Admin(String username, String password) {
        this.username = username;
        this.password = password;
    }
    
    // Getters and Setters
    
    /**
     * Gets the admin ID.
     * @return the admin ID
     */
    public int getAdminId() {
        return adminId;
    }
    
    /**
     * Sets the admin ID.
     * @param adminId the admin ID to set
     */
    public void setAdminId(int adminId) {
        this.adminId = adminId;
    }
    
    /**
     * Gets the username.
     * @return the username
     */
    public String getUsername() {
        return username;
    }
    
    /**
     * Sets the username.
     * @param username the username to set
     */
    public void setUsername(String username) {
        this.username = username;
    }
    
    /**
     * Gets the password.
     * @return the password
     */
    public String getPassword() {
        return password;
    }
    
    /**
     * Sets the password.
     * @param password the password to set
     */
    public void setPassword(String password) {
        this.password = password;
    }
    
    /**
     * Returns a string representation of the Admin object.
     * 
     * @return string representation of the admin
     */
    @Override
    public String toString() {
        return "Admin [adminId=" + adminId + ", username=" + username + "]";
    }
}
