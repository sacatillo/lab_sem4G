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

public class CalculadoraPromedio {

    
    public static double promedio(double nota1, double nota2, double nota3) {
        return (nota1 + nota2 + nota3) / 3.0;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double calif1 = 0, calif2 = 0, calif3 = 0;
        boolean entradasValidas = false;

        System.out.println("Calculadora de Promedio de Calificaciones");
        System.out.println("----------------------------------------");

        
        while (!entradasValidas) {
            try {
                System.out.print("Ingrese la primera calificacion (0-100): ");
                calif1 = scanner.nextDouble();
                
                System.out.print("Ingrese la segunda calificacion (0-100): ");
                calif2 = scanner.nextDouble();
                
                System.out.print("Ingrese la tercera calificacion (0-100): ");
                calif3 = scanner.nextDouble();
                
                
                if (calif1 < 0 || calif1 > 100 || calif2 < 0 || calif2 > 100 || calif3 < 0 || calif3 > 100) {
                    System.out.println("Error: Las calificaciones deben estar entre 0 y 100");
                    continue;
                }
                
                entradasValidas = true;
                
            } catch (InputMismatchException e) {
                System.out.println("Error: Debe ingresar numeros decimales validos");
                scanner.nextLine(); 
            }
        }

        
        double promedio = promedio(calif1, calif2, calif3);
        
        
        System.out.printf("\nPromedio calculado: %.2f\n", promedio);
        
        
        if (promedio >= 65) {
            System.out.println("Resultado: Aprobado");
        } else {
            System.out.println("Resultado: Reprobado");
        }

        scanner.close();
    }
}
