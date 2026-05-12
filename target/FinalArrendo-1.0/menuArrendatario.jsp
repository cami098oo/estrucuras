<%-- 
    Document   : menuArrendatario
    Created on : 6/05/2026, 3:59:45 p. m.
    Author     : Juan Guillermo
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
    String nombre = (String) session.getAttribute("nombre");

    if (nombre == null) {
        response.sendRedirect("login.jsp");
        return;
    }
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Menú Arrendatario</title>
    <link rel="stylesheet" href="css/estilos.css?v=2">
</head>
<body>

    <div class="contenedor">

        <h1> Bienvenido Arrendatario</h1>

        <h2><%= nombre %></h2>

        <div class="botones">

            <a href="listar.jsp">
                <button> Ver Propiedades</button>
            </a>

            <a href="LogOutSv">
                <button> Cerrar Sesión</button>
            </a>

        </div>

    </div>

</body>
</html>