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

public class ContarMayores {

    
    public static int contarMayores(int[] arreglo, int limite) {
        int count = 0;
        for (int num : arreglo) {
            if (num > limite) {
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("CONTADOR DE NUMEROS MAYORES");
        System.out.println("---------------------------");

        
        int tamaño = 0;
        while (true) {
            try {
                System.out.print("Ingrese el grandor del arreglo: ");
                tamaño = scanner.nextInt();
                if (tamaño <= 0) {
                    System.out.println("El grandor debe ser positivo!");
                    continue;
                }
                break;
            } catch (Exception e) {
                System.out.println("Entrada invalida! Debe ser un numero entero.");
                scanner.nextLine();
            }
        }

        
        int[] arreglo = new int[tamaño];
        System.out.println("\nIngrese los valores del arreglo:");
        for (int i = 0; i < tamaño; i++) {
            while (true) {
                try {
                    System.out.printf("Valor %d: ", i + 1);
                    arreglo[i] = scanner.nextInt();
                    break;
                } catch (Exception e) {
                    System.out.println("Entrada invalida! Debe ser un numero entero.");
                    scanner.nextLine();
                }
            }
        }

        
        int limite = 0;
        while (true) {
            try {
                System.out.print("\nIngrese el numero limite: ");
                limite = scanner.nextInt();
                break;
            } catch (Exception e) {
                System.out.println("Entrada invalida! Debe ser un numero entero.");
                scanner.nextLine();
            }
        }

        
        int mayores = contarMayores(arreglo, limite);
        System.out.println("\nResultado:");
        System.out.print("Arreglo: [");
        for (int i = 0; i < arreglo.length; i++) {
            System.out.print(arreglo[i]);
            if (i < arreglo.length - 1) System.out.print(", ");
        }
        System.out.println("]");
        System.out.printf("Numeros mayores que %d: %d\n", limite, mayores);

        scanner.close();
    }
}
