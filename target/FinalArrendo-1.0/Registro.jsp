<%-- 
    Document   : Registro
    Created on : 6/05/2026, 3:59:15 p. m.
    Author     : Juan Guillermo
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Registro</title>
        <link rel="stylesheet" href="css/estilos.css?v=2">
    </head>
    <body>

        <div class="contenedor">

            <h1> Registro de Usuario</h1>

            <form action="RegistroSv" method="post">

                <label>Nombre:</label>
                <input type="text" name="nombre" required>

                <label>Correo:</label>
                <input type="email" name="correo" required>

                <label>Contraseña:</label>
                <input type="password" name="contrasena" required>

                <label>Rol:</label>
                <select name="rol" required>
                    <option value="">Seleccione</option>
                    <option value="arrendador">Arrendador</option>
                    <option value="arrendatario">Arrendatario</option>
                </select>

                <button type="submit">Registrarse</button>

            </form>

            <br>

            <a href="index.jsp"> Volver al inicio</a>

        </div>

    </body>
</html>