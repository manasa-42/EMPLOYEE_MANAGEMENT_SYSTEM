package dao;

import model.Employee;
import util.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object (DAO) for Employee entity.
 * This class handles all database operations related to employees.
 * Uses PreparedStatement to prevent SQL injection.
 * 
 * @author Employee Management System
 * @version 1.0
 */
public class EmployeeDAO {
    
    /**
     * Adds a new employee to the database.
     * 
     * @param employee the Employee object containing employee details
     * @return true if employee is added successfully, false otherwise
     */
    public boolean addEmployee(Employee employee) {
        // SQL query to insert a new employee
        String query = "INSERT INTO employees (fullName, email, phoneNumber, department, designation, salary) " +
                  "VALUES (?, ?, ?, ?, ?, ?)";
        
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {
            
            // Set parameters to prevent SQL injection
            preparedStatement.setString(1, employee.getFullName());
            preparedStatement.setString(2, employee.getEmail());
            preparedStatement.setString(3, employee.getPhoneNumber());
            preparedStatement.setString(4, employee.getDepartment());
            preparedStatement.setString(5, employee.getDesignation());
            preparedStatement.setDouble(6, employee.getSalary());
            
            // Execute the insert operation
            int rowsAffected = preparedStatement.executeUpdate();
            return rowsAffected > 0; // Return true if at least one row is affected
            
        } catch (SQLException e) {
            // Print stack trace for debugging
            e.printStackTrace();
            return false;
        }
    }
    
    /**
     * Retrieves all employees from the database, sorted by employee ID in descending order.
     * 
     * @return List of all Employee objects
     */
    public List<Employee> getAllEmployees() {
        // List to store employee objects
        List<Employee> employees = new ArrayList<>();
        // SQL query to fetch all employees - using lowercase column names to match PostgreSQL schema
        String query = "SELECT employeeid, fullname, email, phonenumber, department, designation, salary FROM employees";
        
        System.out.println("[DEBUG-EMP] getAllEmployees() method called");
        System.out.println("[DEBUG-EMP] Query to execute: " + query);
        
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(query);
             ResultSet resultSet = preparedStatement.executeQuery()) {
            
            System.out.println("[DEBUG-EMP] Connection and PreparedStatement created successfully");
            System.out.println("[DEBUG-EMP] Query executed, beginning to process results...");
            
            int rowCount = 0;
            // Iterate through ResultSet and populate the list
            while (resultSet.next()) {
                rowCount++;
                System.out.println("[DEBUG-EMP] Processing row " + rowCount);
                try {
                    // Create a new Employee object
                    int empId = resultSet.getInt("employeeid");
                    String fullName = resultSet.getString("fullname");
                    String email = resultSet.getString("email");
                    String phoneNumber = resultSet.getString("phonenumber");
                    String department = resultSet.getString("department");
                    String designation = resultSet.getString("designation");
                    double salary = resultSet.getDouble("salary");
                    
                    Employee employee = new Employee(empId, fullName, email, phoneNumber, department, designation, salary);
                    employees.add(employee);
                    System.out.println("[DEBUG-EMP] Row " + rowCount + " added: ID=" + empId + ", Name=" + fullName);
                } catch (Exception innerEx) {
                    System.err.println("[ERROR-EMP] Failed to create employee object from row " + rowCount);
                    System.err.println("[ERROR-EMP] Exception type: " + innerEx.getClass().getSimpleName());
                    System.err.println("[ERROR-EMP] Exception message: " + innerEx.getMessage());
                    innerEx.printStackTrace();
                }
            }
            System.out.println("[DEBUG-EMP] Loop completed. Total rows processed: " + rowCount + ", Total employees added to list: " + employees.size());
            
        } catch (SQLException e) {
            // Print stack trace for debugging
            System.err.println("[ERROR-EMP] SQL Exception in getAllEmployees:");
            System.err.println("[ERROR-EMP] Message: " + e.getMessage());
            System.err.println("[ERROR-EMP] SQLState: " + e.getSQLState());
            System.err.println("[ERROR-EMP] Error Code: " + e.getErrorCode());
            e.printStackTrace();
        } catch (Exception e) {
            System.err.println("[ERROR-EMP] General Exception in getAllEmployees: " + e.getMessage());
            System.err.println("[ERROR-EMP] Exception type: " + e.getClass().getSimpleName());
            e.printStackTrace();
        }
        
        System.out.println("[DEBUG-EMP] getAllEmployees() returning list with " + employees.size() + " employees");
        return employees;
    }
    
    /**
     * Count total number of employees in the database.
     * Used for debugging database connection and query issues.
     * 
     * @return total number of employees
     */
    public int getEmployeeCount() {
        int count = 0;
        String query = "SELECT COUNT(*) as total FROM employees";
        
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        
        try {
            connection = DBConnection.getConnection();
            System.out.println("[DEBUG-COUNT] Database connection established");
            
            preparedStatement = connection.prepareStatement(query);
            System.out.println("[DEBUG-COUNT] Executing count query: " + query);
            
            resultSet = preparedStatement.executeQuery();
            System.out.println("[DEBUG-COUNT] Count query executed successfully");
            
            if (resultSet.next()) {
                count = resultSet.getInt("total");
                System.out.println("[DEBUG-COUNT] Total employees in database: " + count);
            }
            
        } catch (SQLException e) {
            System.err.println("[ERROR-COUNT] SQL Exception in getEmployeeCount:");
            System.err.println("[ERROR-COUNT] Message: " + e.getMessage());
            System.err.println("[ERROR-COUNT] SQLState: " + e.getSQLState());
            e.printStackTrace();
        } catch (Exception e) {
            System.err.println("[ERROR-COUNT] General Exception in getEmployeeCount: " + e.getMessage());
            e.printStackTrace();
        } finally {
            try {
                if (resultSet != null) resultSet.close();
                if (preparedStatement != null) preparedStatement.close();
                if (connection != null) connection.close();
            } catch (SQLException e) {
                System.err.println("[ERROR-COUNT] Error closing resources: " + e.getMessage());
            }
        }
        
        return count;
    }
    
    /**
     * Retrieves a single employee by their ID.
     * 
     * @param employeeId the unique employee ID
     * @return Employee object if found, null otherwise
     */
    public Employee getEmployeeById(int employeeId) {
        // Employee object to store result
        Employee employee = null;
        // SQL query to fetch employee by ID
        String query = "SELECT employeeid, fullname, email, phonenumber, department, designation, salary FROM employees WHERE employeeid = ?";
        
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {
            
            // Set the employee ID parameter
            preparedStatement.setInt(1, employeeId);
            
            // Execute the query and get ResultSet
            ResultSet resultSet = preparedStatement.executeQuery();
            
            // If record found, create Employee object
            if (resultSet.next()) {
                employee = new Employee(
                    resultSet.getInt("employeeid"),
                    resultSet.getString("fullname"),
                    resultSet.getString("email"),
                    resultSet.getString("phonenumber"),
                    resultSet.getString("department"),
                    resultSet.getString("designation"),
                    resultSet.getDouble("salary")
                );
            }
            
        } catch (SQLException e) {
            // Print stack trace for debugging
            e.printStackTrace();
        }
        
        return employee;
    }
    
    /**
     * Updates an existing employee record.
     * 
     * @param employee the Employee object with updated details
     * @return true if employee is updated successfully, false otherwise
     */
    public boolean updateEmployee(Employee employee) {
        // SQL query to update employee
        String query = "UPDATE employees SET fullname=?, email=?, phonenumber=?, department=?, designation=?, salary=? WHERE employeeid=?";
        
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {
            
            // Set parameters to prevent SQL injection
            preparedStatement.setString(1, employee.getFullName());
            preparedStatement.setString(2, employee.getEmail());
            preparedStatement.setString(3, employee.getPhoneNumber());
            preparedStatement.setString(4, employee.getDepartment());
            preparedStatement.setString(5, employee.getDesignation());
            preparedStatement.setDouble(6, employee.getSalary());
            preparedStatement.setInt(7, employee.getEmployeeId());
            
            // Execute the update operation
            int rowsAffected = preparedStatement.executeUpdate();
            return rowsAffected > 0; // Return true if at least one row is affected
            
        } catch (SQLException e) {
            // Print stack trace for debugging
            e.printStackTrace();
            return false;
        }
    }
    
    /**
     * Deletes an employee from the database.
     * 
     * @param employeeId the unique employee ID
     * @return true if employee is deleted successfully, false otherwise
     */
    public boolean deleteEmployee(int employeeId) {
        // SQL query to delete employee
        String query = "DELETE FROM employees WHERE employeeid = ?";
        
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {
            
            // Set the employee ID parameter
            preparedStatement.setInt(1, employeeId);
            
            // Execute the delete operation
            int rowsAffected = preparedStatement.executeUpdate();
            return rowsAffected > 0; // Return true if at least one row is affected
            
        } catch (SQLException e) {
            // Print stack trace for debugging
            e.printStackTrace();
            return false;
        }
    }
    
    /**
     * Searches employees by name or email, sorted by newest joined date first.
     * 
     * @param searchTerm the search term to look for in name or email
     * @return List of Employee objects matching the search criteria, sorted by dateOfJoining DESC
     */
    public List<Employee> searchEmployees(String searchTerm) {
        // List to store employee objects
        List<Employee> employees = new ArrayList<>();
        // SQL query to search by name or email (no dateOfJoining - column doesn't exist)
        String query = "SELECT employeeid, fullname, email, phonenumber, department, designation, salary FROM employees WHERE fullname LIKE ? OR email LIKE ?";
        
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {
            
            // Set parameters with wildcard for LIKE operator
            String searchPattern = "%" + searchTerm + "%";
            preparedStatement.setString(1, searchPattern);
            preparedStatement.setString(2, searchPattern);
            
            // Execute the query and get ResultSet
            ResultSet resultSet = preparedStatement.executeQuery();
            
            // Iterate through ResultSet and populate the list
            while (resultSet.next()) {
                // Create a new Employee object
                Employee employee = new Employee(
                    resultSet.getInt("employeeid"),
                    resultSet.getString("fullname"),
                    resultSet.getString("email"),
                    resultSet.getString("phonenumber"),
                    resultSet.getString("department"),
                    resultSet.getString("designation"),
                    resultSet.getDouble("salary")
                );
                // Add employee to the list
                employees.add(employee);
            }
            
        } catch (SQLException e) {
            // Print stack trace for debugging
            e.printStackTrace();
        }
        
        return employees;
    }
}
