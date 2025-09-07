/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.fp.registro.temperaturas;

/**
 *
 * @author USER
 */
public class FpRegistroTemperaturas {

        public static void main(String[] args) {
        // Ciudades
        String[] ciudades = {"Quito", "Guayaquil"};

        // Días de la semana
        String[] dias = {"Lunes", "Martes", "Miércoles", "Jueves", "Viernes", "Sábado", "Domingo"};

                int semanas = 4;

        // matriz con valores numéricos representando las temperaturas.
        double[][][] temperaturas = new double[ciudades.length][dias.length][semanas];

        
        for (int c = 0; c < ciudades.length; c++) {
            for (int s = 0; s < semanas; s++) {
                for (int d = 0; d < dias.length; d++) {
                    temperaturas[c][d][s] = 13 + Math.random() * 13;
                }
            }
        }

        // Promedios
        for (int c = 0; c < ciudades.length; c++) {
            System.out.println("Ciudad: " + ciudades[c]);
            for (int s = 0; s < semanas; s++) {
                double suma = 0;
                for (int d = 0; d < dias.length; d++) {
                    suma += temperaturas[c][d][s];
                }
                double promedio = suma / dias.length;
                System.out.printf("Semana %d -> Promedio: %.2f °C%n", (s + 1), promedio);
            }
            System.out.println();
        }
    }
}
