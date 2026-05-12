package ServLets;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/EditarSv")
public class EditarSv extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        // SEGURIDAD: SOLO ARRENDADOR
        HttpSession sesion = request.getSession(false);

        if (sesion == null) {
            response.sendRedirect("LogIn.jsp");
            return;
        }

        String rol = (String) sesion.getAttribute("rol");

        if (rol == null ||
            !rol.equalsIgnoreCase("arrendador")) {

            response.getWriter()
                    .println(" Acceso denegado");
            return;
        }

        String idTexto = request.getParameter("id");
        String titulo = request.getParameter("titulo");
        String descripcion = request.getParameter("descripcion");
        String precioTexto = request.getParameter("precio");
        String ubicacion = request.getParameter("ubicacion");
        String imagen = request.getParameter("imagen");

        // VALIDAR CAMPOS
        if (idTexto == null || titulo == null ||
            descripcion == null || precioTexto == null ||
            ubicacion == null || imagen == null ||

            idTexto.trim().isEmpty() ||
            titulo.trim().isEmpty() ||
            descripcion.trim().isEmpty() ||
            precioTexto.trim().isEmpty() ||
            ubicacion.trim().isEmpty() ||
            imagen.trim().isEmpty()) {

            response.getWriter()
                    .println("Formulario incompleto");
            return;
        }

        int id;
        double precio;

        try {

            id = Integer.parseInt(idTexto.trim());
            precio = Double.parseDouble(precioTexto.trim());

        } catch (NumberFormatException e) {

            response.getWriter()
                    .println("Datos inválidos");
            return;
        }

        String ruta = "C:\\Users\\Juan Guillermo\\OneDrive\\Documentos\\NetBeansProjects\\FinalArrendo\\data\\arriendos.txt";

        File archivo = new File(ruta);

        if (!archivo.exists()) {

            response.getWriter()
                    .println(" Archivo no encontrado");
            return;
        }

        ArrayList<String> lineas = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(
                new FileReader(archivo))) {

            String linea;

            while ((linea = br.readLine()) != null) {

                String[] datos = linea.split(",");

                if (datos.length == 7) {

                    int idActual = Integer.parseInt(
                            datos[0].trim()
                    );

                    if (idActual == id) {

                        // ACTUALIZAR PUBLICACIÓN
                        String nuevaLinea =
                                id + "," +
                                titulo.trim() + "," +
                                descripcion.trim() + "," +
                                precio + "," +
                                ubicacion.trim() + "," +
                                imagen.trim() + "," +
                                datos[6].trim();

                        lineas.add(nuevaLinea);

                    } else {

                        lineas.add(linea);
                    }
                }
            }
        }

        // REESCRIBIR ARCHIVO
        try (PrintWriter pw = new PrintWriter(
                new FileWriter(archivo, false))) {

            for (String l : lineas) {

                pw.println(l);
            }
        }

        System.out.println(" Publicación editada correctamente");

        response.sendRedirect("listar.jsp");
    }
}