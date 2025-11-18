/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package LABORATORIO;

/**
 *
 * @author Anderson 
 */
import java.util.Scanner;

public class Matriz_ {
    

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int F = 0, C = 0;

        try {
            System.out.print("Ingrese número de filas: ");
            F = sc.nextInt();

            System.out.print("Ingrese número de columnas: ");
            C = sc.nextInt();

            double[][] M = new double[F][C];

            System.out.println("\nIngrese los valores de la tabla:");
            for (int f = 0; f < F; f++) {
                for (int c = 0; c < C; c++) {
                    System.out.println("ingrese el valor para la fila" + (f + 1) + ", columna " + (c + 1) + ":");
                    M[f][c] = sc.nextDouble();
                }
            }
            double[] sumaFila = new double[F];
            double[] promFila = new double[F];
            double[] sumaCol = new double[C];
            double[] promCol = new double[C];
            double sumaTotal = 0;

            for (int f = 0; f < F; f++) {
                for (int c = 0; c < C; c++) {
                   
                    sumaTotal += M[f][c];
                }
            }

            
            for (int f = 0; f < F; f++) {
                promFila[f] = sumaFila[f] / C;
            }
            for (int c = 0; c < C; c++) {
                promCol[c] = sumaCol[c] / F;
            }

            double promGeneral = sumaTotal / (F * C);

            System.out.println("\n\nRESULTADOS");
            System.out.println("Suma Total de la Matriz: " + sumaTotal);
            System.out.println("Promedio General: " + String.format("%.2f", promGeneral));

        
        } catch (Exception e) {}
    }
}

    

