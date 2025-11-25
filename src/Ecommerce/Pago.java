/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ecommerce;

/**
 * Interfaz Pago
 * Define el contrato para procesar pagos
 */
public interface Pago {
    /**
     * Procesa un pago por el monto especificado
     * @param monto el monto a pagar
     * @return true si el pago fue exitoso, false en caso contrario
     */
    boolean procesarPago(double monto);
}
