package model;

import java.io.Serializable;
import java.sql.Date;

/**
 * Employee model class representing an employee record in the system.
 * This class contains all employee-related information.
 * 
 * @author Employee Management System
 * @version 1.0
 */
public class Employee implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    // Employee attributes
    private int employeeId;
    private String fullName;
    private String email;
    private String phoneNumber;
    private String department;
    private String designation;
    private double salary;
    private Date dateOfJoining;
    
    /**
     * Default constructor for Employee class.
     */
    public Employee() {
        super();
    }
    
    /**
     * Constructor to initialize Employee with all details.
     * 
     * @param employeeId the unique employee ID
     * @param fullName the full name of employee
     * @param email the email address
     * @param phoneNumber the phone number
     * @param department the department name
     * @param designation the job designation
     * @param salary the salary amount
     * @param dateOfJoining the date of joining
     */
    public Employee(int employeeId, String fullName, String email, String phoneNumber, 
                   String department, String designation, double salary, Date dateOfJoining) {
        this.employeeId = employeeId;
        this.fullName = fullName;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.department = department;
        this.designation = designation;
        this.salary = salary;
        this.dateOfJoining = dateOfJoining;
    }
    
    /**
     * Constructor for inserting new employee (without ID, as it's auto-increment).
     */
    public Employee(String fullName, String email, String phoneNumber, 
                   String department, String designation, double salary, Date dateOfJoining) {
        this.fullName = fullName;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.department = department;
        this.designation = designation;
        this.salary = salary;
        this.dateOfJoining = dateOfJoining;
    }

    /**
     * Constructor without dateOfJoining for systems that do not collect it.
     */
    public Employee(int employeeId, String fullName, String email, String phoneNumber,
                    String department, String designation, double salary) {
        this.employeeId = employeeId;
        this.fullName = fullName;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.department = department;
        this.designation = designation;
        this.salary = salary;
        this.dateOfJoining = null;
    }

    /**
     * Constructor for inserting new employee without dateOfJoining.
     */
    public Employee(String fullName, String email, String phoneNumber,
                    String department, String designation, double salary) {
        this.fullName = fullName;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.department = department;
        this.designation = designation;
        this.salary = salary;
        this.dateOfJoining = null;
    }
    
    // Getters and Setters
    
    /**
     * Gets the employee ID.
     * @return the employee ID
     */
    public int getEmployeeId() {
        return employeeId;
    }
    
    /**
     * Sets the employee ID.
     * @param employeeId the employee ID to set
     */
    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }
    
    /**
     * Gets the full name.
     * @return the full name
     */
    public String getFullName() {
        return fullName;
    }
    
    /**
     * Sets the full name.
     * @param fullName the full name to set
     */
    public void setFullName(String fullName) {
        this.fullName = fullName;
    }
    
    /**
     * Gets the email address.
     * @return the email address
     */
    public String getEmail() {
        return email;
    }
    
    /**
     * Sets the email address.
     * @param email the email address to set
     */
    public void setEmail(String email) {
        this.email = email;
    }
    
    /**
     * Gets the phone number.
     * @return the phone number
     */
    public String getPhoneNumber() {
        return phoneNumber;
    }
    
    /**
     * Sets the phone number.
     * @param phoneNumber the phone number to set
     */
    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
    
    /**
     * Gets the department.
     * @return the department name
     */
    public String getDepartment() {
        return department;
    }
    
    /**
     * Sets the department.
     * @param department the department name to set
     */
    public void setDepartment(String department) {
        this.department = department;
    }
    
    /**
     * Gets the designation.
     * @return the designation
     */
    public String getDesignation() {
        return designation;
    }
    
    /**
     * Sets the designation.
     * @param designation the designation to set
     */
    public void setDesignation(String designation) {
        this.designation = designation;
    }
    
    /**
     * Gets the salary.
     * @return the salary
     */
    public double getSalary() {
        return salary;
    }
    
    /**
     * Sets the salary.
     * @param salary the salary to set
     */
    public void setSalary(double salary) {
        this.salary = salary;
    }
    
    /**
     * Gets the date of joining.
     * @return the date of joining
     */
    public Date getDateOfJoining() {
        return dateOfJoining;
    }
    
    /**
     * Sets the date of joining.
     * @param dateOfJoining the date of joining to set
     */
    public void setDateOfJoining(Date dateOfJoining) {
        this.dateOfJoining = dateOfJoining;
    }
    
    /**
     * Returns a string representation of the Employee object.
     * 
     * @return string representation of the employee
     */
    @Override
    public String toString() {
        return "Employee [employeeId=" + employeeId + ", fullName=" + fullName + 
               ", email=" + email + ", phoneNumber=" + phoneNumber + 
               ", department=" + department + ", designation=" + designation + 
               ", salary=" + salary + ", dateOfJoining=" + dateOfJoining + "]";
    }
}
