/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author Juan Guillermo
 */
public class Arriendo {
     private int id;
    private String titulo;
    private String descripcion;
    private double precio;
    private String ubicacion;
    private String imagen;
    private String correoDueno;

    public Arriendo() {
    }

    public Arriendo(int id, String titulo, String descripcion, double precio,
                    String ubicacion, String imagen, String correoDueno) {

        this.id = id;
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.precio = precio;
        this.ubicacion = ubicacion;
        this.imagen = imagen;
        this.correoDueno = correoDueno;
    }

    // GETTERS
    public int getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public double getPrecio() {
        return precio;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public String getImagen() {
        return imagen;
    }

    public String getCorreoDueno() {
        return correoDueno;
    }

    // SETTERS
    public void setId(int id) {
        this.id = id;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    public void setImagen(String imagen) {
        this.imagen = imagen;
    }

    public void setCorreoDueno(String correoDueno) {
        this.correoDueno = correoDueno;
    }

    // FORMATO TXT
    @Override
    public String toString() {
        return id + "," + titulo + "," + descripcion + "," + precio + ","
                + ubicacion + "," + imagen + "," + correoDueno;
    }
}
