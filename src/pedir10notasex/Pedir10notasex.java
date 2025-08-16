/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pedir10notasex;

import java.util.Scanner;

/**
 *
 * @author usuario
 */
public class Pedir10notasex {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
       Scanner sc = new Scanner(System.in);

        double suma = 0;
        double nota;
        int cantidadNotas = 10;

        // Pedir las 10 notas
        for (int i = 1; i <= cantidadNotas; i++) {
            System.out.print("Ingrese la nota " + i + ": ");
            nota = sc.nextDouble();
            suma += nota;
        }

        // Calcular promedio
        double promedio = suma / cantidadNotas;

        // Mostrar promedio y mensaje
        System.out.println("\nEl promedio es: " + promedio);

        if (promedio > 7) {
            System.out.println("Promocionado");
        } else if (promedio >= 4 && promedio <= 7) {
            System.out.println("Regular");
        } else {
            System.out.println("Reprobado");
        }
    }
    
}
