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
import java.util.InputMismatchException;

public class SumaArreglo {

    
    public static int sumaArreglo(int[] arreglo) {
        int suma = 0;
        for (int numero : arreglo) {
            suma += numero;
        }
        return suma;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int tamaño = 0;

        System.out.println("Suma de elementos de un arreglo");
        System.out.println("--------------------------------");

        
        while (true) {
            try {
                System.out.print("Ingrese el grandor del arreglo: ");
                tamaño = scanner.nextInt();
                
                if (tamaño <= 0) {
                    System.out.println("Error: El grandor debe ser un numero positivo");
                    continue;
                }
                break;
            } catch (InputMismatchException e) {
                System.out.println("Error: Debe ingresar un numero entero valido");
                scanner.nextLine(); 
            }
        }

        
        int[] arreglo = new int[tamaño];

        
        for (int i = 0; i < tamaño; i++) {
            while (true) {
                try {
                    System.out.printf("Ingrese el valor #%d: ", i + 1);
                    arreglo[i] = scanner.nextInt();
                    break;
                } catch (InputMismatchException e) {
                    System.out.println("Error: Debe ingresar un numero entero valido");
                    scanner.nextLine(); 
                }
            }
        }

        
        int sumaTotal = sumaArreglo(arreglo);
        System.out.println("\nEl arreglo ingresado es:");
        for (int num : arreglo) {
            System.out.print(num + " ");
        }
        System.out.printf("\n\nLa suma total es: %d", sumaTotal);

        scanner.close();
    }
}
