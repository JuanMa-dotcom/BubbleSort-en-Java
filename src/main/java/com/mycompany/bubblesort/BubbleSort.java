/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.bubblesort;
import java.time.LocalDate;
import java.util.Arrays;

/**
 *
 * @author jv134
 */
public class BubbleSort {


     public static void bubbleSort(LocalDate[] fechas) {
        int n = fechas.length;

        for (int i = 0; i < n - 1; i++) {
            boolean huboIntercambio = false;

            for (int j = 0; j < n - i - 1; j++) {
                // Comparar fechas con isBefore / isAfter
                if (fechas[j].isAfter(fechas[j + 1])) {
                    LocalDate temp = fechas[j];
                    fechas[j] = fechas[j + 1];
                    fechas[j + 1] = temp;
                    huboIntercambio = true;
                }
            }

            if (!huboIntercambio) break; // ya está ordenado
        }
    }

    public static void main(String[] args) {
        LocalDate[] fechas = {
            LocalDate.of(2022,1, 28),
            LocalDate.of(2024, 2, 29),
            LocalDate.of(2021, 12, 25),
            LocalDate.of(2023, 3, 21),
            LocalDate.of(2001, 9, 9)
        };

        System.out.println("Antes: " + Arrays.toString(fechas));
        bubbleSort(fechas);
        System.out.println("Despues: " + Arrays.toString(fechas));
    }
}
