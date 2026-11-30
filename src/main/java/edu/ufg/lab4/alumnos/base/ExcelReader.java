/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package edu.ufg.lab4.alumnos.base;
/**
 *
 * @author Krissia
 */

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.text.Normalizer;
import java.util.ArrayList;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

/**
 * Importación de alumnos desde Excel con Apache POI.
 *
 * Lee la primera hoja, omite la fila de encabezados y las filas vacías,
 * lee el carnet como texto y devuelve la lista SIN imprimirla
 * (el menú se encarga de mostrar los datos).
 *
 * Las columnas se buscan por el nombre del encabezado (carnet, nombre,
 * apellido, edad, carrera, promedio, año de ingreso). Si un encabezado no
 * se encuentra, se usa la posición por defecto: A..G en ese mismo orden.
 */
public class ExcelReader {

    private static final DataFormatter FORMATO = new DataFormatter();

    public static ArrayList<Alumno> leer(Path ruta) throws IOException {
        ArrayList<Alumno> alumnos = new ArrayList<>();

        try (InputStream entrada = Files.newInputStream(ruta);
                Workbook libro = WorkbookFactory.create(entrada)) {

            Sheet hoja = libro.getSheetAt(0); // primera hoja

            Row encabezado = hoja.getRow(hoja.getFirstRowNum());
            int cCarnet = columna(encabezado, "carnet", 0);
            int cNombre = columna(encabezado, "nombre", 1);
            int cApellido = columna(encabezado, "apellido", 2);
            int cEdad = columna(encabezado, "edad", 3);
            int cCarrera = columna(encabezado, "carrera", 4);
            int cPromedio = columna(encabezado, "promedio", 5);
            int cAnio = columna(encabezado, "ingreso", 6);

            // Se empieza después del encabezado para omitirlo
            for (int i = hoja.getFirstRowNum() + 1; i <= hoja.getLastRowNum(); i++) {
                Row fila = hoja.getRow(i);
                if (filaVacia(fila)) {
                    continue;
                }

                String carnet = texto(fila, cCarnet);
                String nombre = texto(fila, cNombre);
                String apellido = texto(fila, cApellido);
                int edad = entero(texto(fila, cEdad));
                String carrera = texto(fila, cCarrera);
                double promedio = decimal(texto(fila, cPromedio));
                int anioIngreso = entero(texto(fila, cAnio));

                alumnos.add(new Alumno(carnet, nombre, apellido, edad,
                        carrera, promedio, anioIngreso));
            }
        }
        return alumnos;
    }

    // ---------- métodos auxiliares ----------

    /** Busca la columna cuyo encabezado contiene la palabra; si no, usa la posición por defecto. */
    private static int columna(Row encabezado, String palabra, int porDefecto) {
        if (encabezado != null) {
            for (Cell celda : encabezado) {
                if (normalizar(FORMATO.formatCellValue(celda)).contains(palabra)) {
                    return celda.getColumnIndex();
                }
            }
        }
        return porDefecto;
    }

    private static boolean filaVacia(Row fila) {
        if (fila == null) {
            return true;
        }
        for (Cell celda : fila) {
            if (!FORMATO.formatCellValue(celda).trim().isEmpty()) {
                return false;
            }
        }
        return true;
    }

    /** Lee la celda como texto (así el carnet conserva ceros a la izquierda). */
    private static String texto(Row fila, int columna) {
        Cell celda = fila.getCell(columna);
        return (celda == null) ? "" : FORMATO.formatCellValue(celda).trim();
    }

    private static int entero(String valor) {
        try {
            return (int) Math.round(Double.parseDouble(valor.replace(",", ".")));
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    private static double decimal(String valor) {
        try {
            return Double.parseDouble(valor.replace(",", "."));
        } catch (NumberFormatException e) {
            return 0.0;
        }
    }

    private static String normalizar(String s) {
        return Normalizer.normalize(s, Normalizer.Form.NFD)
                .replaceAll("\\p{M}", "").toLowerCase().trim();
    }
}