<%@page import="Estructura.ListaDobleArriendo"%>
<%@page import="Estructura.NodoArriendo"%>
<%@page import="Modelo.Arriendo"%>
<%@page import="Archivos.ArchivoArriendo"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<%
    // OBTENER ROL DE SESIÓN
    String rol = (String) session.getAttribute("rol");

    ArchivoArriendo archivo = new ArchivoArriendo();

    ListaDobleArriendo lista =
            archivo.obtenerArriendos();
%>

<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Lista de Propiedades</title>
        <link rel="stylesheet" href="css/estilos.css?v=2">
    </head>

    <body>

        <div class="contenedor">

            <h1>Propiedades Publicadas</h1>

            <%
                if (lista.getCabeza() == null) {
            %>

            <p>No hay propiedades registradas.</p>

            <%
            } else {

                NodoArriendo actual =
                        lista.getCabeza();

                while (actual != null) {

                    Arriendo a =
                            actual.getArriendo();
            %>

            <div class="card">

                <img src="<%= a.getImagen()%>"
                     alt="Imagen propiedad">

                <h2><%= a.getTitulo()%></h2>

                <p>
                    <strong>Descripción:</strong>
                    <%= a.getDescripcion()%>
                </p>

                <p>
                    <strong>Precio:</strong>
                    $<%= a.getPrecio()%>
                </p>

                <p>
                    <strong>Ubicación:</strong>
                    <%= a.getUbicacion()%>
                </p>

                <%
                    // SOLO ARRENDADOR
                    if (rol != null
                            && rol.equalsIgnoreCase(
                                    "arrendador")) {
                %>

                <a href="editar.jsp?id=<%= a.getId()%>">
                    <button>Editar</button>
                </a>

                <a class="btn-eliminar"
                   href="EliminarSv?id=<%= a.getId()%>"
                   onclick="return confirm('¿Eliminar publicación?')">
                    🗑 Eliminar
                </a>

                <%
                    }
                %>

                <%
                    // SOLO ARRENDATARIO
                    if (rol != null
                            && rol.equalsIgnoreCase(
                                    "arrendatario")) {
                %>

                <a href="FavoritoSv?id=<%= a.getId()%>">
                    <button>❤️ Favorito</button>
                </a>

                <%
                    }
                %>

            </div>

            <%
                    actual = actual.getSiguiente();
                }
            %>

            <br>

            <%
                }

                if (rol != null
                        && rol.equalsIgnoreCase(
                                "arrendador")) {
            %>

            <a href="menuArrendador.jsp">
                Volver al menú
            </a>

            <%
            } else if (rol != null
                    && rol.equalsIgnoreCase(
                            "arrendatario")) {
            %>

            <a href="menuArrendatario.jsp">
                Volver al menú
            </a>

            <%
            } else {
            %>

            <a href="index.jsp">
                Volver al inicio
            </a>

            <%
                }
            %>

        </div>

    </body>
</html>