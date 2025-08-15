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

public class CalculadoraSuma {

    
    public static int sumar(int numero1, int numero2) {
        return numero1 + numero2;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int num1 = 0, num2 = 0;
        boolean entradaValida = false;

        System.out.println("Calculadora de Suma de Enteros");
        System.out.println("-----------------------------");

        
        while (!entradaValida) {
            try {
                System.out.print("Ingrese el primer numero entero: ");
                num1 = scanner.nextInt();
                entradaValida = true;
            } catch (InputMismatchException e) {
                System.out.println("Error: Debe ingresar un numero entero valido.");
                scanner.nextLine(); 
            }
        }

        entradaValida = false; 

        
        while (!entradaValida) {
            try {
                System.out.print("Ingrese el segundo numero entero: ");
                num2 = scanner.nextInt();
                entradaValida = true;
            } catch (InputMismatchException e) {
                System.out.println("Error: Debe ingresar un numero entero valido.");
                scanner.nextLine(); 
            }
        }

        
        int resultado = sumar(num1, num2);
        System.out.println("\nResultado:");
        System.out.println(num1 + " + " + num2 + " = " + resultado);

        scanner.close();
    }
}
