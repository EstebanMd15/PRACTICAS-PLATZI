package Plataforma;

import Contenido.Pelicula;

import java.time.LocalDateTime;

public class Usuario {
    public String nombre;
    public String apellido;
    public LocalDateTime fechaRegistro;

    public void ver(Pelicula pelicula){
        System.out.println(nombre + " " + apellido + " estás viendo...");
        pelicula.reproducir();
    }
}
