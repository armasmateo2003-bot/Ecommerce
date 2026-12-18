/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package util;

public class CalculadoraEnvio {
    private static final double IVA_ECUADOR = 0.15;
    private static final double ENVIO_QUITO = 3.50;
    private static final double ENVIO_PROVINCIA = 6.00;
    private static final double UMBRAL_ENVIO_GRATIS = 100.00;

    public static double calcularIVA(double montoNeto) {
        return montoNeto * IVA_ECUADOR;
    }

    public static double calcularCostoEnvio(String ciudadDestino, double montoNeto) {
        if (montoNeto >= UMBRAL_ENVIO_GRATIS) {
            return 0.0;
        }
        return "Quito".equalsIgnoreCase(ciudadDestino) ? ENVIO_QUITO : ENVIO_PROVINCIA;
    }
}