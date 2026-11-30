package edu.ufg.lab4.alumnos.base;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

public class Lab4AlumnosBase {

    public static void main(String[] args) {
        ArrayList<Alumno> alumnos = new ArrayList<>();

        try (Scanner teclado = new Scanner(System.in)) {
            String opcion;

            do {
                System.out.println("\n=== GESTIÓN DE ALUMNOS ===");
                System.out.println("1. Importar estudiantes desde Excel");
                System.out.println("2. Mostrar estudiantes importados");
                System.out.println("3. Ordenar por carnet (ascendente)");
                System.out.println("4. Ordenar por apellido (ascendente)");
                System.out.println("5. Ordenar por promedio (descendente)");
                System.out.println("6. Salir");
                System.out.print("Elegí una opción: ");

                opcion = teclado.nextLine().trim();

                switch (opcion) {
                    case "1" -> {
                        try {
                            alumnos = ExcelReader.leer(Path.of("Alumnos.xlsx"));
                            System.out.println("Alumnos importados: " + alumnos.size());
                        } catch (IOException e) {
                            System.out.println("No se pudo leer Alumnos.xlsx: " + e.getMessage());
                        }
                    }
                    case "2" -> mostrarAlumnos(alumnos);
                    case "3" -> ordenarYMostrar(alumnos, ComparadoresAlumno.POR_CARNET);
                    case "4" -> ordenarYMostrar(alumnos, ComparadoresAlumno.POR_APELLIDO);
                    case "5" -> ordenarYMostrar(alumnos, ComparadoresAlumno.POR_PROMEDIO);
                    case "6" -> System.out.println("Programa finalizado.");
                    default -> System.out.println("Opción inválida. Elegí del 1 al 6.");
                }
            } while (!opcion.equals("6"));
        }
    }

    private static void mostrarAlumnos(ArrayList<Alumno> alumnos) {
        if (alumnos.isEmpty()) {
            System.out.println("No hay alumnos cargados. Usá primero la opción 1.");
            return;
        }

        for (Alumno alumno : alumnos) {
            System.out.println(alumno);
        }
    }

    private static void ordenarYMostrar(
            ArrayList<Alumno> alumnos, Comparator<Alumno> criterio) {
        Ordenamiento.selectionSort(alumnos, criterio);
        mostrarAlumnos(alumnos);
    }
}