/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package servicio;

import modelo.Pedido;
import modelo.Producto;
import repositorio.PedidoRepositorio;
import util.CalculadoraEnvio;

public class PedidoServicio {
    private final PedidoRepositorio repositorio;

    public PedidoServicio(PedidoRepositorio repositorio) {
        this.repositorio = repositorio;
    }

    public void procesarPedido(Pedido pedido) {
        Producto producto = pedido.getProducto();
        int cantidad = pedido.getCantidad();

        producto.descontarStock(cantidad);

        double subtotal = producto.getPrecioUnitario() * cantidad;
        double descuento = pedido.getCliente().getEstrategiaDescuento().calcularDescuento(subtotal);
        double montoNeto = subtotal - descuento;
        double iva = CalculadoraEnvio.calcularIVA(montoNeto);
        double envio = CalculadoraEnvio.calcularCostoEnvio(pedido.getCliente().getCiudad(), montoNeto);

        double total = montoNeto + iva + envio;
        pedido.setTotalPagar(total);

        repositorio.guardar(pedido);
        imprimirDetalle(pedido, subtotal, descuento, iva, envio);
    }

    private void imprimirDetalle(Pedido pedido, double subtotal, double descuento, double iva, double envio) {
        System.out.println("-----------------------------------------");
        System.out.println("PEDIDO #" + pedido.getIdPedido() + " - " + pedido.getCliente().getNombre());
        System.out.println("Tipo:      " + pedido.getCliente().getEstrategiaDescuento().getTipoCliente());
        System.out.println("Producto:  " + pedido.getProducto().getNombre() + " (x" + pedido.getCantidad() + ")");
        System.out.printf("Subtotal:  $%.2f%n", subtotal);
        System.out.printf("Descuento: -$%.2f%n", descuento);
        System.out.printf("IVA (15%%): $%.2f%n", iva);
        System.out.printf("Envío (%s): $%.2f%n", pedido.getCliente().getCiudad(), envio);
        System.out.printf("TOTAL:     $%.2f%n", pedido.getTotalPagar());
        System.out.println("Stock restante: " + pedido.getProducto().getStock());
    }
}