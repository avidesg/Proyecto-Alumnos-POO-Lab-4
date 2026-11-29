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

public class ComparadorCarnet implements Comparator<Alumno> {

    @Override
    public int compare(Alumno a1, Alumno a2) {
        return a1.getCarnet().compareTo(a2.getCarnet());
    }
}
