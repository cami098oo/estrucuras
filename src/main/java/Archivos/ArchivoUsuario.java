/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Archivos;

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
public class ArchivoUsuario {

    private final String ruta
            = "C:\\Users\\Juan Guillermo\\OneDrive\\Documentos\\NetBeansProjects\\FinalArrendo\\data\\usuarios.txt";

    // GUARDAR USUARIO
    public void guardarUsuario(Usuario u) {

        File archivo = new File(ruta);

        try {

            // CREAR CARPETAS
            archivo.getParentFile().mkdirs();

            // CREAR ARCHIVO
            if (!archivo.exists()) {
                archivo.createNewFile();
            }

            PrintWriter pw = new PrintWriter(
                    new FileWriter(archivo, true)
            );

            pw.println(
                    u.getNombre().trim() + ","
                    + u.getCorreo().trim() + ","
                    + u.getContrasena().trim() + ","
                    + u.getRol().trim()
            );

            pw.close();

            System.out.println("✅ USUARIO GUARDADO");

        } catch (IOException e) {

            System.out.println("❌ ERROR AL GUARDAR USUARIO");
            e.printStackTrace();
        }
    }

    // VALIDAR LOGIN
    public Usuario validarUsuario(String correo,
            String contrasena) {

        File archivo = new File(ruta);

        if (!archivo.exists()) {
            return null;
        }

        try {

            BufferedReader br = new BufferedReader(
                    new FileReader(archivo)
            );

            String linea;

            while ((linea = br.readLine()) != null) {

                String[] datos = linea.split(",");

                if (datos.length == 4) {

                    String nombre = datos[0].trim();
                    String correoTxt = datos[1].trim();
                    String passTxt = datos[2].trim();
                    String rol = datos[3].trim();

                    if (correoTxt.equalsIgnoreCase(correo.trim())
                            && passTxt.equals(contrasena.trim())) {

                        br.close();

                        return new Usuario(
                                nombre,
                                correoTxt,
                                passTxt,
                                rol
                        );
                    }
                }
            }

            br.close();

        } catch (IOException e) {

            e.printStackTrace();
        }

        return null;
    }

    // VALIDAR SI EL CORREO YA EXISTE
    public boolean existeCorreo(String correo) {

        File archivo = new File(ruta);

        if (!archivo.exists()) {
            return false;
        }

        try {

            BufferedReader br = new BufferedReader(
                    new FileReader(archivo)
            );

            String linea;

            while ((linea = br.readLine()) != null) {

                String[] datos = linea.split(",");

                if (datos.length >= 2) {

                    String correoTxt = datos[1].trim();

                    if (correoTxt.equalsIgnoreCase(correo.trim())) {

                        br.close();
                        return true;
                    }
                }
            }

            br.close();

        } catch (IOException e) {

            e.printStackTrace();
        }

        return false;
    }

    // LISTAR USUARIOS
    public ArrayList<Usuario> listarUsuarios() {

        ArrayList<Usuario> lista = new ArrayList<>();

        File archivo = new File(ruta);

        if (!archivo.exists()) {
            return lista;
        }

        try {

            BufferedReader br = new BufferedReader(
                    new FileReader(archivo)
            );

            String linea;

            while ((linea = br.readLine()) != null) {

                String[] datos = linea.split(",");

                if (datos.length == 4) {

                    Usuario u = new Usuario(
                            datos[0].trim(),
                            datos[1].trim(),
                            datos[2].trim(),
                            datos[3].trim()
                    );

                    lista.add(u);
                }
            }

            br.close();

        } catch (IOException e) {

            e.printStackTrace();
        }

        return lista;
    }
}
