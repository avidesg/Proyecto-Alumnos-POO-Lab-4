/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.ufg.lab4.alumnos.base;

import java.util.Comparator;
/**
 *
 * @author elect
 */
public class ComparadoresAlumno {
       public static final Comparator<Alumno> POR_CARNET =
            (a1, a2) -> a1.getCarnet().compareTo(a2.getCarnet());

    public static final Comparator<Alumno> POR_APELLIDO =
            (a1, a2) -> a1.getApellido().compareToIgnoreCase(a2.getApellido());

    public static final Comparator<Alumno> POR_PROMEDIO =
            (a1, a2) -> Double.compare(a2.getPromedio(), a1.getPromedio());
}
