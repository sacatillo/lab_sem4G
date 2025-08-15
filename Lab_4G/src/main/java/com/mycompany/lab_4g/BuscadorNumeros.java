/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.lab_4g;

/**
 *
 * @author Martin Montes
 */
import java.util.Scanner;

public class BuscadorNumeros {

    
    public static boolean buscarNumero(int[] arreglo, int numeroBuscar) {
        for (int num : arreglo) {
            if (num == numeroBuscar) {
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Buscador de Numeros en un Arreglo");
        System.out.println("---------------------------------");

        
        int tamaño = 0;
        while (true) {
            try {
                System.out.print("Ingrese el grandor del arreglo (numero positivo): ");
                tamaño = scanner.nextInt();
                
                if (tamaño <= 0) {
                    System.out.println("Error: El grandor debe ser un numero positivo.");
                    continue;
                }
                break;
            } catch (Exception e) {
                System.out.println("Error: Debe ingresar un numero entero valido.");
                scanner.nextLine(); 
            }
        }

        
        int[] arreglo = new int[tamaño];
        System.out.println("\nIngrese los elementos del arreglo:");
        
        for (int i = 0; i < tamaño; i++) {
            while (true) {
                try {
                    System.out.printf("Elemento #%d: ", i + 1);
                    arreglo[i] = scanner.nextInt();
                    break;
                } catch (Exception e) {
                    System.out.println("Error: Debe ingresar un numero entero valido.");
                    scanner.nextLine(); 
                }
            }
        }

        
        int numeroBuscar = 0;
        while (true) {
            try {
                System.out.print("\nIngrese el numero a buscar: ");
                numeroBuscar = scanner.nextInt();
                break;
            } catch (Exception e) {
                System.out.println("Error: Debe ingresar un numero entero valido.");
                scanner.nextLine(); 
            }
        }

        
        boolean encontrado = buscarNumero(arreglo, numeroBuscar);
        
        System.out.println("\nResultado de la busqueda:");
        System.out.print("Arreglo: [");
        for (int i = 0; i < arreglo.length; i++) {
            System.out.print(arreglo[i]);
            if (i < arreglo.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
        
        if (encontrado) {
            System.out.printf("El numero %d SÍ está en el arreglo.\n", numeroBuscar);
        } else {
            System.out.printf("El numero %d NO está en el arreglo.\n", numeroBuscar);
        }

        scanner.close();
    }
}
