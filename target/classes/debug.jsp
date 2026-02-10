<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.sql.*" %>
<%@ page import="util.DBConnection" %>
<%@ page import="dao.EmployeeDAO" %>
<%@ page import="model.Employee" %>
<%@ page import="java.util.List" %>
<!DOCTYPE html>
<html>
<head>
    <title>Debug - Employee Count</title>
    <style>
        body { font-family: Arial; margin: 20px; background: #f0f0f0; }
        .container { background: white; padding: 20px; border-radius: 5px; max-width: 800px; }
        .success { background: #d4edda; border: 1px solid #c3e6cb; color: #155724; padding: 10px; margin: 10px 0; border-radius: 3px; }
        .error { background: #f8d7da; border: 1px solid #f5c6cb; color: #721c24; padding: 10px; margin: 10px 0; border-radius: 3px; }
        .info { background: #d1ecf1; border: 1px solid #bee5eb; color: #0c5460; padding: 10px; margin: 10px 0; border-radius: 3px; }
        table { width: 100%; border-collapse: collapse; margin-top: 20px; }
        th, td { border: 1px solid #ddd; padding: 8px; text-align: left; }
        th { background: #667eea; color: white; }
        code { background: #f4f4f4; padding: 2px 5px; border-radius: 3px; }
        pre { background: #f4f4f4; padding: 10px; border-radius: 3px; overflow-x: auto; font-size: 12px; }
    </style>
</head>
<body>
    <div class="container">
        <h1>Database Debugging Tool</h1>
        
        <%
            try {
                // Test 1: Direct raw query test
                out.println("<h2>Test 1: Raw  SQL Query Test</h2>");
                Connection rawConn = DBConnection.getConnection();
                String selectQuery = "SELECT * FROM employees";
                Statement stmt = rawConn.createStatement();
                ResultSet rawRs = stmt.executeQuery(selectQuery);
                
                int rawRowCount = 0;
                while (rawRs.next()) {
                    rawRowCount++;
                }
                out.println("<div class='info'><strong>Raw Query Result:</strong> " + rawRowCount + " rows returned</div>");
                
                rawRs.close();
                stmt.close();
                rawConn.close();
                
                // Test 2: DAO Count test
                out.println("<h2>Test 2: DAO Count Method</h2>");
                EmployeeDAO dao = new EmployeeDAO();
                int count = dao.getEmployeeCount();
                out.println("<div class='success'><strong>✓ Database Connection: SUCCESS</strong></div>");
                out.println("<div class='info'><strong>Total Employees in Database (COUNT):</strong> " + count + "</div>");
                
                // Test 3: DAO getAllEmployees test
                out.println("<h2>Test 3: DAO getAllEmployees Method</h2>");
                List<Employee> employees = dao.getAllEmployees();
                out.println("<div class='info'><strong>Employees Retrieved:</strong> " + (employees == null ? "NULL" : employees.size()) + "</div>");
                
                if (employees != null && !employees.isEmpty()) {
                    out.println("<table>");
                    out.println("<tr><th>ID</th><th>Name</th><th>Email</th><th>Department</th><th>Salary</th><th>Joining Date</th></tr>");
                    for (Employee emp : employees) {
                        out.println("<tr>");
                        out.println("<td>" + emp.getEmployeeId() + "</td>");
                        out.println("<td>" + emp.getFullName() + "</td>");
                        out.println("<td>" + emp.getEmail() + "</td>");
                        out.println("<td>" + emp.getDepartment() + "</td>");
                        out.println("<td>₹" + emp.getSalary() + "</td>");
                        out.println("<td>" + emp.getDateOfJoining() + "</td>");
                        out.println("</tr>");
                    }
                    out.println("</table>");
                } else {
                    out.println("<div class='error'><strong>⚠ No employees found!</strong><br />");
                    out.println("Raw Query: " + rawRowCount + " rows<br />");
                    out.println("COUNT Query: " + count + " rows<br />");
                    out.println("DAO Method: 0 rows<br />");
                    out.println("This indicates the query is not retrieving rows properly in the DAO method.</div>");
                }
                
            } catch (Exception e) {
                out.println("<div class='error'><strong>✗ Error:</strong><br>");
                out.println("Exception: " + e.getClass().getName() + "<br>");
                out.println("Message: " + e.getMessage() + "</div>");
                out.println("<pre>");
                e.printStackTrace(response.getWriter());
                out.println("</pre>");
            }
        %>
        
        <p style="margin-top: 20px; font-size: 12px; color: #666;">
            <a href="<%= request.getContextPath() %>/jsp/dashboard.jsp">Back to Dashboard</a>
        </p>
    </div>
</body>
</html>
