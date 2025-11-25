/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ecommerce;

import java.util.ArrayList;
import java.util.List;

/**
 * Clase Pedido
 * Representa un pedido que contiene múltiples productos
 * Implementa Pagable para calcular el total del pedido
 */
public class Pedido implements Pagable {
    private List<Producto> productos;
    private String estado;
    private List<Notificable> observadores;
    
    /**
     * Constructor de Pedido
     * Inicializa la lista de productos vacía
     */
    public Pedido() {
        this.productos = new ArrayList<>();
        this.estado = "Pendiente";
        this.observadores = new ArrayList<>();
    }
    
    /**
     * Agrega un producto al pedido
     * @param producto el producto a agregar
     */
    public void agregarProducto(Producto producto) {
        productos.add(producto);
    }
    
    /**
     * Elimina un producto del pedido
     * @param producto el producto a eliminar
     * @return true si se eliminó correctamente, false si no
     */
    public boolean eliminarProducto(Producto producto) {
        return productos.remove(producto);
    }
    
    /**
     * Obtiene la lista de productos del pedido
     * @return la lista de productos
     */
    public List<Producto> getProductos() {
        return productos;
    }
    
    /**
     * Calcula el total a pagar por todos los productos del pedido
     * @return la suma de los precios de todos los productos
     */
    @Override
    public double calcularTotal() {
        double total = 0;
        for (Producto producto : productos) {
            total += producto.calcularTotal();
        }
        return total;
    }
    
    /**
     * Obtiene el estado actual del pedido
     * @return el estado del pedido
     */
    public String getEstado() {
        return estado;
    }
    
    /**
     * Cambia el estado del pedido y notifica a los observadores
     * @param nuevoEstado el nuevo estado del pedido
     */
    public void cambiarEstado(String nuevoEstado) {
        this.estado = nuevoEstado;
        notificarObservadores();
    }
    
    /**
     * Registra un observador para recibir notificaciones
     * @param observador el observador a registrar
     */
    public void agregarObservador(Notificable observador) {
        observadores.add(observador);
    }
    
    /**
     * Notifica a todos los observadores sobre el cambio de estado
     */
    private void notificarObservadores() {
        for (Notificable observador : observadores) {
            observador.notificar("Estado del pedido cambió a: " + estado);
        }
    }
    
    /**
     * Representación en cadena del pedido
     * @return información del pedido
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("=== PEDIDO ===\n");
        sb.append("Estado: ").append(estado).append("\n");
        sb.append("Productos:\n");
        for (Producto p : productos) {
            sb.append("  - ").append(p.toString()).append("\n");
        }
        sb.append("Total: $").append(String.format("%.2f", calcularTotal()));
        return sb.toString();
    }
}