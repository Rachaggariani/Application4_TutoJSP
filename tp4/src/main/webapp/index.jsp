<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Gestion des Employés</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 40px; }
        .container { max-width: 800px; margin: 0 auto; }
        .btn { display: inline-block; padding: 10px 20px; background: #007bff; 
               color: white; text-decoration: none; border-radius: 4px; margin: 10px; }
        .btn:hover { background: #0056b3; }
    </style>
</head>
<body>
    <div class="container">
        <h1>Application de Gestion des Employés</h1>
        <div>
            <a href="employee" class="btn">Liste des Employés</a>
            <a href="employee?action=new" class="btn">Ajouter un Employé</a>
        </div>
    </div>
</body>
</html>