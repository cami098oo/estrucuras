<%@page import="Estructura.ListaDobleArriendo"%>
<%@page import="Estructura.NodoArriendo"%>
<%@page import="Archivos.ArchivoArriendo"%>
<%@page import="Modelo.Arriendo"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<%
    // SEGURIDAD: SOLO ARRENDADOR
    String rol = (String) session.getAttribute("rol");

    if (rol == null
            || !rol.equalsIgnoreCase("arrendador")) {

        response.sendRedirect("LogIn.jsp");
        return;
    }

    String idTexto =
            request.getParameter("id");

    if (idTexto == null
            || idTexto.trim().isEmpty()) {

        response.sendRedirect("listar.jsp");
        return;
    }

    int id = Integer.parseInt(idTexto);

    ArchivoArriendo archivo =
            new ArchivoArriendo();

    ListaDobleArriendo lista =
            archivo.obtenerArriendos();

    Arriendo seleccionado = null;

    NodoArriendo actual =
            lista.getCabeza();

    while (actual != null) {

        Arriendo a =
                actual.getArriendo();

        if (a.getId() == id) {

            seleccionado = a;
            break;
        }

        actual = actual.getSiguiente();
    }

    if (seleccionado == null) {

        response.sendRedirect("listar.jsp");
        return;
    }
%>

<!DOCTYPE html>
<html>

    <head>

        <meta charset="UTF-8">

        <title>Editar Propiedad</title>

        <link rel="stylesheet"
              href="css/estilos.css?v=2">

    </head>

    <body>

        <div class="contenedor">

            <h1>✏ Editar Propiedad</h1>

            <form action="EditarSv"
                  method="post">

                <input type="hidden"
                       name="id"
                       value="<%= seleccionado.getId() %>">

                <label>Título:</label>

                <input type="text"
                       name="titulo"
                       value="<%= seleccionado.getTitulo() %>"
                       required>

                <label>Descripción:</label>

                <textarea name="descripcion"
                          required><%= seleccionado.getDescripcion() %></textarea>

                <label>Precio:</label>

                <input type="number"
                       name="precio"
                       value="<%= seleccionado.getPrecio() %>"
                       required>

                <label>Ubicación:</label>

                <input type="text"
                       name="ubicacion"
                       value="<%= seleccionado.getUbicacion() %>"
                       required>

                <label>Imagen URL:</label>

                <input type="text"
                       name="imagen"
                       value="<%= seleccionado.getImagen() %>"
                       required>

                <button type="submit">
                    💾 Guardar Cambios
                </button>

            </form>

            <br>

            <a href="listar.jsp">
                ⬅ Volver a publicaciones
            </a>

        </div>

    </body>

</html>