<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Employee Management System - Login</title>
    <link rel="stylesheet" href="<%= request.getContextPath() %>/css/style.css">
</head>
<body>
    <!-- Login Container -->
    <div class="login-container">
        <div class="login-box">
            <h2>Employee Management System</h2>
            <p style="text-align: center; color: #666; margin-bottom: 2rem;">Admin Login</p>
            
            <!-- Display error message if exists -->
            <% if (request.getAttribute("error") != null) { %>
                <div class="alert alert-danger">
                    <span class="alert-icon">✕</span>
                    <%= request.getAttribute("error") %>
                </div>
            <% } %>
            
            <!-- Login Form -->
            <form method="POST" action="<%= request.getContextPath() %>/LoginServlet">
                <!-- Username Field -->
                <div class="form-group">
                    <label for="username">Username:</label>
                    <input type="text" id="username" name="username" required 
                           placeholder="Enter your username">
                </div>
                
                <!-- Password Field -->
                <div class="form-group">
                    <label for="password">Password:</label>
                    <input type="password" id="password" name="password" required 
                           placeholder="Enter your password">
                </div>
                
                <!-- Submit Button -->
                <button type="submit" class="btn btn-primary" style="width: 100%; padding: 0.875rem;">
                    LOGIN
                </button>
            </form>
        </div>
    </div>
</body>
</html>
