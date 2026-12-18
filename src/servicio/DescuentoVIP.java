/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package servicio;

public class DescuentoVIP implements EstrategiaDescuento {
    private static final double PORCENTAJE_VIP = 0.10;

    @Override
    public double calcularDescuento(double subtotal) {
        return subtotal * PORCENTAJE_VIP;
    }

    @Override
    public String getTipoCliente() {
        return "VIP (10%)";
    }
}