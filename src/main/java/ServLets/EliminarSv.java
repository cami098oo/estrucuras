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

@WebServlet("/EliminarSv")
public class EliminarSv extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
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

            response.getWriter().println(" Acceso denegado");
            return;
        }

        String idTexto = request.getParameter("id");

        // VALIDAR ID
        if (idTexto == null ||
            idTexto.trim().isEmpty()) {

            response.getWriter().println(" ID inválido");
            return;
        }

        int idEliminar;

        try {

            idEliminar = Integer.parseInt(
                    idTexto.trim()
            );

        } catch (NumberFormatException e) {

            response.getWriter().println("ID inválido");
            return;
        }

        String ruta  = "C:\\Users\\Juan Guillermo\\OneDrive\\Documentos\\NetBeansProjects\\FinalArrendo\\data\\arriendos.txt";

        File archivo = new File(ruta);

        if (!archivo.exists()) {

            response.getWriter().println("Archivo no encontrado");
            return;
        }

        ArrayList<String> lineas = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(
                new FileReader(archivo))) {

            String linea;

            while ((linea = br.readLine()) != null) {

                // IGNORAR LÍNEAS VACÍAS
                if (linea.trim().isEmpty()) {
                    continue;
                }

                String[] datos = linea.split(",");

                // VALIDAR QUE TENGA ID
                if (datos.length < 1) {
                    continue;
                }

                try {

                    int idActual = Integer.parseInt(
                            datos[0].trim()
                    );

                    // SOLO GUARDA LOS QUE NO SE ELIMINAN
                    if (idActual != idEliminar) {

                        lineas.add(linea);

                    } else {

                        System.out.println(
                            "🗑 Eliminando publicación ID: "
                            + idEliminar
                        );
                    }

                } catch (NumberFormatException e) {

                    // SI LA LÍNEA ESTÁ DAÑADA, LA CONSERVA
                    lineas.add(linea);
                }
            }
        }

        // REESCRIBIR ARCHIVO COMPLETO
        try (PrintWriter pw = new PrintWriter(
                new FileWriter(archivo, false))) {

            for (String l : lineas) {

                pw.println(l);
            }
        }

        System.out.println(" Publicación eliminada correctamente");

        response.sendRedirect("listar.jsp");
    }
}