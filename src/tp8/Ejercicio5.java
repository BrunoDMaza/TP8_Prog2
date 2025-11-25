/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp8;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.FileNotFoundException;
import java.util.Scanner;

/**
 * Ejercicio 5: Uso de try-with-resources
 * Lee un archivo usando BufferedReader con try-with-resources
 * Maneja IOException correctamente y garantiza el cierre automático del recurso
 */
public class Ejercicio5 {
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println(" EJERCICIO 5: TRY-WITH-RESOURCES");
        
        
        System.out.println("Este programa lee archivos usando try-with-resources.");
        System.out.println("Los recursos se cierran automáticamente.\n");
        
        System.out.print("Ingrese el nombre del archivo (ej: datos_try_with_resources.txt): ");
        String nombreArchivo = scanner.nextLine();
        
        System.out.println("\n--- Método 1: Lectura línea por línea ---");
        leerArchivoLineaPorLinea(nombreArchivo);
        
        System.out.println("\n--- Método 2: Lectura completa con contador ---");
        leerArchivoConEstadisticas(nombreArchivo);
        
        scanner.close();
        System.out.println("\n--- Programa finalizado ---");
    }
    
    /**
     * Lee un archivo línea por línea usando try-with-resources
     * @param nombreArchivo el nombre del archivo a leer
     */
    public static void leerArchivoLineaPorLinea(String nombreArchivo) {
        // try-with-resources: BufferedReader se cierra automáticamente
        try (BufferedReader br = new BufferedReader(new FileReader(nombreArchivo))) {
            
            System.out.println("✓ Archivo abierto: " + nombreArchivo);
            System.out.println("=".repeat(60));
            
            String linea;
            int numeroLinea = 1;
            
            // Leer el archivo línea por línea
            while ((linea = br.readLine()) != null) {
                System.out.printf("%3d | %s%n", numeroLinea, linea);
                numeroLinea++;
            }
            
            System.out.println("=".repeat(60));
            System.out.println("✓ Lectura completada. Total de líneas: " + (numeroLinea - 1));
            System.out.println("✓ BufferedReader cerrado automáticamente");
            
        } catch (FileNotFoundException e) {
            System.out.println("❌ ERROR: Archivo no encontrado");
            System.out.println("Archivo: " + nombreArchivo);
            System.out.println("Detalle: " + e.getMessage());
            
        } catch (IOException e) {
            System.out.println("❌ ERROR: Error al leer el archivo");
            System.out.println("Detalle: " + e.getMessage());
            
        }
        // No necesitamos bloque finally para cerrar el BufferedReader
        // try-with-resources lo hace automáticamente
    }
    
    /**
     * Lee un archivo y muestra estadísticas
     * @param nombreArchivo el nombre del archivo a leer
     */
    public static void leerArchivoConEstadisticas(String nombreArchivo) {
        // Múltiples recursos en try-with-resources
        try (FileReader fr = new FileReader(nombreArchivo);
             BufferedReader br = new BufferedReader(fr)) {
            
            System.out.println("✓ Analizando archivo: " + nombreArchivo);
            
            int totalLineas = 0;
            int lineasVacias = 0;
            int totalCaracteres = 0;
            int totalPalabras = 0;
            String lineaMasLarga = "";
            
            String linea;
            while ((linea = br.readLine()) != null) {
                totalLineas++;
                totalCaracteres += linea.length();
                
                if (linea.trim().isEmpty()) {
                    lineasVacias++;
                } else {
                    // Contar palabras (aproximado)
                    String[] palabras = linea.trim().split("\\s+");
                    totalPalabras += palabras.length;
                }
                
                if (linea.length() > lineaMasLarga.length()) {
                    lineaMasLarga = linea;
                }
            }
            
            // Mostrar estadísticas
            System.out.println("\n--- ESTADÍSTICAS DEL ARCHIVO ---");
            System.out.println("Total de líneas: " + totalLineas);
            System.out.println("Líneas con contenido: " + (totalLineas - lineasVacias));
            System.out.println("Líneas vacías: " + lineasVacias);
            System.out.println("Total de caracteres: " + totalCaracteres);
            System.out.println("Total de palabras (aproximado): " + totalPalabras);
            
            if (totalLineas > 0) {
                System.out.println("Promedio de caracteres por línea: " + 
                                 String.format("%.2f", (double) totalCaracteres / totalLineas));
            }
            
            System.out.println("\nLínea más larga (" + lineaMasLarga.length() + " caracteres):");
            System.out.println("\"" + lineaMasLarga.substring(0, Math.min(lineaMasLarga.length(), 60)) + 
                             (lineaMasLarga.length() > 60 ? "..." : "") + "\"");
            
            System.out.println("\n✓ Análisis completado");
            System.out.println("✓ Recursos cerrados automáticamente (FileReader y BufferedReader)");
            
        } catch (FileNotFoundException e) {
            System.out.println("❌ ERROR: Archivo no encontrado");
            System.out.println("Detalle: " + e.getMessage());
            
        } catch (IOException e) {
            System.out.println("❌ ERROR: Error durante la lectura");
            System.out.println("Detalle: " + e.getMessage());
        }
    }
    
    /**
     * Método que demuestra el manejo de múltiples recursos
     * @param archivo1 primer archivo
     * @param archivo2 segundo archivo
     */
    public static void compararArchivos(String archivo1, String archivo2) {
        // Múltiples recursos en un solo try-with-resources
        try (BufferedReader br1 = new BufferedReader(new FileReader(archivo1));
             BufferedReader br2 = new BufferedReader(new FileReader(archivo2))) {
            
            System.out.println("Comparando archivos...");
            
            String linea1, linea2;
            int numeroLinea = 1;
            boolean sonIguales = true;
            
            while ((linea1 = br1.readLine()) != null) {
                linea2 = br2.readLine();
                
                if (linea2 == null || !linea1.equals(linea2)) {
                    sonIguales = false;
                    System.out.println("Diferencia en línea " + numeroLinea);
                }
                
                numeroLinea++;
            }
            
            if (br2.readLine() != null) {
                sonIguales = false;
                System.out.println("Los archivos tienen diferente cantidad de líneas");
            }
            
            if (sonIguales) {
                System.out.println("✓ Los archivos son idénticos");
            } else {
                System.out.println("⚠ Los archivos son diferentes");
            }
            
        } catch (IOException e) {
            System.out.println("❌ ERROR: " + e.getMessage());
        }
        // Ambos BufferedReader se cierran automáticamente
    }
}