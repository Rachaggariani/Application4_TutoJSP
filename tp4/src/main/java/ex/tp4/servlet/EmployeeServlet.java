package ex.tp4.servlet;

import ex.tp4.dao.EmployeeDAO;
import ex.tp4.model.Employee;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Enumeration;

public class EmployeeServlet extends HttpServlet {
    
    private EmployeeDAO employeeDAO;
    
    @Override
    public void init() throws ServletException {
        employeeDAO = new EmployeeDAO();
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String action = request.getParameter("action");
        
        if (action == null) {
            action = "list";
        }
        
        try {
            switch (action) {
                case "new":
                    showNewForm(request, response);
                    break;
                case "edit":
                    showEditForm(request, response);
                    break;
                case "delete":
                    deleteEmployee(request, response);
                    break;
                default:
                    listEmployees(request, response);
                    break;
            }
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Erreur: " + e.getMessage());
            request.getRequestDispatcher("/employeeList.jsp").forward(request, response);
        }
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        System.out.println("=== doPost START ===");
        
        // DEBUG: Afficher tous les paramètres
        Enumeration<String> paramNames = request.getParameterNames();
        while (paramNames.hasMoreElements()) {
            String paramName = paramNames.nextElement();
            System.out.println(paramName + " = '" + request.getParameter(paramName) + "'");
        }
        
        String action = request.getParameter("action");
        System.out.println("action parameter: '" + action + "'");
        
        if (action == null) {
            action = "list";
        }
        
        try {
            switch (action) {
                case "add":
                    System.out.println("Calling addEmployee");
                    addEmployee(request, response);
                    break;
                case "update":
                    System.out.println("Calling updateEmployee");
                    updateEmployee(request, response);
                    break;
                default:
                    System.out.println("Calling listEmployees");
                    listEmployees(request, response);
                    break;
            }
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Erreur: " + e.getMessage());
            request.getRequestDispatcher("/employeeList.jsp").forward(request, response);
        }
        
        System.out.println("=== doPost END ===");
    }
    
    private void listEmployees(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        try {
            request.setAttribute("employees", employeeDAO.getAllEmployees());
            RequestDispatcher dispatcher = request.getRequestDispatcher("/employeeList.jsp");
            dispatcher.forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Erreur lors de la récupération des employés: " + e.getMessage());
            request.getRequestDispatcher("/employeeList.jsp").forward(request, response);
        }
    }
    
    private void showNewForm(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        RequestDispatcher dispatcher = request.getRequestDispatcher("/employeeForm.jsp");
        dispatcher.forward(request, response);
    }
    
    private void showEditForm(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        try {
            int id = parseIntSafe(request.getParameter("id"), -1);
            if (id <= 0) {
                throw new ServletException("ID d'employé invalide");
            }
            
            Employee employee = employeeDAO.getEmployeeById(id);
            if (employee == null) {
                throw new ServletException("Employé non trouvé avec l'ID: " + id);
            }
            
            request.setAttribute("employee", employee);
            RequestDispatcher dispatcher = request.getRequestDispatcher("/employeeForm.jsp");
            dispatcher.forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Erreur: " + e.getMessage());
            listEmployees(request, response);
        }
    }
    
    private int parseIntSafe(String value, int defaultValue) {
        if (value == null || value.trim().isEmpty()) {
            return defaultValue;
        }
        try {
            return Integer.parseInt(value.trim());
        } catch (NumberFormatException e) {
            return defaultValue;
        }
    }

    private double parseDoubleSafe(String value, double defaultValue) {
        if (value == null || value.trim().isEmpty()) {
            return defaultValue;
        }
        try {
            return Double.parseDouble(value.trim());
        } catch (NumberFormatException e) {
            return defaultValue;
        }
    }
    
    private void addEmployee(HttpServletRequest request, HttpServletResponse response) 
            throws IOException, ServletException {
        
        try {
            System.out.println("=== addEmployee START ===");
            
            // Récupérer et valider les données
            String firstName = request.getParameter("firstName");
            String lastName = request.getParameter("lastName");
            String email = request.getParameter("email");
            
            if (firstName == null || firstName.trim().isEmpty() ||
                lastName == null || lastName.trim().isEmpty() ||
                email == null || email.trim().isEmpty()) {
                
                request.setAttribute("error", "Tous les champs obligatoires doivent être remplis");
                request.getRequestDispatcher("/employeeForm.jsp").forward(request, response);
                return;
            }
            
            Employee employee = new Employee();
            employee.setFirstName(firstName.trim());
            employee.setLastName(lastName.trim());
            employee.setEmail(email.trim());
            employee.setSalary(parseDoubleSafe(request.getParameter("salary"), 0.0));
            
            employeeDAO.addEmployee(employee);
            response.sendRedirect(request.getContextPath() + "/employee");
            
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Erreur lors de l'ajout: " + e.getMessage());
            request.getRequestDispatcher("/employeeForm.jsp").forward(request, response);
        }
    }
    
    private void updateEmployee(HttpServletRequest request, HttpServletResponse response) 
            throws IOException, ServletException {
        
        try {
            System.out.println("=== updateEmployee START ===");
            
            // CORRECTION ICI: utiliser parseIntSafe
            int id = parseIntSafe(request.getParameter("id"), -1);
            if (id <= 0) {
                throw new ServletException("ID d'employé invalide");
            }
            
            // Récupérer et valider les données
            String firstName = request.getParameter("firstName");
            String lastName = request.getParameter("lastName");
            String email = request.getParameter("email");
            
            if (firstName == null || firstName.trim().isEmpty() ||
                lastName == null || lastName.trim().isEmpty() ||
                email == null || email.trim().isEmpty()) {
                
                request.setAttribute("error", "Tous les champs obligatoires doivent être remplis");
                request.getRequestDispatcher("/employeeForm.jsp").forward(request, response);
                return;
            }
            
            Employee employee = new Employee();
            employee.setId(id);
            employee.setFirstName(firstName.trim());
            employee.setLastName(lastName.trim());
            employee.setEmail(email.trim());
            employee.setSalary(parseDoubleSafe(request.getParameter("salary"), 0.0));
            
            employeeDAO.updateEmployee(employee);
            response.sendRedirect(request.getContextPath() + "/employee");
            
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Erreur lors de la mise à jour: " + e.getMessage());
            request.getRequestDispatcher("/employeeForm.jsp").forward(request, response);
        }
    }
    
    private void deleteEmployee(HttpServletRequest request, HttpServletResponse response) 
            throws IOException, ServletException {
        
        try {
            int id = parseIntSafe(request.getParameter("id"), -1);
            if (id <= 0) {
                throw new ServletException("ID d'employé invalide");
            }
            
            employeeDAO.deleteEmployee(id);
            response.sendRedirect(request.getContextPath() + "/employee");
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Erreur lors de la suppression: " + e.getMessage());
            listEmployees(request, response);
        }
    }
}