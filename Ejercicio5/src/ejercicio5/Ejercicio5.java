/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio5;

import java.util.Scanner;

/**
 *
 * @author Dereck Vivero
 */
public class Ejercicio5 {

    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese una calificación entre 0 y 10: ");
        double calificacion = sc.nextDouble();

        if (calificacion < 0 || calificacion > 10) {
            System.out.println("Calificación no válida.");
        } else if (calificacion >= 9) {
            System.out.println("Excelente");
        } else if (calificacion >= 8) {
            System.out.println("Muy Bueno");
        } else if (calificacion >= 7) {
            System.out.println("Bueno");
        } else if (calificacion >= 5) {
            System.out.println("Regular");
        } else {
            System.out.println("Deficiente");
        }
    }
}
