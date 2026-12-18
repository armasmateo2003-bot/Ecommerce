/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Main;

import modelo.Cliente;
import modelo.Pedido;
import modelo.Producto;
import repositorio.PedidoRepositorio;
import servicio.DescuentoRegular;
import servicio.DescuentoVIP;
import servicio.PedidoServicio;

public class Main {
    public static void main(String[] args) {
        PedidoRepositorio repositorio = new PedidoRepositorio();
        PedidoServicio servicio = new PedidoServicio(repositorio);

        Producto laptop = new Producto("P001", "Laptop Dell Inspiron", 850.00, 5);
        Producto mouse = new Producto("P002", "Mouse Logitech", 25.00, 15);

        Cliente regular = new Cliente("1723456789", "Mateo Armas", "Quito", new DescuentoRegular());
        Pedido pedido1 = new Pedido(1, regular, mouse, 2);
        servicio.procesarPedido(pedido1);

        Cliente vip = new Cliente("0912345678", "Vanessa Loachamin", "Guayaquil", new DescuentoVIP());
        Pedido pedido2 = new Pedido(2, vip, laptop, 1);
        servicio.procesarPedido(pedido2);
    }
}



