/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package servicio;

public interface EstrategiaDescuento {
    double calcularDescuento(double subtotal);
    String getTipoCliente();
}
