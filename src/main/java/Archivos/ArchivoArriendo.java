/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Archivos;

import Estructura.ListaDobleArriendo;
import Modelo.Arriendo;
import Modelo.Usuario;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;

/**
 *
 * @author Juan Guillermo
 */
public class ArchivoArriendo {

    private final String ruta;

    public ArchivoArriendo() {
        ruta = "C:\\Users\\Juan Guillermo\\OneDrive\\Documentos\\NetBeansProjects\\FinalArrendo\\data\\arriendos.txt";
    }

    // CREAR ARCHIVO SI NO EXISTE
    private void crearArchivoSiNoExiste() throws IOException {

        File archivo = new File(ruta);

        if (!archivo.exists()) {
            archivo.getParentFile().mkdirs();
            archivo.createNewFile();
        }
    }

    // GENERAR ID AUTOMÁTICO
    public int generarNuevoId() {

        File archivo = new File(ruta);

        int mayorId = 0;

        if (!archivo.exists()) {
            return 1;
        }

        try {

            BufferedReader br = new BufferedReader(
                    new FileReader(archivo)
            );

            String linea;

            while ((linea = br.readLine()) != null) {

                // IGNORAR LÍNEAS VACÍAS
                if (linea.trim().isEmpty()) {
                    continue;
                }

                String[] datos = linea.split(",");

                // VALIDAR PRIMER CAMPO
                if (datos.length > 0
                        && !datos[0].trim().isEmpty()) {

                    int id = Integer.parseInt(
                            datos[0].trim()
                    );

                    if (id > mayorId) {
                        mayorId = id;
                    }
                }
            }

            br.close();

        } catch (IOException e) {

            e.printStackTrace();
        }

        return mayorId + 1;
    }

    // GUARDAR ARRIENDO
    public void guardarArriendo(Arriendo arriendo) throws IOException {

        crearArchivoSiNoExiste();

        try (PrintWriter pw = new PrintWriter(new FileWriter(ruta, true))) {

            pw.println(arriendo.toString());
        }
    }

    // LEER TODOS
    public ListaDobleArriendo obtenerArriendos()
            throws IOException {

        crearArchivoSiNoExiste();

        ListaDobleArriendo lista
                = new ListaDobleArriendo();

        try (BufferedReader br
                = new BufferedReader(
                        new FileReader(ruta))) {

            String linea;

            while ((linea = br.readLine()) != null) {

                String[] datos = linea.split(",");

                if (datos.length == 7) {

                    Arriendo arriendo = new Arriendo(
                            Integer.parseInt(datos[0].trim()),
                            datos[1].trim(),
                            datos[2].trim(),
                            Double.parseDouble(datos[3].trim()),
                            datos[4].trim(),
                            datos[5].trim(),
                            datos[6].trim()
                    );

                    lista.insertarFinal(arriendo);
                }
            }
        }

        return lista;
    }
}
