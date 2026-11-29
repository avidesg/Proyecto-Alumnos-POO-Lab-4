
package edu.ufg.lab4.alumnos.base;

public class Lab4AlumnosBase {

    public static void main(String[] args) {

        Alumno alumno1 = new Alumno(
                "002", "Carlos", "Zapata", 20,
                "Sistemas", 8.5, 2024);

        Alumno alumno2 = new Alumno(
                "001", "Ana", "Alvarado", 21,
                "Software", 9.2, 2023);

        System.out.println("COMPARACION POR CARNET");
        System.out.println(
                ComparadoresAlumno.POR_CARNET.compare(alumno1, alumno2));

        System.out.println("\nCOMPARACION POR APELLIDO");
        System.out.println(
                ComparadoresAlumno.POR_APELLIDO.compare(alumno1, alumno2));

        System.out.println("\nCOMPARACION POR PROMEDIO");
        System.out.println(
                ComparadoresAlumno.POR_PROMEDIO.compare(alumno1, alumno2));
    }
}
