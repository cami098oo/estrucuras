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

/**
 *
 * @author Juan Guillermo
 */
@WebServlet("/RegistroSv")
public class RegistroSv extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String nombre = request.getParameter("nombre");
        String correo = request.getParameter("correo");
        String contrasena = request.getParameter("contrasena");
        String rol = request.getParameter("rol");

        // VALIDAR CAMPOS
        if (nombre == null || correo == null
                || contrasena == null || rol == null
                || nombre.trim().isEmpty()
                || correo.trim().isEmpty()
                || contrasena.trim().isEmpty()
                || rol.trim().isEmpty()) {

            response.getWriter().println(" Formulario incompleto");
            return;
        }

        ArchivoUsuario archivo = new ArchivoUsuario();

        // VALIDAR SI YA EXISTE
        if (archivo.existeCorreo(correo)) {

            response.setContentType("text/html;charset=UTF-8");

            response.getWriter().println(
                    "<!DOCTYPE html>"
                    + "<html>"
                    + "<head>"
                    + "<meta charset='UTF-8'>"
                    + "<title>Usuario ya registrado</title>"
                    + "<meta http-equiv='refresh' content='2;URL=Registro.jsp'>"
                    + "<link rel='stylesheet' href='css/estilos.css?v=10'>"
                    + "</head>"
                    + "<body>"
                    + "<div class='contenedor'>"
                    + "<div class='mensaje mensaje-error'>"
                    + "<h1>El usuario ya está registrado</h1>"
                    + "<p>"
                    + "Ya existe una cuenta con ese correo."
                    + "<br>"
                    + "Intenta iniciar sesión o usa otro correo."
                    + "</p>"
                    + "</div>"
                    + "</div>"
                    + "</body>"
                    + "</html>"
            );
            return;
        }

        // CREAR USUARIO
        Usuario nuevoUsuario = new Usuario(
                nombre.trim(),
                correo.trim(),
                contrasena.trim(),
                rol.trim()
        );

        // GUARDAR
        archivo.guardarUsuario(nuevoUsuario);

        System.out.println(" Usuario guardado correctamente");

        // REDIRECCIÓN
        response.sendRedirect("LogIn.jsp");
    }
}
