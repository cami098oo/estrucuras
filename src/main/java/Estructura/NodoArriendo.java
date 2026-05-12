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
public class NodoArriendo {
    
    private Arriendo arriendo;
    private NodoArriendo siguiente;
    private NodoArriendo anterior;

    public NodoArriendo(Arriendo arriendo) {
        this.arriendo = arriendo;
        this.siguiente = null;
        this.anterior = null;
    }

    // GETTERS
    public Arriendo getArriendo() {
        return arriendo;
    }

    public NodoArriendo getSiguiente() {
        return siguiente;
    }

    public NodoArriendo getAnterior() {
        return anterior;
    }

    // SETTERS
    public void setArriendo(Arriendo arriendo) {
        this.arriendo = arriendo;
    }

    public void setSiguiente(NodoArriendo siguiente) {
        this.siguiente = siguiente;
    }

    public void setAnterior(NodoArriendo anterior) {
        this.anterior = anterior;
    }
    
}
