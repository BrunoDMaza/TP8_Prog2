/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ecommerce;

/**
 * Clase Cliente
 * Representa un cliente que puede recibir notificaciones sobre sus pedidos
 */
public class Cliente implements Notificable {
    private String nombre;
    private String email;
    private String telefono;
    
    /**
     * Constructor de Cliente
     * @param nombre el nombre del cliente
     * @param email el email del cliente
     */
    public Cliente(String nombre, String email) {
        this.nombre = nombre;
        this.email = email;
    }
    
    /**
     * Constructor completo de Cliente
     * @param nombre el nombre del cliente
     * @param email el email del cliente
     * @param telefono el teléfono del cliente
     */
    public Cliente(String nombre, String email, String telefono) {
        this.nombre = nombre;
        this.email = email;
        this.telefono = telefono;
    }
    
    /**
     * Obtiene el nombre del cliente
     * @return el nombre
     */
    public String getNombre() {
        return nombre;
    }
    
    /**
     * Establece el nombre del cliente
     * @param nombre el nuevo nombre
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    /**
     * Obtiene el email del cliente
     * @return el email
     */
    public String getEmail() {
        return email;
    }
    
    /**
     * Establece el email del cliente
     * @param email el nuevo email
     */
    public void setEmail(String email) {
        this.email = email;
    }
    
    /**
     * Obtiene el teléfono del cliente
     * @return el teléfono
     */
    public String getTelefono() {
        return telefono;
    }
    
    /**
     * Establece el teléfono del cliente
     * @param telefono el nuevo teléfono
     */
    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }
    
    /**
     * Recibe y muestra una notificación
     * @param mensaje el mensaje de notificación
     */
    @Override
    public void notificar(String mensaje) {
        System.out.println("\n📧 NOTIFICACIÓN para " + nombre + " (" + email + "):");
        System.out.println("   " + mensaje);
    }
    
    /**
     * Representación en cadena del cliente
     * @return información del cliente
     */
    @Override
    public String toString() {
        return "Cliente: " + nombre + " | Email: " + email + 
               (telefono != null ? " | Tel: " + telefono : "");
    }
}
