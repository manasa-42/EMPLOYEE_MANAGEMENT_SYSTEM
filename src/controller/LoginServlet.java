package controller;

import dao.AdminDAO;
import model.Admin;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

/**
 * Servlet for handling admin login and logout operations.
 * This servlet manages authentication and session control.
 * 
 * @author Employee Management System
 * @version 1.0
 */
public class LoginServlet extends HttpServlet {
    
    private static final long serialVersionUID = 1L;
    // DAO object for admin database operations
    private AdminDAO adminDAO = new AdminDAO();
    
    /**
     * Handles GET requests - displays the login page.
     * 
     * @param request the HTTP request
     * @param response the HTTP response
     * @throws ServletException if a servlet error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Get the action parameter
        String action = request.getParameter("action");
        
        // Check if logout action is requested
        if (action != null && action.equals("logout")) {
            // Get the current session
            HttpSession session = request.getSession();
            // Invalidate the session to clear all data
            session.invalidate();
            // Redirect to login page
            response.sendRedirect(request.getContextPath() + "/jsp/login.jsp");
            return;
        }
        
        // Forward to login page for regular GET requests
        RequestDispatcher dispatcher = request.getRequestDispatcher("/jsp/login.jsp");
        dispatcher.forward(request, response);
    }
    
    /**
     * Handles POST requests - processes login credentials.
     * 
     * @param request the HTTP request containing login credentials
     * @param response the HTTP response
     * @throws ServletException if a servlet error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Retrieve username and password from form
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        
        // Validate input
        if (username == null || username.trim().isEmpty() || 
            password == null || password.trim().isEmpty()) {
            // Set error attribute if inputs are empty
            request.setAttribute("error", "Username and password are required!");
            // Forward back to login page
            RequestDispatcher dispatcher = request.getRequestDispatcher("/jsp/login.jsp");
            dispatcher.forward(request, response);
            return;
        }
        
        // Authenticate using AdminDAO
        Admin admin = adminDAO.authenticate(username, password);
        
        // Check if authentication was successful
        if (admin != null) {
            // Create session to store admin information
            HttpSession session = request.getSession();
            // Store admin ID in session
            session.setAttribute("adminId", admin.getAdminId());
            // Store username in session
            session.setAttribute("username", admin.getUsername());
            // Set session timeout to 30 minutes
            session.setMaxInactiveInterval(30 * 60);
            
            // Redirect to employee dashboard
            response.sendRedirect(request.getContextPath() + "/jsp/dashboard.jsp");
        } else {
            // Set error message if login fails
            request.setAttribute("error", "Invalid username or password!");
            // Forward back to login page
            RequestDispatcher dispatcher = request.getRequestDispatcher("/jsp/login.jsp");
            dispatcher.forward(request, response);
        }
    }
}
