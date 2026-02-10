<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="model.Employee" %>
<%@ page import="java.util.List" %>
<%
    // Check if user is logged in
    if (session == null || session.getAttribute("adminId") == null) {
        response.sendRedirect(request.getContextPath() + "/jsp/login.jsp");
        return;
    }
    
    // Get employees list from request
    @SuppressWarnings("unchecked")
    List<Employee> employees = (List<Employee>) request.getAttribute("employees");
    String searchTerm = (String) request.getAttribute("searchTerm");
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>View Employees - Employee Management System</title>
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
            <h1>Employee List</h1>
            <p>View and manage all employee records</p>
        </div>
        
        <!-- Display error message if exists -->
        <% if (request.getAttribute("error") != null) { %>
            <div class="alert alert-danger" style="margin-bottom: 2rem;">
                <span class="alert-icon">✕</span>
                <%= request.getAttribute("error") %>
            </div>
        <% } %>
        
        <!-- Display success message if exists -->
        <% if (request.getAttribute("success") != null) { %>
            <div class="alert alert-success" style="margin-bottom: 2rem;">
                <span class="alert-icon">✓</span>
                <%= request.getAttribute("success") %>
            </div>
        <% } %>
        
        <!-- Search Container -->
        <div class="search-container">
            <form method="GET" action="<%= request.getContextPath() %>/EmployeeServlet" style="display: flex; gap: 1rem; width: 100%;">
                <!-- Hidden Action Field -->
                <input type="hidden" name="action" value="search">
                <!-- Search Input -->
                <input type="text" name="searchTerm" placeholder="Search by name or email..." 
                       value="<%= searchTerm != null ? searchTerm : "" %>" style="flex: 1;">
                <!-- Search Button -->
                <button type="submit" class="btn btn-primary">Search</button>
                <!-- Clear Search Button -->
                <a href="<%= request.getContextPath() %>/EmployeeServlet?action=list" class="btn btn-secondary">Clear</a>
            </form>
        </div>
        
        <!-- Action Buttons -->
        <div style="display: flex; gap: 1rem; margin-bottom: 2rem; flex-wrap: wrap;">
            <a href="<%= request.getContextPath() %>/jsp/addEmployee.jsp" class="btn btn-success">➕ Add New Employee</a>
            <a href="<%= request.getContextPath() %>/EmployeeServlet?action=list" class="btn btn-primary">🔄 Refresh</a>
        </div>
        
        <!-- Check if employees list is empty -->
        <% if (employees == null || employees.isEmpty()) { %>
            <div class="alert alert-info">
                <span class="alert-icon">ℹ️</span>
                <% if (searchTerm != null && !searchTerm.isEmpty()) { %>
                    No employees found matching "<%= searchTerm %>". <a href="<%= request.getContextPath() %>/EmployeeServlet?action=list">View all employees</a>
                <% } else { %>
                    No employees found in the system. <a href="<%= request.getContextPath() %>/jsp/addEmployee.jsp">Add the first employee</a>
                <% } %>
            </div>
        <% } else { %>
            <!-- Employees Table -->
            <div class="table-container">
                <table class="table">
                    <!-- Table Header -->
                    <thead>
                        <tr>
                            <th>ID</th>
                            <th>Name</th>
                            <th>Email</th>
                            <th>Phone</th>
                            <th>Department</th>
                            <th>Designation</th>
                            <th>Salary</th>
                            <th>Actions</th>
                        </tr>
                    </thead>
                    <!-- Table Body -->
                    <tbody>
                        <% for (Employee emp : employees) { %>
                            <tr>
                                <td><strong><%= emp.getEmployeeId() %></strong></td>
                                <td><%= emp.getFullName() %></td>
                                <td><%= emp.getEmail() %></td>
                                <td><%= emp.getPhoneNumber() %></td>
                                <td><%= emp.getDepartment() %></td>
                                <td><%= emp.getDesignation() %></td>
                                <td>₹<%= String.format("%.2f", emp.getSalary()) %></td>
                                          <td>
                                                <div class="action-buttons">
                                                     <!-- View Button -->
                                                     <a href="<%= request.getContextPath() %>/EmployeeServlet?action=view&id=<%= emp.getEmployeeId() %>" 
                                                         class="btn btn-primary btn-sm">👁️ View</a>
                                                </div>
                                          </td>
                            </tr>
                        <% } %>
                    </tbody>
                </table>
            </div>
            
            <!-- Table Statistics -->
            <div style="margin-top: 1.5rem; padding: 1rem; background: #f0f7ff; border-radius: 4px; border-left: 4px solid #667eea;">
                <p style="color: #555; margin: 0;">
                    <strong>Total Employees:</strong> <%= employees.size() %>
                    <% if (searchTerm != null && !searchTerm.isEmpty()) { %>
                        | <strong>Search Results for:</strong> "<%= searchTerm %>"
                    <% } %>
                </p>
            </div>
        <% } %>
    </div>
    
    <!-- Footer -->
    <footer>
        <p>&copy; 2026 Employee Management System. All rights reserved.</p>
    </footer>
</body>
</html>
