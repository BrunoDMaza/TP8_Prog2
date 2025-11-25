/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ecommerce;

/**
 * Clase Producto
 * Representa un producto con nombre y precio que puede ser pagado
 */
public class Producto implements Pagable {
    private String nombre;
    private double precio;
    
    /**
     * Constructor de Producto
     * @param nombre el nombre del producto
     * @param precio el precio del producto
     */
    public Producto(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }
    
    /**
     * Obtiene el nombre del producto
     * @return el nombre del producto
     */
    public String getNombre() {
        return nombre;
    }
    
    /**
     * Establece el nombre del producto
     * @param nombre el nuevo nombre del producto
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    /**
     * Obtiene el precio del producto
     * @return el precio del producto
     */
    public double getPrecio() {
        return precio;
    }
    
    /**
     * Establece el precio del producto
     * @param precio el nuevo precio del producto
     */
    public void setPrecio(double precio) {
        this.precio = precio;
    }
    
    /**
     * Calcula el total a pagar por este producto
     * @return el precio del producto
     */
    @Override
    public double calcularTotal() {
        return precio;
    }
    
    /**
     * Representación en cadena del producto
     * @return información del producto
     */
    @Override
    public String toString() {
        return "Producto: " + nombre + " - $" + String.format("%.2f", precio);
    }
}