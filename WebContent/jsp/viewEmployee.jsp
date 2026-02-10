<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="model.Employee" %>
<%
    // Check if user is logged in
    if (session == null || session.getAttribute("adminId") == null) {
        response.sendRedirect(request.getContextPath() + "/jsp/login.jsp");
        return;
    }
    
    // Get employee from request
    Employee employee = (Employee) request.getAttribute("employee");
    if (employee == null) {
        response.sendRedirect(request.getContextPath() + "/EmployeeServlet?action=list");
        return;
    }
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Employee Details - Employee Management System</title>
    <link rel="stylesheet" href="<%= request.getContextPath() %>/css/style.css">
</head>
<body>
    <!-- Navigation Bar -->
    <nav class="navbar">
        <div class="navbar-container">
            <div class="navbar-brand">📂 Employee Management System</div>
            <ul class="navbar-nav">
                <li><a href="<%= request.getContextPath() %>/jsp/dashboard.jsp">Dashboard</a></li>
                <li><a href="<%= request.getContextPath() %>/EmployeeServlet?action=list">Employees</a></li>
                <li><a href="<%= request.getContextPath() %>/jsp/addEmployee.jsp">Add Employee</a></li>
                <li><a href="<%= request.getContextPath() %>/LoginServlet?action=logout">Logout</a></li>
            </ul>
        </div>
    </nav>
    
    <!-- Main Container -->
    <div class="container">
        <!-- Page Header -->
        <div class="page-header">
            <h1>Employee Details</h1>
            <p>ID: <%= employee.getEmployeeId() %></p>
        </div>
        
        <!-- Employee Details Card -->
        <div class="detail-container">
            <!-- Employee Name Header -->
            <div style="text-align: center; margin-bottom: 2rem; padding-bottom: 1.5rem; border-bottom: 2px solid #e0e0e0;">
                <h2 style="color: #667eea; margin-bottom: 0.5rem;"><%= employee.getFullName() %></h2>
                <p style="color: #666; font-size: 1rem;">
                    <strong><%= employee.getDesignation() %></strong> | <strong><%= employee.getDepartment() %></strong>
                </p>
            </div>
            
            <!-- Employee Information Grid -->
            <div style="display: grid; grid-template-columns: repeat(auto-fit, minmax(250px, 1fr)); gap: 2rem; margin-bottom: 2rem;">
                
                <!-- Employee ID -->
                <div style="background: #f9f9f9; padding: 1.5rem; border-radius: 4px; border-left: 4px solid #667eea;">
                    <p style="color: #666; margin-bottom: 0.5rem; font-size: 0.9rem;">Employee ID</p>
                    <p style="color: #333; font-size: 1.25rem; font-weight: 600;"><%= employee.getEmployeeId() %></p>
                </div>
                
                <!-- Email -->
                <div style="background: #f9f9f9; padding: 1.5rem; border-radius: 4px; border-left: 4px solid #48bb78;">
                    <p style="color: #666; margin-bottom: 0.5rem; font-size: 0.9rem;">Email Address</p>
                    <p style="color: #333; font-size: 1rem; word-break: break-all;"><a href="mailto:<%= employee.getEmail() %>" style="color: #667eea; text-decoration: none;"><%= employee.getEmail() %></a></p>
                </div>
                
                <!-- Phone Number -->
                <div style="background: #f9f9f9; padding: 1.5rem; border-radius: 4px; border-left: 4px solid #ed8936;">
                    <p style="color: #666; margin-bottom: 0.5rem; font-size: 0.9rem;">Phone Number</p>
                    <p style="color: #333; font-size: 1rem;"><a href="tel:<%= employee.getPhoneNumber() %>" style="color: #667eea; text-decoration: none;"><%= employee.getPhoneNumber() %></a></p>
                </div>
                
                <!-- Department -->
                <div style="background: #f9f9f9; padding: 1.5rem; border-radius: 4px; border-left: 4px solid #9f7aea;">
                    <p style="color: #666; margin-bottom: 0.5rem; font-size: 0.9rem;">Department</p>
                    <p style="color: #333; font-size: 1rem; font-weight: 600;"><%= employee.getDepartment() %></p>
                </div>
                
                <!-- Designation -->
                <div style="background: #f9f9f9; padding: 1.5rem; border-radius: 4px; border-left: 4px solid #3182ce;">
                    <p style="color: #666; margin-bottom: 0.5rem; font-size: 0.9rem;">Designation</p>
                    <p style="color: #333; font-size: 1rem; font-weight: 600;"><%= employee.getDesignation() %></p>
                </div>
                
                <!-- Salary -->
                <div style="background: #f9f9f9; padding: 1.5rem; border-radius: 4px; border-left: 4px solid #38a169;">
                    <p style="color: #666; margin-bottom: 0.5rem; font-size: 0.9rem;">Monthly Salary</p>
                    <p style="color: #333; font-size: 1.25rem; font-weight: 600;">₹<%= String.format("%.2f", employee.getSalary()) %></p>
                </div>
                
                <!-- Date of Joining removed -->
                
            </div>
            
            <!-- Action Buttons -->
            <div style="display: flex; gap: 1rem; justify-content: center; padding-top: 1.5rem; border-top: 2px solid #e0e0e0; flex-wrap: wrap;">
                <a href="<%= request.getContextPath() %>/EmployeeServlet?action=edit&id=<%= employee.getEmployeeId() %>" 
                   class="btn btn-warning">✎ Edit Employee</a>
                <a href="<%= request.getContextPath() %>/EmployeeServlet?action=delete&id=<%= employee.getEmployeeId() %>" 
                   class="btn btn-danger" onclick="return confirm('Are you sure you want to delete this employee?');">🗑️ Delete Employee</a>
                <a href="<%= request.getContextPath() %>/EmployeeServlet?action=list" 
                   class="btn btn-primary">⬅️ Back to List</a>
            </div>
        </div>
        
        <!-- Additional Information -->
        <div style="background: #f0f7ff; padding: 1.5rem; border-radius: 8px; margin-top: 2rem; border-left: 4px solid #667eea;">
            <h4 style="color: #667eea; margin-bottom: 1rem;">ℹ️ Information</h4>
            <p style="color: #555; line-height: 1.8; margin: 0;">
                This page displays the complete details of the employee. Use the 'Edit Employee' button to modify any information
                or use the 'Delete Employee' button to remove this employee from the system.
            </p>
        </div>
    </div>
    
    <!-- Footer -->
    <footer>
        <p>&copy; 2026 Employee Management System. All rights reserved.</p>
    </footer>
</body>
</html>
