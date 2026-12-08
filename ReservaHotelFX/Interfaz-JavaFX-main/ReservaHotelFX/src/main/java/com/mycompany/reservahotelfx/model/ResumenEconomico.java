package com.mycompany.reservahotelfx.model;

/**
 * Clase de datos que representa el resultado económico de una reserva:
 * subtotal, descuento aplicado y total a pagar.
 *
 * Su objetivo principal es transportar el resultado del cálculo desde la
 * lógica (CalculadoraReserva) hasta la interfaz (PrimaryController) en un solo
 * objeto. Es inmutable: una vez creada no se puede modificar, lo que evita
 * errores por cambios accidentales.
 */
public class ResumenEconomico {

    private final double subtotal;
    private final double descuento;
    private final double total;

    public ResumenEconomico(double subtotal, double descuento, double total) {
        this.subtotal = subtotal;
        this.descuento = descuento;
        this.total = total;
    }

    /**
     * Creamos este método estático que devuelve un resumen con todo a cero.
     * Nos sirve para dejar la pantalla limpia al pulsar el botón "Limpiar".
     */
    public static ResumenEconomico vacio() {
        return new ResumenEconomico(0, 0, 0);
    }

    public double getSubtotal() {
        return subtotal;
    }

    public double getDescuento() {
        return descuento;
    }

    public double getTotal() {
        return total;
    }
}
