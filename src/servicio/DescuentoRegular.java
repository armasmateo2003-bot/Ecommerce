/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package servicio;

public class DescuentoRegular implements EstrategiaDescuento {
    @Override
    public double calcularDescuento(double subtotal) {
        return 0.0;
    }

    @Override
    public String getTipoCliente() {
        return "Regular (0% descuento)";
    }
}
