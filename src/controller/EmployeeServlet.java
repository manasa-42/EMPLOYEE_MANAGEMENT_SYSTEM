package controller;

import dao.EmployeeDAO;
import model.Employee;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.sql.Date;
import java.util.List;
import java.util.regex.Pattern;
import java.util.regex.Matcher;

/**
 * Servlet for handling employee management operations.
 * This servlet handles CRUD operations for employees (Create, Read, Update, Delete).
 * All methods check for user authentication before processing.
 * 
 * @author Employee Management System
 * @version 1.0
 */
public class EmployeeServlet extends HttpServlet {
    
    private static final long serialVersionUID = 1L;
    // DAO object for employee database operations
    private EmployeeDAO employeeDAO = new EmployeeDAO();
    
    /**
     * Handles GET requests for viewing employees and employee details.
     * 
     * @param request the HTTP request
     * @param response the HTTP response
     * @throws ServletException if a servlet error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Check if user is authenticated
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("adminId") == null) {
            // Redirect to login page if not authenticated
            response.sendRedirect(request.getContextPath() + "/jsp/login.jsp");
            return;
        }
        
        // Get the action parameter
        String action = request.getParameter("action");
        
        // If action is null, navigate to employee list
        if (action == null) {
            action = "list";
        }
        
        // Handle different actions
        switch (action) {
            case "list":
                // Display all employees
                listEmployees(request, response);
                break;
            case "view":
                // Display single employee details
                viewEmployee(request, response);
                break;
            case "edit":
                // Display edit form for employee
                showEditForm(request, response);
                break;
            case "delete":
                // Delete an employee
                deleteEmployee(request, response);
                break;
            case "search":
                // Search for employees
                searchEmployees(request, response);
                break;
            default:
                // Default action - list employees
                listEmployees(request, response);
                break;
        }
    }
    
    /**
     * Handles POST requests for adding and updating employees.
     * 
     * @param request the HTTP request
     * @param response the HTTP response
     * @throws ServletException if a servlet error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Check if user is authenticated
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("adminId") == null) {
            // Redirect to login page if not authenticated
            response.sendRedirect(request.getContextPath() + "/jsp/login.jsp");
            return;
        }
        
        // Get the action parameter
        String action = request.getParameter("action");
        
        // Handle different actions
        if ("add".equals(action)) {
            // Add new employee
            addEmployee(request, response);
        } else if ("update".equals(action)) {
            // Update existing employee
            updateEmployee(request, response);
        }
    }
    
    /**
     * Displays a list of all employees.
     * 
     * @param request the HTTP request
     * @param response the HTTP response
     * @throws ServletException if a servlet error occurs
     * @throws IOException if an I/O error occurs
     */
    private void listEmployees(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        try {
            // Debug: check total employee count in database
            int totalCount = employeeDAO.getEmployeeCount();
            System.out.println("[DEBUG-SERVLET] Total employees in DB: " + totalCount);
            
            // Retrieve all employees from database
            List<Employee> employees = employeeDAO.getAllEmployees();
            // Debug: print list size to server log for troubleshooting
            System.out.println("[DEBUG-SERVLET] listEmployees found " + (employees == null ? 0 : employees.size()) + " employees");
            System.out.println("[DEBUG-SERVLET] Employees list is " + (employees == null ? "NULL" : "NOT NULL"));
            if (employees != null) {
                System.out.println("[DEBUG-SERVLET] Employees list size: " + employees.size());
                System.out.println("[DEBUG-SERVLET] Employees list empty: " + employees.isEmpty());
            }
            
            // Store employees list in request attribute
            request.setAttribute("employees", employees);
            // Forward to employee list view
            RequestDispatcher dispatcher = request.getRequestDispatcher("/jsp/viewEmployees.jsp");
            dispatcher.forward(request, response);
        } catch (Exception e) {
            // Print error trace
            System.err.println("[ERROR-SERVLET] Exception in listEmployees: " + e.getMessage());
            e.printStackTrace();
            // Set error message
            request.setAttribute("error", "Error retrieving employees: " + e.getMessage());
            // Forward to error page or list
            RequestDispatcher dispatcher = request.getRequestDispatcher("/jsp/viewEmployees.jsp");
            dispatcher.forward(request, response);
        }
    }
    
    /**
     * Displays details of a single employee.
     * 
     * @param request the HTTP request
     * @param response the HTTP response
     * @throws ServletException if a servlet error occurs
     * @throws IOException if an I/O error occurs
     */
    private void viewEmployee(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        try {
            // Get employee ID from request
            int employeeId = Integer.parseInt(request.getParameter("id"));
            // Retrieve employee details from database
            Employee employee = employeeDAO.getEmployeeById(employeeId);
            
            if (employee != null) {
                // Store employee details in request attribute
                request.setAttribute("employee", employee);
                // Forward to employee detail view
                RequestDispatcher dispatcher = request.getRequestDispatcher("/jsp/viewEmployee.jsp");
                dispatcher.forward(request, response);
            } else {
                // Set error message if employee not found
                request.setAttribute("error", "Employee not found!");
                // Forward to employee list
                listEmployees(request, response);
            }
        } catch (NumberFormatException e) {
            // Set error message for invalid ID format
            request.setAttribute("error", "Invalid employee ID!");
            // Forward to employee list
            listEmployees(request, response);
        }
    }
    
    /**
     * Displays the form to edit an employee.
     * 
     * @param request the HTTP request
     * @param response the HTTP response
     * @throws ServletException if a servlet error occurs
     * @throws IOException if an I/O error occurs
     */
    private void showEditForm(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        try {
            // Get employee ID from request
            int employeeId = Integer.parseInt(request.getParameter("id"));
            // Retrieve employee details from database
            Employee employee = employeeDAO.getEmployeeById(employeeId);
            
            if (employee != null) {
                // Store employee details in request attribute
                request.setAttribute("employee", employee);
                // Forward to edit employee form
                RequestDispatcher dispatcher = request.getRequestDispatcher("/jsp/editEmployee.jsp");
                dispatcher.forward(request, response);
            } else {
                // Set error message if employee not found
                request.setAttribute("error", "Employee not found!");
                // Forward to employee list
                listEmployees(request, response);
            }
        } catch (NumberFormatException e) {
            // Set error message for invalid ID format
            request.setAttribute("error", "Invalid employee ID!");
            // Forward to employee list
            listEmployees(request, response);
        }
    }
    
    /**
     * Deletes an employee from the database.
     * 
     * @param request the HTTP request
     * @param response the HTTP response
     * @throws ServletException if a servlet error occurs
     * @throws IOException if an I/O error occurs
     */
    private void deleteEmployee(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        try {
            // Get employee ID from request
            int employeeId = Integer.parseInt(request.getParameter("id"));
            // Delete the employee from database
            boolean deleted = employeeDAO.deleteEmployee(employeeId);
            
            if (deleted) {
                // Set success message
                request.setAttribute("success", "Employee deleted successfully!");
            } else {
                // Set error message if deletion fails
                request.setAttribute("error", "Error deleting employee!");
            }
            
            // Redirect to employee list
            response.sendRedirect(request.getContextPath() + "/EmployeeServlet?action=list");
        } catch (NumberFormatException e) {
            // Set error message for invalid ID format
            request.setAttribute("error", "Invalid employee ID!");
            // Redirect to employee list
            response.sendRedirect(request.getContextPath() + "/EmployeeServlet?action=list");
        }
    }
    
    /**
     * Adds a new employee to the database.
     * 
     * @param request the HTTP request containing employee details
     * @param response the HTTP response
     * @throws ServletException if a servlet error occurs
     * @throws IOException if an I/O error occurs
     */
    private void addEmployee(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        try {
            // Retrieve form data
            String fullName = request.getParameter("fullName");
            String email = request.getParameter("email");
            String phoneNumber = request.getParameter("phoneNumber");
            String department = request.getParameter("department");
            String designation = request.getParameter("designation");
            String salaryStr = request.getParameter("salary");
            
            // Validate required fields
            if (fullName == null || fullName.trim().isEmpty() ||
                email == null || email.trim().isEmpty() ||
                phoneNumber == null || phoneNumber.trim().isEmpty() ||
                department == null || department.trim().isEmpty() ||
                designation == null || designation.trim().isEmpty() ||
                salaryStr == null || salaryStr.trim().isEmpty()) {
                
                request.setAttribute("error", "All fields are required!");
                RequestDispatcher dispatcher = request.getRequestDispatcher("/jsp/addEmployee.jsp");
                dispatcher.forward(request, response);
                return;
            }

            // Server-side validation patterns
            Pattern namePattern = Pattern.compile("^[a-zA-Z\\s]+$");
            Pattern emailPattern = Pattern.compile("^[a-zA-Z][a-zA-Z0-9._%+-]*@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$");
            Pattern phoneExact = Pattern.compile("^\\d{10}$");

            // Validate name length (minimum 2 characters)
            if (fullName.trim().length() < 2) {
                request.setAttribute("error", "Full name must be at least 2 characters long.");
                RequestDispatcher dispatcher = request.getRequestDispatcher("/jsp/addEmployee.jsp");
                dispatcher.forward(request, response);
                return;
            }

            String fullNameTrim = fullName.trim();
            String emailTrim = email.trim();
            String phoneDigits = phoneNumber.replaceAll("\\D", "");

            Matcher nm = namePattern.matcher(fullNameTrim);
            Matcher em = emailPattern.matcher(emailTrim);
            Matcher ph = phoneExact.matcher(phoneDigits);

            if (!nm.matches()) {
                request.setAttribute("error", "Error: Full name must contain ONLY alphabets (A-Z, a-z) and spaces - NO numbers or symbols allowed.");
                RequestDispatcher dispatcher = request.getRequestDispatcher("/jsp/addEmployee.jsp");
                dispatcher.forward(request, response);
                return;
            }

            if (!em.matches()) {
                request.setAttribute("error", "Please enter a valid corporate-style email (must start with a letter).");
                RequestDispatcher dispatcher = request.getRequestDispatcher("/jsp/addEmployee.jsp");
                dispatcher.forward(request, response);
                return;
            }

            if (!ph.matches()) {
                request.setAttribute("error", "Phone number must contain exactly 10 digits.");
                RequestDispatcher dispatcher = request.getRequestDispatcher("/jsp/addEmployee.jsp");
                dispatcher.forward(request, response);
                return;
            }

            // Parse salary to double
            double salary = Double.parseDouble(salaryStr);

            // Create new employee object using cleaned values
            Employee employee = new Employee(fullNameTrim, emailTrim, phoneDigits, department, designation, salary);
            boolean added = employeeDAO.addEmployee(employee);

            // Debug: log result of add operation
            System.out.println("[DEBUG] addEmployee result: " + added + " for email=" + emailTrim);

            if (added) {
                // Redirect to employee list with success message
                request.setAttribute("success", "Employee added successfully!");
                response.sendRedirect(request.getContextPath() + "/EmployeeServlet?action=list");
            } else {
                // Set error message if addition fails
                request.setAttribute("error", "Error adding employee!");
                RequestDispatcher dispatcher = request.getRequestDispatcher("/jsp/addEmployee.jsp");
                dispatcher.forward(request, response);
            }
        } catch (NumberFormatException e) {
            // Set error message for invalid number format
            request.setAttribute("error", "Invalid salary or date format!");
                RequestDispatcher dispatcher = request.getRequestDispatcher("/jsp/addEmployee.jsp");
            dispatcher.forward(request, response);
        } catch (Exception e) {
            // Print error trace
            e.printStackTrace();
            // Set error message
            request.setAttribute("error", "Error: " + e.getMessage());
            RequestDispatcher dispatcher = request.getRequestDispatcher("/jsp/addEmployee.jsp");
            dispatcher.forward(request, response);
        }
    }
    
    /**
     * Updates an existing employee in the database.
     * 
     * @param request the HTTP request containing updated employee details
     * @param response the HTTP response
     * @throws ServletException if a servlet error occurs
     * @throws IOException if an I/O error occurs
     */
    private void updateEmployee(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        try {
            // Retrieve form data
            int employeeId = Integer.parseInt(request.getParameter("employeeId"));
            String fullName = request.getParameter("fullName");
            String email = request.getParameter("email");
            String phoneNumber = request.getParameter("phoneNumber");
            String department = request.getParameter("department");
            String designation = request.getParameter("designation");
            String salaryStr = request.getParameter("salary");
            
            // Validate required fields
            if (fullName == null || fullName.trim().isEmpty() ||
                email == null || email.trim().isEmpty() ||
                phoneNumber == null || phoneNumber.trim().isEmpty() ||
                department == null || department.trim().isEmpty() ||
                designation == null || designation.trim().isEmpty() ||
                salaryStr == null || salaryStr.trim().isEmpty()) {
                
                request.setAttribute("error", "All fields are required!");
                RequestDispatcher dispatcher = request.getRequestDispatcher("/jsp/editEmployee.jsp");
                dispatcher.forward(request, response);
                return;
            }

            // Server-side validation patterns
            Pattern namePattern = Pattern.compile("^[a-zA-Z\\s]+$");
            Pattern emailPattern = Pattern.compile("^[a-zA-Z][a-zA-Z0-9._%+-]*@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$");
            Pattern phoneExact = Pattern.compile("^\\d{10}$");

            // Validate name length (minimum 2 characters)
            if (fullName.trim().length() < 2) {
                request.setAttribute("error", "Full name must be at least 2 characters long.");
                RequestDispatcher dispatcher = request.getRequestDispatcher("/jsp/editEmployee.jsp");
                dispatcher.forward(request, response);
                return;
            }

            String fullNameTrim = fullName.trim();
            String emailTrim = email.trim();
            String phoneDigits = phoneNumber.replaceAll("\\D", "");

            Matcher nm = namePattern.matcher(fullNameTrim);
            Matcher em = emailPattern.matcher(emailTrim);
            Matcher ph = phoneExact.matcher(phoneDigits);

            if (!nm.matches()) {
                request.setAttribute("error", "Error: Full name must contain ONLY alphabets (A-Z, a-z) and spaces - NO numbers or symbols allowed.");
                RequestDispatcher dispatcher = request.getRequestDispatcher("/jsp/editEmployee.jsp");
                dispatcher.forward(request, response);
                return;
            }

            if (!em.matches()) {
                request.setAttribute("error", "Please enter a valid corporate-style email (must start with a letter).");
                RequestDispatcher dispatcher = request.getRequestDispatcher("/jsp/editEmployee.jsp");
                dispatcher.forward(request, response);
                return;
            }

            if (!ph.matches()) {
                request.setAttribute("error", "Phone number must contain exactly 10 digits.");
                RequestDispatcher dispatcher = request.getRequestDispatcher("/jsp/editEmployee.jsp");
                dispatcher.forward(request, response);
                return;
            }

            // Parse salary to double
            double salary = Double.parseDouble(salaryStr);

            // Create employee object with updated data using cleaned values
            Employee employee = new Employee(employeeId, fullNameTrim, emailTrim, phoneDigits, department, designation, salary);
            boolean updated = employeeDAO.updateEmployee(employee);

            if (updated) {
                // Redirect to employee list
                response.sendRedirect(request.getContextPath() + "/EmployeeServlet?action=list");
            } else {
                // Set error message if update fails
                request.setAttribute("error", "Error updating employee!");
                RequestDispatcher dispatcher = request.getRequestDispatcher("/jsp/editEmployee.jsp");
                dispatcher.forward(request, response);
            }
        } catch (NumberFormatException e) {
            // Set error message for invalid number format
            request.setAttribute("error", "Invalid salary or date format!");
            RequestDispatcher dispatcher = request.getRequestDispatcher("/jsp/editEmployee.jsp");
            dispatcher.forward(request, response);
        } catch (Exception e) {
            // Print error trace
            e.printStackTrace();
            // Set error message
            request.setAttribute("error", "Error: " + e.getMessage());
            RequestDispatcher dispatcher = request.getRequestDispatcher("/jsp/editEmployee.jsp");
            dispatcher.forward(request, response);
        }
    }
    
    /**
     * Searches for employees by name or email.
     * 
     * @param request the HTTP request
     * @param response the HTTP response
     * @throws ServletException if a servlet error occurs
     * @throws IOException if an I/O error occurs
     */
    private void searchEmployees(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        try {
            // Get search term from request
            String searchTerm = request.getParameter("searchTerm");
            
            // Validate search term
            if (searchTerm == null || searchTerm.trim().isEmpty()) {
                // Set error message
                request.setAttribute("error", "Search term cannot be empty!");
                // Forward to employee list
                listEmployees(request, response);
                return;
            }
            
            // Search employees by name or email
            List<Employee> employees = employeeDAO.searchEmployees(searchTerm);
            // Store search results in request attribute
            request.setAttribute("employees", employees);
            request.setAttribute("searchTerm", searchTerm);
            // Forward to employee list view
            RequestDispatcher dispatcher = request.getRequestDispatcher("/jsp/viewEmployees.jsp");
            dispatcher.forward(request, response);
        } catch (Exception e) {
            // Print error trace
            e.printStackTrace();
            // Set error message
            request.setAttribute("error", "Error searching employees: " + e.getMessage());
            // Forward to employee list
            listEmployees(request, response);
        }
    }
}
