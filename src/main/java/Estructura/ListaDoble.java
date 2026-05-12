/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Estructura;

import Modelo.Usuario;

/**
 *
 * @author Juan Guillermo
 */
public class ListaDoble {
      private NodoUsuario cabeza;
    private NodoUsuario cola;

    public ListaDoble() {
        cabeza = null;
        cola = null;
    }

    // INSERTAR AL INICIO (nuevo primero)
    public void insertarInicio(Usuario usuario) {

        NodoUsuario nuevo = new NodoUsuario(usuario);

        if (cabeza == null) {
            cabeza = nuevo;
            cola = nuevo;
        } else {
            nuevo.setSiguiente(cabeza);
            cabeza.setAnterior(nuevo);
            cabeza = nuevo;
        }
    }

    // BUSCAR POR CORREO
    public Usuario buscarUsuario(String correo) {

        NodoUsuario actual = cabeza;

        while (actual != null) {

            if (actual.getUsuario().getCorreo()
                    .equalsIgnoreCase(correo)) {

                return actual.getUsuario();
            }

            actual = actual.getSiguiente();
        }

        return null;
    }

    // ELIMINAR USUARIO
    public boolean eliminarUsuario(String correo) {

        NodoUsuario actual = cabeza;

        while (actual != null) {

            if (actual.getUsuario().getCorreo()
                    .equalsIgnoreCase(correo)) {

                // Si es cabeza
                if (actual == cabeza) {
                    cabeza = actual.getSiguiente();

                    if (cabeza != null) {
                        cabeza.setAnterior(null);
                    }
                }

                // Si es cola
                else if (actual == cola) {
                    cola = actual.getAnterior();

                    if (cola != null) {
                        cola.setSiguiente(null);
                    }
                }

                // Nodo intermedio
                else {
                    actual.getAnterior()
                            .setSiguiente(actual.getSiguiente());

                    actual.getSiguiente()
                            .setAnterior(actual.getAnterior());
                }

                return true;
            }

            actual = actual.getSiguiente();
        }

        return false;
    }

    // MOSTRAR TODOS
    public void mostrarUsuarios() {

        NodoUsuario actual = cabeza;

        while (actual != null) {

            System.out.println(actual.getUsuario());

            actual = actual.getSiguiente();
        }
    }

    // GETTERS
    public NodoUsuario getCabeza() {
        return cabeza;
    }

    public NodoUsuario getCola() {
        return cola;
    }
}
