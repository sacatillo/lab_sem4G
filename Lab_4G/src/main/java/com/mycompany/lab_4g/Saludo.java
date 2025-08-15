/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.lab_4g;

/**
 *
 * @author Martin Montes
 */
import java.util.Scanner;

public class Saludo {

   
    public static void saludar(String nombre) {
        System.out.println("Hola " + nombre + ", bienvenido al sistema.");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String nombre;
        String continuar;

        do {
            
            System.out.print("Por favor, ingresa tu nombre: ");
            nombre = scanner.nextLine();

            
            saludar(nombre);

            
            System.out.print(" Deseas saludar a otra persona? (s/n): ");
            continuar = scanner.nextLine();
        } while (continuar.equalsIgnoreCase("s"));

        
        scanner.close();
        System.out.println("!!Hasta luego!!");
    }
}
