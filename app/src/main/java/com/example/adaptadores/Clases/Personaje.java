package com.example.adaptadores.Clases;

public class Personaje {
    private String imagen;
    private String nombre;
    private String edad;

    public Personaje(String imagen, String nombre, String edad) {
        this.imagen = imagen;
        this.nombre = nombre;
        this.edad = edad;
    }

    public String getImagen() {
        return imagen;
    }

    public void setImagen(String imagen) {
        this.imagen = imagen;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEdad() {
        return edad;
    }

    public void setEdad(String edad) {
        this.edad = edad;
    }
}
