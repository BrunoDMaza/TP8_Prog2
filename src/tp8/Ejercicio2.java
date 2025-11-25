/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp8;

import java.util.Scanner;

/**
 * Ejercicio 2: Conversión de Cadena a Número
 * Lee texto del usuario e intenta convertirlo a entero
 * Maneja NumberFormatException si el texto no es un número válido
 */
public class Ejercicio2 {
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("EJERCICIO 2: CONVERSIÓN DE CADENA");
        
        
        System.out.println("Este programa convierte texto a número entero.");
        System.out.print("\nIngrese un texto (intente con un número): ");
        String texto = scanner.nextLine();
        
        try {
            // Intentar convertir el texto a número entero
            int numero = Integer.parseInt(texto);
            
            // Si la conversión fue exitosa
            System.out.println("\n--- CONVERSIÓN EXITOSA ---");
            System.out.println("Texto ingresado: \"" + texto + "\"");
            System.out.println("Número convertido: " + numero);
            System.out.println("Tipo de dato: int");
            
            // Realizar algunas operaciones con el número
            System.out.println("\n--- OPERACIONES CON EL NÚMERO ---");
            System.out.println("El doble es: " + (numero * 2));
            System.out.println("El triple es: " + (numero * 3));
            System.out.println("El cuadrado es: " + (numero * numero));
            System.out.println("✓ Operaciones completadas");
            
        } catch (NumberFormatException e) {
            System.out.println("\n❌ ERROR: El texto ingresado no es un número válido");
            System.out.println("Texto ingresado: \"" + texto + "\"");
            System.out.println("\nEjemplos de entradas válidas:");
            System.out.println("  • \"123\" → 123");
            System.out.println("  • \"-456\" → -456");
            System.out.println("  • \"0\" → 0");
            System.out.println("\nEjemplos de entradas inválidas:");
            System.out.println("  • \"abc\" → ❌ No es un número");
            System.out.println("  • \"12.5\" → ❌ Tiene decimales");
            System.out.println("  • \"12 34\" → ❌ Tiene espacios");
            System.out.println("  • \"\" → ❌ Está vacío");
            System.out.println("\nDetalle técnico: " + e.getMessage());
            
        } finally {
            scanner.close();
            System.out.println("\n--- Programa finalizado ---");
        }
    }
}
