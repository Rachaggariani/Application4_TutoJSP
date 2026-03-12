<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>${employee != null ? 'Modifier' : 'Ajouter'} un Employé</title>
    <style>
        form { max-width: 400px; margin: 20px 0; }
        label { display: block; margin: 10px 0 5px; }
        input { width: 100%; padding: 8px; margin-bottom: 10px; }
        .btn { padding: 10px 15px; text-decoration: none; border-radius: 4px; }
        .submit { background: #28a745; color: white; border: none; cursor: pointer; }
        .cancel { background: #6c757d; color: white; }
    </style>
</head>
<body>
    <h1>${employee != null ? 'Modifier l\'Employé' : 'Ajouter un Employé'}</h1>
    
    <c:if test="${not empty error}">
        <p style="color: red;">${error}</p>
    </c:if>
    
    <!-- MODIFICATION : Action unique avec paramètre action -->
    <form action="employee?action=${employee != null ? 'update' : 'add'}" method="post">
        <c:if test="${employee != null}">
            <!-- Champ ID caché seulement pour update -->
            <input type="hidden" name="id" value="${employee.id}">
        </c:if>
        
        <label for="firstName">Prénom:</label>
        <input type="text" id="firstName" name="firstName" 
               value="${employee != null ? employee.firstName : ''}" required>
        
        <label for="lastName">Nom:</label>
        <input type="text" id="lastName" name="lastName" 
               value="${employee != null ? employee.lastName : ''}" required>
        
        <label for="email">Email:</label>
        <input type="email" id="email" name="email" 
               value="${employee != null ? employee.email : ''}" required>
        
        <label for="salary">Salaire:</label>
        <input type="number" id="salary" name="salary" 
               value="${employee != null ? employee.salary : ''}" 
               step="0.01" min="0" required 
               placeholder="0.00">
        
        <button type="submit" class="btn submit">
            ${employee != null ? 'Mettre à jour' : 'Ajouter'}
        </button>
        <a href="employee" class="btn cancel">Annuler</a>
    </form>
</body>
</html>