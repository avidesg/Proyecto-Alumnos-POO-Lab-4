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

public class ComparadorPromedio implements Comparator<Alumno> {

    @Override
    public int compare(Alumno a1, Alumno a2) {
        return Double.compare(a1.getPromedio(), a2.getPromedio());
    }
}
