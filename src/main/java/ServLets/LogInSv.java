/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ServLets;

import Archivos.ArchivoUsuario;
import Modelo.Usuario;
import java.io.IOException;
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
@WebServlet("/LogInSv")
public class LogInSv extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String correo = request.getParameter("correo");
        String contrasena = request.getParameter("contrasena");

        // VALIDAR FORMULARIO
        if (correo == null || contrasena == null
                || correo.trim().isEmpty()
                || contrasena.trim().isEmpty()) {

            response.getWriter().println(" Formulario incompleto");
            return;
        }

        ArchivoUsuario archivo = new ArchivoUsuario();

        Usuario usuario = archivo.validarUsuario(
                correo.trim(),
                contrasena.trim()
        );

        // SI EXISTE
        if (usuario != null) {

            HttpSession sesion = request.getSession();

            sesion.setAttribute("usuario", usuario);
            sesion.setAttribute("correo", usuario.getCorreo());
            sesion.setAttribute("rol", usuario.getRol());
            sesion.setAttribute("nombre", usuario.getNombre());

            // REDIRIGIR SEGÚN ROL
            if (usuario.getRol().equalsIgnoreCase("arrendador")) {

                response.sendRedirect("menuArrendador.jsp");

            } else if (usuario.getRol()
                    .equalsIgnoreCase("arrendatario")) {

                response.sendRedirect("menuArrendatario.jsp");

            } else {

                response.getWriter().println("Rol no válido");
            }

        } else {

            response.setContentType("text/html;charset=UTF-8");

            response.getWriter().println(
                    "<!DOCTYPE html>"
                    + "<html>"
                    + "<head>"
                    + "<meta charset='UTF-8'>"
                    + "<title>Error de Inicio de Sesión</title>"
                    + "<meta http-equiv='refresh' content='2;URL=LogIn.jsp'>"
                    + "<link rel='stylesheet' href='css/estilos.css?v=10'>"
                    + "</head>"
                    + "<body>"
                    + "<div class='contenedor'>"
                    + "<div class='mensaje mensaje-error'>"
                    + "<h1 Usuario o contraseña incorrectos</h1>"
                    + "<p>Verifica tus datos e intenta nuevamente...</p>"
                    + "</div>"
                    + "</div>"
                    + "</body>"
                    + "</html>"
            );
        }
    }
}
