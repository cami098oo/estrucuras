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
public class NodoUsuario {
    

    private Usuario usuario;
    private NodoUsuario siguiente;
    private NodoUsuario anterior;

    public NodoUsuario(Usuario usuario) {
        this.usuario = usuario;
        this.siguiente = null;
        this.anterior = null;
    }

    // GETTERS
    public Usuario getUsuario() {
        return usuario;
    }

    public NodoUsuario getSiguiente() {
        return siguiente;
    }

    public NodoUsuario getAnterior() {
        return anterior;
    }

    // SETTERS
    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public void setSiguiente(NodoUsuario siguiente) {
        this.siguiente = siguiente;
    }

    public void setAnterior(NodoUsuario anterior) {
        this.anterior = anterior;
    }
}
