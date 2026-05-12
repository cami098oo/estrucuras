/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Estructura;
import Modelo.Arriendo;
/**
 *
 * @author Juan Guillermo
 */
public class ListaDobleArriendo {
 

    private NodoArriendo cabeza;
    private NodoArriendo cola;

    public ListaDobleArriendo() {

        cabeza = null;
        cola = null;
    }

    // INSERTAR
    public void insertarFinal(Arriendo arriendo) {

        NodoArriendo nuevo =
                new NodoArriendo(arriendo);

        if (cabeza == null) {

            cabeza = nuevo;
            cola = nuevo;

        } else {

            cola.setSiguiente(nuevo);
            nuevo.setAnterior(cola);
            cola = nuevo;
        }
    }

    // ELIMINAR POR ID
    public boolean eliminar(int id) {

        NodoArriendo actual = cabeza;

        while (actual != null) {

            if (actual.getArriendo().getId() == id) {

                // CABEZA
                if (actual == cabeza) {

                    cabeza = actual.getSiguiente();

                    if (cabeza != null) {
                        cabeza.setAnterior(null);
                    }
                }

                // COLA
                else if (actual == cola) {

                    cola = actual.getAnterior();

                    if (cola != null) {
                        cola.setSiguiente(null);
                    }
                }

                // MEDIO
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

    public NodoArriendo getCabeza() {
        return cabeza;
    }
}

