<%@page contentType="text/html" pageEncoding="UTF-8"%>

<%
    // SEGURIDAD: SOLO ARRENDADOR
    String nombre = (String) session.getAttribute("nombre");
    String rol = (String) session.getAttribute("rol");

    if (nombre == null ||
        rol == null ||
        !rol.equalsIgnoreCase("arrendador")) {

        response.sendRedirect("LogIn.jsp");
        return;
    }
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Publicar Propiedad</title>
    <link rel="stylesheet" href="css/estilos.css?v=2">
</head>
<body>

    <div class="contenedor">

        <h1>Publicar Nueva Propiedad</h1>

        <form action="PublicarSv" method="post">

            <label>Título:</label>
            <input type="text"
                   name="titulo"
                   required>

            <label>Descripción:</label>
            <textarea name="descripcion"
                      required></textarea>

            <label>Precio:</label>
            <input type="number"
                   name="precio"
                   min="1"
                   required>

            <label>Ubicación:</label>
            <input type="text"
                   name="ubicacion"
                   required>

            <label>URL Imagen:</label>
            <input type="text"
                   name="imagen"
                   placeholder="https://..."
                   required>

            <button type="submit">
                🏠 Publicar
            </button>

        </form>

        <br>

        <a href="menuArrendador.jsp">
            ⬅ Volver al menú
        </a>

    </div>

</body>
</html>