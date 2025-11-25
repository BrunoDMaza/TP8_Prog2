/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp8;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

/**
 * Ejercicio 3: Lectura de Archivo
 * Lee un archivo de texto y lo muestra en pantalla
 * Maneja FileNotFoundException si el archivo no existe
 */
public class Ejercicio3 {
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("EJERCICIO 3: LECTURA DE ARCHIVO");
        
        System.out.println("Este programa lee y muestra el contenido de un archivo.");
        System.out.print("\nIngrese el nombre del archivo (ej: archivo_ejemplo.txt): ");
        String nombreArchivo = scanner.nextLine();
        
        try {
            // Intentar abrir y leer el archivo
            File archivo = new File(nombreArchivo);
            Scanner lectorArchivo = new Scanner(archivo);
            
            System.out.println("\n✓ Archivo encontrado: " + nombreArchivo);
            System.out.println("Tamaño: " + archivo.length() + " bytes");
            System.out.println("\n" + "=".repeat(50));
            System.out.println("CONTENIDO DEL ARCHIVO:");
            System.out.println("=".repeat(50));
            
            // Leer y mostrar el contenido línea por línea
            int numeroLinea = 1;
            while (lectorArchivo.hasNextLine()) {
                String linea = lectorArchivo.nextLine();
                System.out.printf("%3d | %s%n", numeroLinea, linea);
                numeroLinea++;
            }
            
            System.out.println("=".repeat(50));
            System.out.println("Total de líneas leídas: " + (numeroLinea - 1));
            System.out.println("✓ Lectura completada exitosamente");
            
            lectorArchivo.close();
            
        } catch (FileNotFoundException e) {
            System.out.println("\n❌ ERROR: El archivo no fue encontrado");
            System.out.println("Archivo buscado: \"" + nombreArchivo + "\"");
            System.out.println("\nPosibles soluciones:");
            System.out.println("  1. Verifique que el nombre del archivo esté escrito correctamente");
            System.out.println("  2. Asegúrese de que el archivo existe en el directorio actual");
            System.out.println("  3. Incluya la ruta completa si el archivo está en otro directorio");
            System.out.println("\nEjemplos:");
            System.out.println("  • archivo_ejemplo.txt (archivo en directorio actual)");
            System.out.println("  • /ruta/completa/archivo.txt (ruta absoluta)");
            System.out.println("  • ./carpeta/archivo.txt (ruta relativa)");
            System.out.println("\nDetalle técnico: " + e.getMessage());
            
        } catch (Exception e) {
            System.out.println("\n❌ ERROR inesperado: " + e.getMessage());
            e.printStackTrace();
            
        } finally {
            scanner.close();
            System.out.println("\n--- Programa finalizado ---");
        }
    }
    
    /**
     * Método auxiliar para leer un archivo (versión alternativa)
     * @param nombreArchivo el nombre del archivo a leer
     * @throws FileNotFoundException si el archivo no existe
     */
    public static void leerArchivo(String nombreArchivo) throws FileNotFoundException {
        File archivo = new File(nombreArchivo);
        Scanner lector = new Scanner(archivo);
        
        while (lector.hasNextLine()) {
            System.out.println(lector.nextLine());
        }
        
        lector.close();
    }
}
