<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Liste des Employés</title>
    <style>
        table { width: 100%; border-collapse: collapse; margin: 20px 0; }
        th, td { padding: 10px; border: 1px solid #ddd; text-align: left; }
        th { background-color: #f2f2f2; }
        .btn { padding: 5px 10px; text-decoration: none; border-radius: 3px; margin: 2px; }
        .edit { background: #28a745; color: white; }
        .delete { background: #dc3545; color: white; }
        .add { background: #007bff; color: white; padding: 10px 15px; }
    </style>
</head>
<body>
    <h1>Liste des Employés</h1>
    
    <c:if test="${not empty error}">
        <p style="color: red;">${error}</p>
    </c:if>
    
    <a href="employee?action=new" class="btn add">Ajouter un Employé</a>
    <a href="index.jsp" class="btn">Accueil</a>
    
    <table>
        <thead>
            <tr>
                <th>ID</th>
                <th>Prénom</th>
                <th>Nom</th>
                <th>Email</th>
                <th>Salaire</th>
                <th>Actions</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="employee" items="${employees}">
                <tr>
                    <td>${employee.id}</td>
                    <td>${employee.firstName}</td>
                    <td>${employee.lastName}</td>
                    <td>${employee.email}</td>
                    <td>${employee.salary} €</td>
                    <td>
                        <a href="employee?action=edit&id=${employee.id}" class="btn edit">Modifier</a>
                        <a href="employee?action=delete&id=${employee.id}" 
                           class="btn delete" 
                           onclick="return confirm('Supprimer cet employé ?')">
                           Supprimer
                        </a>
                    </td>
                </tr>
            </c:forEach>
        </tbody>
    </table>
    
    <c:if test="${empty employees}">
        <p>Aucun employé trouvé.</p>
    </c:if>
</body>
</html>