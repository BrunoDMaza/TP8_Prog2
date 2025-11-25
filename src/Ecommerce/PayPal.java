/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ecommerce;

/**
 * Clase PayPal
 * Implementa el método de pago con PayPal
 * Permite aplicar descuentos
 */
public class PayPal implements PagoConDescuento {
    private String email;
    private double montoOriginal;
    
    /**
     * Constructor de PayPal
     * @param email el email de la cuenta PayPal
     */
    public PayPal(String email) {
        this.email = email;
    }
    
    /**
     * Obtiene el email de la cuenta
     * @return el email
     */
    public String getEmail() {
        return email;
    }
    
    /**
     * Aplica un descuento al monto
     * @param descuento el porcentaje de descuento (0-100)
     * @return el monto con descuento aplicado
     */
    @Override
    public double aplicarDescuento(double descuento) {
        if (descuento < 0 || descuento > 100) {
            System.out.println("Descuento inválido. Debe estar entre 0 y 100.");
            return montoOriginal;
        }
        double montoConDescuento = montoOriginal * (1 - descuento / 100);
        System.out.println("Descuento del " + descuento + "% aplicado.");
        System.out.println("Monto original: $" + String.format("%.2f", montoOriginal));
        System.out.println("Monto con descuento: $" + String.format("%.2f", montoConDescuento));
        return montoConDescuento;
    }
    
    /**
     * Procesa el pago con PayPal
     * @param monto el monto a pagar
     * @return true si el pago fue exitoso
     */
    @Override
    public boolean procesarPago(double monto) {
        this.montoOriginal = monto;
        System.out.println("\n=== Procesando pago con PayPal ===");
        System.out.println("Cuenta: " + email);
        System.out.println("Monto: $" + String.format("%.2f", monto));
        System.out.println("✓ Pago procesado exitosamente");
        return true;
    }
    
    /**
     * Procesa el pago con descuento aplicado
     * @param monto el monto original
     * @param descuento el porcentaje de descuento
     * @return true si el pago fue exitoso
     */
    public boolean procesarPagoConDescuento(double monto, double descuento) {
        this.montoOriginal = monto;
        double montoFinal = aplicarDescuento(descuento);
        return procesarPago(montoFinal);
    }
}