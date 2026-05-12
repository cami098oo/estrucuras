/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ServLets;

import Archivos.ArchivoArriendo;
import Modelo.Arriendo;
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
@WebServlet("/PublicarSv")
public class PublicarSv extends HttpServlet {

@Override    
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession sesion = request.getSession(false);

        // VALIDAR SESIÓN
        if (sesion == null || sesion.getAttribute("correo") == null) {

            response.getWriter().println("Debe iniciar sesión");
            return;
        }

        String correoDueno = sesion.getAttribute("correo").toString();

        String titulo = request.getParameter("titulo");
        String descripcion = request.getParameter("descripcion");
        String precioTexto = request.getParameter("precio");
        String ubicacion = request.getParameter("ubicacion");
        String imagen = request.getParameter("imagen");

        // VALIDAR CAMPOS
        if (titulo == null || descripcion == null ||
            precioTexto == null || ubicacion == null ||
            imagen == null ||
            titulo.trim().isEmpty() ||
            descripcion.trim().isEmpty() ||
            precioTexto.trim().isEmpty() ||
            ubicacion.trim().isEmpty() ||
            imagen.trim().isEmpty()) {

            response.getWriter().println(" Formulario incompleto");
            return;
        }

        double precio;

        try {
            precio = Double.parseDouble(precioTexto.trim());
        } catch (NumberFormatException e) {

            response.getWriter().println(" Precio inválido");
            return;
        }

        ArchivoArriendo archivo = new ArchivoArriendo();

        int nuevoId = archivo.generarNuevoId();

        Arriendo nuevoArriendo = new Arriendo(
                nuevoId,
                titulo.trim(),
                descripcion.trim(),
                precio,
                ubicacion.trim(),
                imagen.trim(),
                correoDueno
        );

        archivo.guardarArriendo(nuevoArriendo);

        System.out.println("Arriendo guardado correctamente");

        response.sendRedirect("menuArrendador.jsp");
    }
    
}
