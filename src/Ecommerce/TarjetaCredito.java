/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ecommerce;

/**
 * Clase TarjetaCredito
 * Implementa el método de pago con tarjeta de crédito
 * Permite aplicar descuentos
 */
public class TarjetaCredito implements PagoConDescuento {
    private String numeroTarjeta;
    private String titular;
    private double montoOriginal;
    
    /**
     * Constructor de TarjetaCredito
     * @param numeroTarjeta el número de la tarjeta
     * @param titular el nombre del titular
     */
    public TarjetaCredito(String numeroTarjeta, String titular) {
        this.numeroTarjeta = numeroTarjeta;
        this.titular = titular;
    }
    
    /**
     * Obtiene el número de tarjeta
     * @return el número de tarjeta
     */
    public String getNumeroTarjeta() {
        return numeroTarjeta;
    }
    
    /**
     * Obtiene el nombre del titular
     * @return el nombre del titular
     */
    public String getTitular() {
        return titular;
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
     * Procesa el pago con tarjeta de crédito
     * @param monto el monto a pagar
     * @return true si el pago fue exitoso
     */
    @Override
    public boolean procesarPago(double monto) {
        this.montoOriginal = monto;
        System.out.println("\n=== Procesando pago con Tarjeta de Crédito ===");
        System.out.println("Titular: " + titular);
        System.out.println("Número: **** **** **** " + numeroTarjeta.substring(Math.max(0, numeroTarjeta.length() - 4)));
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
