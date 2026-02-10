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
    <title>Edit Employee - Employee Management System</title>
    <link rel="stylesheet" href="<%= request.getContextPath() %>/css/style.css">
    <style>
        /* Real-time validation styling */
        .form-group input, .form-group select {
            border: 2px solid #ddd;
            transition: all 0.3s ease;
        }
        .form-group input:focus, .form-group select:focus {
            outline: none;
            border-color: #667eea;
            box-shadow: 0 0 5px rgba(102, 126, 234, 0.3);
        }
        .form-group input.is-valid {
            border-color: #48bb78;
            background-color: #f0fdf4;
        }
        .form-group input.is-invalid {
            border-color: #f56565;
            background-color: #fdf2f2;
        }
        .validation-message {
            font-size: 0.85rem;
            margin-top: 0.5rem;
            padding: 0.5rem;
            border-radius: 4px;
            font-weight: 500;
            display: none;
        }
        .validation-message.error {
            display: block;
            color: #c53030;
            background-color: #fed7d7;
        }
        .validation-message.success {
            display: block;
            color: #22543d;
            background-color: #c6f6d5;
        }
        .btn:disabled {
            opacity: 0.5;
            cursor: not-allowed;
        }
        .btn:disabled:hover {
            transform: none;
            box-shadow: none;
        }
    </style>
    <script>
        const patterns = {
            name: /^[A-Za-z\s]+$/,
            email: /^[a-zA-Z][a-zA-Z0-9._%+-]*@[a-zA-Z0-9.-]+\.[a-zA-Z]{2,}$/,
            phone: /^[0-9]{10}$/
        };

        function validateName(value) {
            if (value.trim() === '') return { valid: false, message: '❌ Name is required' };
            if (!patterns.name.test(value)) return { valid: false, message: '❌ Name must contain ONLY letters (A-Z, a-z) and spaces - NO numbers or symbols' };
            if (value.trim().length < 2) return { valid: false, message: '❌ Name must be at least 2 characters' };
            return { valid: true, message: '✓ Valid name' };
        }

        function validateEmail(value) {
            if (value.trim() === '') return { valid: false, message: '❌ Email is required' };
            if (!patterns.email.test(value)) return { valid: false, message: '❌ Please enter a valid email address (must start with a letter)' };
            return { valid: true, message: '✓ Email is valid' };
        }

        function validateEmail(value) {
            if (value.trim() === '') return { valid: false, message: '❌ Email is required' };
            if (!patterns.email.test(value)) return { valid: false, message: '❌ Please enter a valid email address' };
            return { valid: true, message: '✓ Email is valid' };
        }

        function validatePhone(value) {
            const digits = value.replace(/\D/g, '');
            if (value.trim() === '') return { valid: false, message: '❌ Phone number is required' };
            if (!patterns.phone.test(digits)) return { valid: false, message: '❌ Phone number must be exactly 10 digits' };
            return { valid: true, message: '✓ Phone number is valid' };
        }

        function updateValidation(input, validation) {
            const formGroup = input.closest('.form-group');
            const messageDiv = formGroup.querySelector('.validation-message');
            if (!messageDiv) return;
            messageDiv.style.display = 'flex';
            messageDiv.setAttribute('role', 'status');

            if (validation.valid) {
                input.classList.remove('is-invalid');
                input.classList.add('is-valid');
                messageDiv.className = 'validation-message success';
                messageDiv.textContent = validation.message;
                input.setAttribute('aria-invalid', 'false');
            } else {
                input.classList.remove('is-valid');
                input.classList.add('is-invalid');
                messageDiv.className = 'validation-message error';
                messageDiv.textContent = validation.message;
                input.setAttribute('aria-invalid', 'true');
            }
        }

        function validateFormBeforeSubmit() {
            const nameVal = validateName(document.getElementById('fullName').value);
            const emailVal = validateEmail(document.getElementById('email').value);
            const phoneVal = validatePhone(document.getElementById('phoneNumber').value);
            if (!nameVal.valid || !emailVal.valid || !phoneVal.valid) return false;
            return true;
        }

        document.addEventListener('DOMContentLoaded', function() {
            const fullName = document.getElementById('fullName');
            const email = document.getElementById('email');
            const phone = document.getElementById('phoneNumber');

            fullName.addEventListener('input', function() {
                // Remove any non-alphabetic characters and non-spaces immediately
                this.value = this.value.replace(/[^a-zA-Z\s]/g, '');
                updateValidation(this, validateName(this.value));
            });
            fullName.addEventListener('blur', function() {
                updateValidation(this, validateName(this.value));
            });

            email.addEventListener('input', function() {
                updateValidation(this, validateEmail(this.value));
            });
            email.addEventListener('blur', function() {
                updateValidation(this, validateEmail(this.value));
            });

            phone.addEventListener('input', function() {
                this.value = this.value.replace(/[^0-9]/g, '').substring(0, 10);
                updateValidation(this, validatePhone(this.value));
            });
            phone.addEventListener('blur', function() {
                updateValidation(this, validatePhone(this.value));
            });
        });
    </script>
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
            <h1>Edit Employee</h1>
            <p>Update employee information (ID: <%= employee.getEmployeeId() %>)</p>
        </div>
        
        <!-- Display error message if exists -->
        <% if (request.getAttribute("error") != null) { %>
            <div class="alert alert-danger" style="margin-bottom: 2rem;">
                <span class="alert-icon">✕</span>
                <%= request.getAttribute("error") %>
            </div>
        <% } %>
        
        <!-- Edit Employee Form -->
        <div class="form-container">
            <form method="POST" action="<%= request.getContextPath() %>/EmployeeServlet" onsubmit="return validateFormBeforeSubmit();">
                <!-- Hidden Action Field -->
                <input type="hidden" name="action" value="update">
                <!-- Hidden Employee ID Field -->
                <input type="hidden" id="employeeId" name="employeeId" value="<%= employee.getEmployeeId() %>">
                
                <!-- Full Name Field -->
                <div class="form-group">
                    <label for="fullName">Full Name:</label>
                    <input type="text" id="fullName" name="fullName" required 
                           placeholder="e.g., John Doe" maxlength="100"
                           value="<%= employee.getFullName() %>">
                    <div class="validation-message"></div>
                    <small style="color: #666;">Required - Only alphabets and spaces</small>
                </div>
                
                <!-- Email Field -->
                <div class="form-group">
                    <label for="email">Email:</label>
                    <input type="email" id="email" name="email" required 
                           placeholder="e.g., john.doe@company.com" maxlength="100" value="<%= employee.getEmail() %>">
                    <div class="validation-message"></div>
                    <small style="color: #666;">Required - Valid email format</small>
                </div>
                
                <!-- Phone Number Field -->
                <div class="form-group">
                    <label for="phoneNumber">Phone Number:</label>
                    <input type="tel" id="phoneNumber" name="phoneNumber" required 
                           placeholder="e.g., 9876543210" maxlength="10" inputmode="numeric" value="<%= employee.getPhoneNumber() %>">
                    <div class="validation-message"></div>
                    <small style="color: #666;">Required - Exactly 10 digits</small>
                </div>
                
                <!-- Department Field -->
                <div class="form-group">
                    <label for="department">Department:</label>
                    <select id="department" name="department" required>
                        <option value="">-- Select Department --</option>
                        <option value="HR" <%= "HR".equals(employee.getDepartment()) ? "selected" : "" %>>HR</option>
                        <option value="IT" <%= "IT".equals(employee.getDepartment()) ? "selected" : "" %>>IT</option>
                        <option value="Finance" <%= "Finance".equals(employee.getDepartment()) ? "selected" : "" %>>Finance</option>
                        <option value="Sales" <%= "Sales".equals(employee.getDepartment()) ? "selected" : "" %>>Sales</option>
                        <option value="Marketing" <%= "Marketing".equals(employee.getDepartment()) ? "selected" : "" %>>Marketing</option>
                        <option value="Operations" <%= "Operations".equals(employee.getDepartment()) ? "selected" : "" %>>Operations</option>
                        <option value="Other" <%= "Other".equals(employee.getDepartment()) ? "selected" : "" %>>Other</option>
                    </select>
                    <small style="color: #666;">Required</small>
                </div>
                
                <!-- Designation Field -->
                <div class="form-group">
                    <label for="designation">Designation:</label>
                    <input type="text" id="designation" name="designation" required 
                           placeholder="Enter designation (e.g., Manager, Developer)" maxlength="100" value="<%= employee.getDesignation() %>">
                    <small style="color: #666;">Required</small>
                </div>
                
                <!-- Salary Field -->
                <div class="form-group">
                    <label for="salary">Salary:</label>
                    <input type="number" id="salary" name="salary" required 
                           placeholder="Enter salary amount" step="0.01" min="0" value="<%= employee.getSalary() %>">
                    <small style="color: #666;">Required - Must be positive number</small>
                </div>
                
                <!-- Date of Joining removed -->
                
                <!-- Form Buttons -->
                <div class="form-buttons">
                    <button type="submit" class="btn btn-warning">✓ Update Employee</button>
                    <a href="<%= request.getContextPath() %>/EmployeeServlet?action=list" class="btn btn-secondary">✕ Cancel</a>
                </div>
            </form>
        </div>
    </div>
    
    <!-- Footer -->
    <footer>
        <p>&copy; 2026 Employee Management System. All rights reserved.</p>
    </footer>
</body>
</html>
