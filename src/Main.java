import Contenido.Pelicula;
import Plataforma.Usuario;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Pelicula p1 = new Pelicula();
        p1.titulo = "El señor de los anillos";
        p1.fechaEstreno = LocalDate.of(2018, 12, 25);
        p1.genero = "Fantasia";
        p1.calificar(4.7);
        p1.duracion = 500;

        long duracionLong = p1.duracion;
        int calificacionInt = (int)p1.calificacion;
        long numeroDePremios = Long.parseLong("25");

        System.out.println("Duracion Long: " + duracionLong);
        System.out.println("Calificacion Int: " + calificacionInt);
        // System.out.println(p1.obtenerFichaTecnica());

        Usuario usu = new Usuario();
        usu.nombre = "Esteban";
        usu.apellido = "Meneses";
        usu.fechaRegistro = LocalDateTime.now();
        usu.ver(p1);
        System.out.println(usu.fechaRegistro);


/*        Scanner sc = new Scanner(System.in);
        System.out.println("Hola soy tu maquina virtual, Cuál es tu nombre ?");
        String nombre = sc.nextLine();
        System.out.println(nombre + ", Que edad tienes? ");
        int edad = sc.nextInt();
        System.out.println(nombre + " Bienvenido a una maquina virtual, puedes acceder a juegos +" + edad);*/
    }
}