/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp8;

import java.util.Scanner;

/**
 * Ejercicio 1: División Segura
 * Solicita dos números al usuario y los divide
 * Maneja ArithmeticException cuando el divisor es cero
 */
public class Ejercicio1 {
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        
        System.out.println(" EJERCICIO 1: DIVISIÓN SEGURA ");
        
        
        try {
            // Solicitar el dividendo
            System.out.print("Ingrese el dividendo (número a dividir): ");
            int dividendo = scanner.nextInt();
            
            // Solicitar el divisor
            System.out.print("Ingrese el divisor: ");
            int divisor = scanner.nextInt();
            
            // Realizar la división
            int resultado = dividendo / divisor;
            double resultadoDecimal = (double) dividendo / divisor;
            
            // Mostrar resultados
            System.out.println("\n--- RESULTADO ---");
            System.out.println("División entera: " + dividendo + " / " + divisor + " = " + resultado);
            System.out.println("División decimal: " + dividendo + " / " + divisor + " = " + String.format("%.2f", resultadoDecimal));
            System.out.println("✓ Operación realizada exitosamente");
            
        } catch (ArithmeticException e) {
            System.out.println("\n❌ ERROR: No se puede dividir por cero");
            System.out.println("Por favor, ingrese un divisor diferente de cero.");
            System.out.println("Detalle técnico: " + e.getMessage());
            
        } catch (Exception e) {
            System.out.println("\n❌ ERROR: Entrada inválida");
            System.out.println("Por favor, ingrese solo números enteros.");
            System.out.println("Detalle técnico: " + e.getMessage());
            
        } finally {
            scanner.close();
            System.out.println("\n--- Programa finalizado ---");
        }
    }
}