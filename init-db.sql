-- Employee Management System - Database Initialization Script
-- PostgreSQL SQL Script for Neon Database
-- Run this script on your Neon PostgreSQL database to initialize tables and data

-- ============================================
-- Drop tables if they exist (optional)
-- ============================================
-- Uncomment these lines if you want to reset the database
-- DROP TABLE IF EXISTS employees CASCADE;
-- DROP TABLE IF EXISTS admins CASCADE;

-- ============================================
-- Create ADMINS Table
-- ============================================
CREATE TABLE IF NOT EXISTS admins (
    adminId SERIAL PRIMARY KEY,
    username VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- ============================================
-- Create EMPLOYEES Table
-- ============================================
CREATE TABLE IF NOT EXISTS employees (
    employeeId SERIAL PRIMARY KEY,
    fullName VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    phoneNumber VARCHAR(20),
    department VARCHAR(50),
    designation VARCHAR(50),
    salary DOUBLE PRECISION,
    dateOfJoining DATE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- ============================================
-- Insert Default Admin User
-- ============================================
INSERT INTO admins (username, password) 
VALUES ('admin', 'admin123')
ON CONFLICT (username) DO NOTHING;

-- ============================================
-- Sample Employee Data (Optional)
-- ============================================
-- Uncomment below to insert sample employee data
-- INSERT INTO employees (fullName, email, phoneNumber, department, designation, salary, dateOfJoining) 
-- VALUES 
-- ('John Doe', 'john.doe@example.com', '9876543210', 'IT', 'Software Engineer', 50000, '2023-01-15'),
-- ('Jane Smith', 'jane.smith@example.com', '9876543211', 'HR', 'HR Manager', 45000, '2023-02-20'),
-- ('Mike Johnson', 'mike.johnson@example.com', '9876543212', 'Finance', 'Accountant', 40000, '2023-03-10');

-- ============================================
-- Verify Data
-- ============================================
SELECT 'Admin users:' as info;
SELECT * FROM admins;

SELECT 'Employee records:' as info;
SELECT * FROM employees;
