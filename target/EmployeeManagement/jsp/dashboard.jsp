<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%
    // Check if user is logged in
    if (session == null || session.getAttribute("adminId") == null) {
        response.sendRedirect(request.getContextPath() + "/jsp/login.jsp");
        return;
    }
    // Get username from session
    String username = (String) session.getAttribute("username");
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Dashboard - Employee Management System</title>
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
            <h1>Welcome, <%= username %>! 👋</h1>
            <p>Manage your employee records efficiently</p>
        </div>
        
        <!-- Dashboard Content -->
        <div class="dashboard-header">
            <div>
                <h2>Dashboard</h2>
                <p>Quick access to all employee management functions</p>
            </div>
        </div>
        
        <!-- Dashboard Cards -->
        <div style="display: grid; grid-template-columns: repeat(auto-fit, minmax(250px, 1fr)); gap: 2rem; margin: 2rem 0;">
            
            <!-- View Employees Card -->
            <div style="background: white; padding: 2rem; border-radius: 8px; box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);">
                <h3 style="color: #667eea; margin-bottom: 1rem;">👥 View Employees</h3>
                <p style="color: #666; margin-bottom: 1.5rem;">View all employee records and manage information</p>
                <a href="<%= request.getContextPath() %>/EmployeeServlet?action=list" class="btn btn-primary">
                    View List
                </a>
            </div>
            
            <!-- Add Employee Card -->
            <div style="background: white; padding: 2rem; border-radius: 8px; box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);">
                <h3 style="color: #48bb78; margin-bottom: 1rem;">➕ Add Employee</h3>
                <p style="color: #666; margin-bottom: 1.5rem;">Add a new employee to the system</p>
                <a href="<%= request.getContextPath() %>/jsp/addEmployee.jsp" class="btn btn-success">
                    Add New
                </a>
            </div>
            
            <!-- Search Employee Card -->
            <div style="background: white; padding: 2rem; border-radius: 8px; box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);">
                <h3 style="color: #ed8936; margin-bottom: 1rem;">🔍 Search Employee</h3>
                <p style="color: #666; margin-bottom: 1.5rem;">Find employees by name or email</p>
                <a href="<%= request.getContextPath() %>/EmployeeServlet?action=list" class="btn btn-warning">
                    Search
                </a>
            </div>
            
        </div>
        
        <!-- Quick Actions Section -->
        <div style="background: white; padding: 2rem; border-radius: 8px; box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1); margin-top: 2rem;">
            <h3 style="color: #333; margin-bottom: 1.5rem;">Quick Actions</h3>
            <div style="display: flex; gap: 1rem; flex-wrap: wrap;">
                <a href="<%= request.getContextPath() %>/EmployeeServlet?action=list" class="btn btn-primary">View All Employees</a>
                <a href="<%= request.getContextPath() %>/jsp/addEmployee.jsp" class="btn btn-success">Add New Employee</a>
                <a href="<%= request.getContextPath() %>/LoginServlet?action=logout" class="btn btn-danger">Logout</a>
            </div>
        </div>
        
        <!-- Information Section -->
        <div style="background: #f0f7ff; padding: 2rem; border-radius: 8px; margin-top: 2rem; border-left: 4px solid #667eea;">
            <h4 style="color: #667eea; margin-bottom: 1rem;">ℹ️ About This System</h4>
            <p style="color: #555; line-height: 1.8;">
                This Employee Management System allows you to efficiently manage employee records with full CRUD operations.
                You can add new employees, view existing records, update employee information, and delete records as needed.
                All data is securely stored in the database.
            </p>
        </div>
    </div>
    
    <!-- Footer -->
    <footer>
        <p>&copy; 2026 Employee Management System. All rights reserved.</p>
    </footer>
</body>
</html>
