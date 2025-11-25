/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp8;

import java.util.Scanner;

/**
 * Ejercicio 4: Excepción Personalizada
 * Valida la edad ingresada por el usuario
 * Lanza EdadInvalidaException si la edad es menor a 0 o mayor a 120
 */
public class Ejercicio4 {
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("EJERCICIO 4: EXCEPCIÓN PERSONALIZADA");
        
        
        System.out.println("Sistema de validación de edad");
        System.out.println("Edad válida: entre 0 y 120 años\n");
        
        try {
            System.out.print("Ingrese su nombre: ");
            String nombre = scanner.nextLine();
            
            System.out.print("Ingrese su edad: ");
            int edad = scanner.nextInt();
            
            // Validar la edad
            validarEdad(edad);
            
            // Si la edad es válida, mostrar información
            System.out.println("\n--- VALIDACIÓN EXITOSA ---");
            System.out.println("✓ Nombre: " + nombre);
            System.out.println("✓ Edad: " + edad + " años");
            System.out.println("✓ Edad válida");
            
            // Clasificar por rango de edad
            clasificarPorEdad(edad);
            
        } catch (EdadInvalidaException e) {
            System.out.println("\n❌ ERROR: Edad inválida");
            System.out.println(e.getMessage());
            System.out.println("\nLa edad debe estar entre 0 y 120 años.");
            System.out.println("Por favor, intente nuevamente con una edad válida.");
            
        } catch (Exception e) {
            System.out.println("\n❌ ERROR: Entrada inválida");
            System.out.println("Por favor, ingrese solo números para la edad.");
            System.out.println("Detalle técnico: " + e.getMessage());
            
        } finally {
            scanner.close();
            System.out.println("\n--- Programa finalizado ---");
        }
    }
    
    /**
     * Valida que la edad esté en el rango permitido
     * @param edad la edad a validar
     * @throws EdadInvalidaException si la edad es menor a 0 o mayor a 120
     */
    public static void validarEdad(int edad) throws EdadInvalidaException {
        if (edad < 0) {
            throw new EdadInvalidaException("La edad no puede ser negativa", edad);
        }
        
        if (edad > 120) {
            throw new EdadInvalidaException("La edad no puede ser mayor a 120 años", edad);
        }
    }
    
    /**
     * Clasifica a la persona según su rango de edad
     * @param edad la edad de la persona
     */
    public static void clasificarPorEdad(int edad) {
        System.out.println("\n--- CLASIFICACIÓN POR EDAD ---");
        
        if (edad >= 0 && edad <= 2) {
            System.out.println("Categoría: Bebé");
        } else if (edad <= 12) {
            System.out.println("Categoría: Niño/a");
        } else if (edad <= 17) {
            System.out.println("Categoría: Adolescente");
        } else if (edad <= 64) {
            System.out.println("Categoría: Adulto/a");
        } else {
            System.out.println("Categoría: Adulto/a mayor");
        }
        
        // Calcular año aproximado de nacimiento
        int anioActual = 2025;
        int anioNacimiento = anioActual - edad;
        System.out.println("Año aproximado de nacimiento: " + anioNacimiento);
    }
    
    /**
     * Método alternativo que valida y retorna un mensaje
     * @param edad la edad a validar
     * @return mensaje de validación
     * @throws EdadInvalidaException si la edad no es válida
     */
    public static String validarYProcesar(int edad) throws EdadInvalidaException {
        validarEdad(edad);
        return "Edad válida: " + edad + " años";
    }
}
