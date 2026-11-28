/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio8;

import java.util.Scanner;



/**
 *
 * @author Dereck Vivero
 */
public class Ejercicio8 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String clave;

        do {
            System.out.print("Ingrese la contraseña: ");
            clave = sc.nextLine();

            if (!clave.equals("java2026")) {
                System.out.println("Contraseña incorrecta. Intente de nuevo.");
            }
        } while (!clave.equals("java2026"));

        System.out.println("Acceso concedido.");
    }
}
