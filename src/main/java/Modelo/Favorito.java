/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author Juan Guillermo
 */
public class Favorito {
     private String correoUsuario;
    private int idArriendo;

    public Favorito() {
    }

    public Favorito(String correoUsuario, int idArriendo) {
        this.correoUsuario = correoUsuario;
        this.idArriendo = idArriendo;
    }

    // GETTERS
    public String getCorreoUsuario() {
        return correoUsuario;
    }

    public int getIdArriendo() {
        return idArriendo;
    }

    // SETTERS
    public void setCorreoUsuario(String correoUsuario) {
        this.correoUsuario = correoUsuario;
    }

    public void setIdArriendo(int idArriendo) {
        this.idArriendo = idArriendo;
    }

    // FORMATO TXT
    @Override
    public String toString() {
        return correoUsuario + "," + idArriendo;
    }
}
