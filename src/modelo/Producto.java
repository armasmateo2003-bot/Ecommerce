/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package modelo;

public class Producto {
    private String codigo;
    private String nombre;
    private double precioUnitario;
    private int stock;

    public Producto(String codigo, String nombre, double precioUnitario, int stock) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precioUnitario = precioUnitario;
        this.stock = stock;
    }

    public boolean hayStock(int cantidadSolicitada) {
        return cantidadSolicitada > 0 && this.stock >= cantidadSolicitada;
    }

    public void descontarStock(int cantidad) {
        if (!hayStock(cantidad)) {
            throw new IllegalArgumentException("Stock insuficiente para: " + this.nombre);
        }
        this.stock -= cantidad;
    }

    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public double getPrecioUnitario() { return precioUnitario; }
    public int getStock() { return stock; }
}