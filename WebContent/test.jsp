<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.sql.*" %>
<%@ page import="util.DBConnection" %>
<%@ page import="dao.EmployeeDAO" %>
<%@ page import="model.Employee" %>
<%@ page import="java.util.List" %>
<!DOCTYPE html>
<html>
<head>
    <title>Database Connection Test</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 20px; background: #f5f5f5; }
        .container { max-width: 800px margin: 0 auto; background: white; padding: 20px; border-radius: 8px; box-shadow: 0 2px 8px rgba(0,0,0,0.1); }
        .test-block { margin: 20px 0; padding: 15px; border: 1px solid #ddd; border-radius: 5px; }
        .success { background: #d4edda; border-color: #c3e6cb; color: #155724; }
        .info { background: #d1ecf1; border-color: #bee5eb; color: #0c5460; }
        .error { background: #f8d7da; border-color: #f5c6cb; color: #721c24; }
        .warning { background: #fff3cd; border-color: #ffeaa7; color: #856404; }
        h2 { margin-top: 0; }
        pre { background: #f4f4f4; padding: 10px; border-radius: 3px; overflow-x: auto; font-size: 12px; }
        code { font-family: 'Courier New', monospace; }
    </style>
</head>
<body>
    <div class="container">
        <h1>🔧 Employee Database Diagnostic Test</h1>
        
        <%
            out.println("<div class='test-block info'><h2>Test 1: Direct SQL Query Test</h2>");
            try {
                Connection conn = DBConnection.getConnection();
                out.println("<p><strong>✓ Database Connection:</strong> SUCCESS</p>");
                
                String sql = "SELECT COUNT(*) as cnt FROM employees";
                PreparedStatement ps = conn.prepareStatement(sql);
                ResultSet rs = ps.executeQuery();
                if (rs.next()) {
                    int count = rs.getInt("cnt");
                    out.println("<p><strong>Employee Count (COUNT):</strong> " + count + " rows</p>");
                }
                rs.close();
                ps.close();
                
                // Now test SELECT *
                sql = "SELECT employeeId, fullName, email FROM employees LIMIT 3";
                ps = conn.prepareStatement(sql);
                rs = ps.executeQuery();
                int resultCount = 0;
                out.println("<p><strong>Sample SELECT Query Result:</strong></p><pre>");
                while (rs.next()) {
                    resultCount++;
                    out.println("Row " + resultCount + ": ID=" + rs.getInt("employeeId") + ", Name=" + rs.getString("fullName") + ", Email=" + rs.getString("email"));
                }
                out.println("</pre>");
                if (resultCount == 0) {
                    out.println("<p class='error'><strong>⚠ WARNING:</strong> SELECT returned 0 rows but COUNT showed data!</p>");
                }
                rs.close();
                ps.close();
                conn.close();
                
            } catch (Exception e) {
                out.println("<div class='error'><strong>✗ Error:</strong> " + e.getMessage() + "</div>");
                e.printStackTrace(response.getWriter());
            }
            out.println("</div>");
        %>
        
        <%
            out.println("<div class='test-block info'><h2>Test 2: DAO getEmployeeCount() Test</h2>");
            try {
                EmployeeDAO dao = new EmployeeDAO();
                int count = dao.getEmployeeCount();
                out.println("<p><strong>Result:</strong> " + count + " employees in database</p>");
            } catch (Exception e) {
                out.println("<div class='error'><strong>✗ Error:</strong> " + e.getMessage() + "</div>");
            }
            out.println("</div>");
        %>
        
        <%
            out.println("<div class='test-block info'><h2>Test 3: DAO getAllEmployees() Test</h2>");
            try {
                EmployeeDAO dao = new EmployeeDAO();
                List<Employee> empList = dao.getAllEmployees();
                out.println("<p><strong>Result:</strong> " + (empList == null ? "NULL" : empList.size()) + " employees retrieved</p>");
                
                if (empList != null && !empList.isEmpty()) {
                    out.println("<p><strong>Employees:</strong></p><pre>");
                    for (Employee emp : empList) {
                        out.println(emp.getEmployeeId() + " - " + emp.getFullName() + " (" + emp.getEmail() + ")");
                    }
                    out.println("</pre>");
                } else {
                    out.println("<p class='error'><strong>⚠ Result:</strong> Empty list returned</p>");
                }
            } catch (Exception e) {
                out.println("<div class='error'><strong>✗ Error:</strong> " + e.getMessage() + "</div>");
                e.printStackTrace(response.getWriter());
            }
            out.println("</div>");
        %>
        
        <%
            out.println("<div class='test-block success'><h2>✓ Diagnostics Complete</h2>");
            out.println("<p><a href='" + request.getContextPath() + "/jsp/viewEmployees.jsp'>Back to Employee List</a></p>");
            out.println("</div>");
        %>
    </div>
</body>
</html>
