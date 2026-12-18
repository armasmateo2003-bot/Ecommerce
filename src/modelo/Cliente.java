/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package modelo;

import servicio.EstrategiaDescuento;

public class Cliente {
    private String cedula;
    private String nombre;
    private String ciudad;
    private EstrategiaDescuento estrategiaDescuento;

    public Cliente(String cedula, String nombre, String ciudad, EstrategiaDescuento estrategiaDescuento) {
        this.cedula = cedula;
        this.nombre = nombre;
        this.ciudad = ciudad;
        this.estrategiaDescuento = estrategiaDescuento;
    }

    public String getCedula() { return cedula; }
    public String getNombre() { return nombre; }
    public String getCiudad() { return ciudad; }
    public EstrategiaDescuento getEstrategiaDescuento() { return estrategiaDescuento; }
}