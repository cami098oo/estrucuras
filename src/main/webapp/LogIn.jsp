<%-- 
    Document   : LogIn
    Created on : 6/05/2026, 3:59:08 p. m.
    Author     : Juan Guillermo
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Login</title>
        <link rel="stylesheet" href="css/estilos.css?v=2">
    </head>
    <body>

        <div class="contenedor">

            <h1>Iniciar Sesión</h1>

            <form action="LogInSv" method="post">

                <label>Correo:</label>
                <input type="email" name="correo" required>

                <label>Contraseña:</label>
                <input type="password" name="contrasena" required>

                <button type="submit">Ingresar</button>

            </form>

            <br>

            <a href="Registro.jsp">¿No tienes cuenta? Regístrate</a>

            <br><br>

            <a href="index.jsp"> Volver al inicio </a>

        </div>

    </body>
</html>