
package edu.ufg.lab4.alumnos.base;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Lab4AlumnosBase {

    public static void main(String[] args) {

        List<Alumno> alumnos = new ArrayList<>();

        alumnos.add(new Alumno("003", "Carlos", "Zapata", 20, "Sistemas", 8.5, 2024));
        alumnos.add(new Alumno("001", "Ana", "Alvarado", 21, "Software", 9.2, 2023));
        alumnos.add(new Alumno("002", "Luis", "Hernandez", 22, "Datos", 7.8, 2022));

        System.out.println("ORDEN POR CARNET");
        Collections.sort(alumnos, new ComparadorCarnet());
        alumnos.forEach(System.out::println);

        System.out.println("\nORDEN POR APELLIDO");
        Collections.sort(alumnos, new ComparadorApellido());
        alumnos.forEach(System.out::println);

        System.out.println("\nORDEN POR PROMEDIO");
        Collections.sort(alumnos, new ComparadorPromedio());
        alumnos.forEach(System.out::println);
    }
}
