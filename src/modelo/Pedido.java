/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package modelo;

public class Pedido {
    private int idPedido;
    private Cliente cliente;
    private Producto producto;
    private int cantidad;
    private double totalPagar;

    public Pedido(int idPedido, Cliente cliente, Producto producto, int cantidad) {
        this.idPedido = idPedido;
        this.cliente = cliente;
        this.producto = producto;
        this.cantidad = cantidad;
    }

    public int getIdPedido() { return idPedido; }
    public Cliente getCliente() { return cliente; }
    public Producto getProducto() { return producto; }
    public int getCantidad() { return cantidad; }
    public double getTotalPagar() { return totalPagar; }
    public void setTotalPagar(double totalPagar) { this.totalPagar = totalPagar; }
}