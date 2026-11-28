/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicioi;

import java.util.Scanner;

/**
 *
 * @author Dereck Vivero
 */
public class EjercicioI {

    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese su nombre: ");
        String nombre = sc.nextLine();
        System.out.print("Ingrese su edad: ");
        int edad = sc.nextInt();
        sc.nextLine(); // Limpia el salto de línea pendiente
        System.out.print("Ingrese su carrera: ");
        String carrera = sc.nextLine();
        System.out.print("Ingrese su estatura en metros: ");
        double estatura = sc.nextDouble();

        System.out.println("\n--- Datos ingresados ---");
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad + " años");
        System.out.println("Carrera: " + carrera);
        System.out.println("Estatura: " + estatura + " m");
    }
    
}
