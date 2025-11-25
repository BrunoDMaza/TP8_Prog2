/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ecommerce;

/**
 * Interfaz Notificable
 * Define el contrato para objetos que pueden recibir notificaciones
 */
public interface Notificable {
    /**
     * Recibe una notificación con un mensaje
     * @param mensaje el mensaje de notificación
     */
    void notificar(String mensaje);
}
