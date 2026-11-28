/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio7;

import java.util.Scanner;

/**
 *
 * @author Dereck Vivero
 */
public class Ejercicio7 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int cantidad = 0;
        double suma = 0;

        System.out.print("Ingrese un número positivo (negativo para terminar): ");
        double numero = sc.nextDouble();

        while (numero >= 0) {
            cantidad++;
            suma += numero;
            System.out.print("Ingrese un número positivo (negativo para terminar): ");
            numero = sc.nextDouble();
        }

        System.out.println("Cantidad de números ingresados: " + cantidad);
        System.out.println("Suma total: " + suma);
    }
}
