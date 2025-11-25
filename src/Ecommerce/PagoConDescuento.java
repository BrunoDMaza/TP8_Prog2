/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ecommerce;

/**
 * Interfaz PagoConDescuento
 * Extiende la interfaz Pago agregando funcionalidad para aplicar descuentos
 */
public interface PagoConDescuento extends Pago {
    /**
     * Aplica un descuento al monto
     * @param descuento el porcentaje de descuento a aplicar (0-100)
     * @return el monto con el descuento aplicado
     */
    double aplicarDescuento(double descuento);
}
