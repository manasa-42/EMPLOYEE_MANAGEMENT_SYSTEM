<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page isErrorPage="true" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Error - Employee Management System</title>
    <link rel="stylesheet" href="<%= request.getContextPath() %>/css/style.css">
    <style>
        .error-container {
            display: flex;
            justify-content: center;
            align-items: center;
            height: 100vh;
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
        }
        .error-box {
            background: white;
            padding: 3rem;
            border-radius: 10px;
            box-shadow: 0 10px 25px rgba(0, 0, 0, 0.2);
            text-align: center;
        }
        .error-code {
            font-size: 3rem;
            color: #e74c3c;
            font-weight: bold;
        }
        .error-message {
            font-size: 1.5rem;
            color: #333;
            margin: 1rem 0;
        }
        .error-description {
            color: #666;
            margin: 1rem 0 2rem;
        }
        .back-button {
            display: inline-block;
            padding: 0.75rem 1.5rem;
            background: #667eea;
            color: white;
            text-decoration: none;
            border-radius: 5px;
            transition: background 0.3s;
        }
        .back-button:hover {
            background: #764ba2;
        }
    </style>
</head>
<body>
    <div class="error-container">
        <div class="error-box">
            <div class="error-code"><%= response.getStatus() %></div>
            <div class="error-message">
                <% 
                    if (response.getStatus() == 404) {
                        out.print("Page Not Found");
                    } else if (response.getStatus() == 500) {
                        out.print("Internal Server Error");
                    } else {
                        out.print("An Error Occurred");
                    }
                %>
            </div>
            <div class="error-description">
                <% if (exception != null) { %>
                    <%= exception.getMessage() %>
                <% } else { %>
                    The requested resource could not be found or processed.
                <% } %>
            </div>
            <a href="<%= request.getContextPath() %>/" class="back-button">Back to Home</a>
        </div>
    </div>
</body>
</html>
