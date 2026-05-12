/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ServLets;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 *
 * @author Juan Guillermo
 */
@WebServlet("/FavoritoSv")
public class FavoritoSv extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession sesion = request.getSession(false);

        if (sesion == null) {
            response.sendRedirect("LogIn.jsp");
            return;
        }

        String rol = (String) sesion.getAttribute("rol");
        String correo = (String) sesion.getAttribute("correo");

        // SOLO ARRENDATARIO
        if (rol == null
                || !rol.equalsIgnoreCase("arrendatario")) {

            response.getWriter()
                    .println("Acceso denegado");
            return;
        }

        String idTexto = request.getParameter("id");

        if (idTexto == null
                || idTexto.trim().isEmpty()) {

            response.getWriter()
                    .println(" ID inválido");
            return;
        }

        String ruta = System.getProperty("user.dir")
                + "/Files/data/favoritos.txt";

        File archivo = new File(ruta);

        archivo.getParentFile().mkdirs();

        if (!archivo.exists()) {
            archivo.createNewFile();
        }

        // GUARDAR FAVORITO
        try (PrintWriter pw = new PrintWriter(
                new FileWriter(archivo, true))) {

            pw.println(
                    correo.trim() + ","
                    + idTexto.trim()
            );
        }

        // MENSAJE DE ÉXITO
        response.setContentType("text/html;charset=UTF-8");

        response.getWriter().println(
                "<!DOCTYPE html>"
                + "<html>"
                + "<head>"
                + "<meta charset='UTF-8'>"
                + "<title>Favorito Guardado</title>"
                + "<meta http-equiv='refresh' content='2;URL=listar.jsp'>"
                + "<link rel='stylesheet' href='css/estilos.css?v=5'>"
                + "</head>"
                + "<body>"
                + "<div class='contenedor'>"
                + "<div class='mensaje mensaje-exito'>"
                + "<h1>️ Se ha añadido a favoritos exitosamente</h1>"
                + "<p>Redirigiendo a publicaciones...</p>"
                + "</div>"
                + "</div>"
                + "</body>"
                + "</html>"
        );
    }
}
