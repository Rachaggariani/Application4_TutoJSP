package ex.tp4.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    // UTILISEZ LES MÊMES VALEURS QUE DANS application.properties
    private static final String URL = "jdbc:mysql://localhost:3306/EmployeeDB?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
    private static final String USER = "tp4_user";  // ← CORRIGEZ ICI
    private static final String PASSWORD = "root"; // ← CORRIGEZ ICI
    
    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            throw new RuntimeException("Erreur lors du chargement du driver MySQL", e);
        }
    }
    
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}