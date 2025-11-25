/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ecommerce;

/**
 * Interfaz Pagable
 * Define el contrato para objetos que pueden calcular un total a pagar
 */
public interface Pagable {
    /**
     * Calcula el total a pagar
     * @return el monto total
     */
    double calcularTotal();
}