package com.mycompany.reservahotelfx.service;

import com.mycompany.reservahotelfx.model.ResumenEconomico;
import com.mycompany.reservahotelfx.model.TipoHabitacion;

/**
 * Clase que contiene la lógica de negocio de la reserva: calcula cuánto cuesta
 * una estancia a partir de los datos que ha elegido el usuario.
 *
 * Su objetivo principal es separar los cálculos de la interfaz gráfica. Por
 * eso esta clase no importa nada de JavaFX: recibe datos simples (números,
 * booleanos, el tipo de habitación) y devuelve un ResumenEconomico. Gracias a
 * esto podemos probarla sin abrir ninguna ventana y reutilizarla en otro
 * proyecto.
 */
public class CalculadoraReserva {

    // Precios de los servicios adicionales (€ por noche) y límite del descuento
    public static final double PRECIO_DESAYUNO_NOCHE = 15.0;
    public static final double PRECIO_APARCAMIENTO_NOCHE = 10.0;
    public static final int DESCUENTO_MAXIMO = 20;

    /**
     * Creamos este método que calcula el resumen económico de una reserva.
     * Primero validamos los datos recibidos y lanzamos una excepción si alguno
     * no es correcto; después sumamos al precio de la habitación los servicios
     * elegidos, multiplicamos por las noches y, por último, aplicamos el
     * porcentaje de descuento sobre el subtotal.
     *
     * @param tipo                tipo de habitación elegido (no puede ser null)
     * @param noches              número de noches (mínimo 1)
     * @param desayuno            true si se contrata el desayuno
     * @param aparcamiento        true si se contrata el aparcamiento
     * @param porcentajeDescuento descuento entre 0 y DESCUENTO_MAXIMO
     * @return el subtotal, el descuento y el total de la reserva
     * @throws IllegalArgumentException si algún dato no es válido
     */
    public ResumenEconomico calcular(TipoHabitacion tipo, int noches,
                                     boolean desayuno, boolean aparcamiento,
                                     int porcentajeDescuento) {

        // Validaciones: el mensaje de cada excepción es el que verá el usuario
        if (tipo == null) {
            throw new IllegalArgumentException("Debes seleccionar un tipo de habitación.");
        }
        if (noches < 1) {
            throw new IllegalArgumentException("El número de noches debe ser al menos 1.");
        }
        if (porcentajeDescuento < 0 || porcentajeDescuento > DESCUENTO_MAXIMO) {
            throw new IllegalArgumentException(
                    "El descuento debe estar entre 0 y " + DESCUENTO_MAXIMO + " %.");
        }

        // Precio de una noche: habitación + servicios marcados
        double precioNoche = tipo.getPrecioPorNoche();
        if (desayuno) {
            precioNoche += PRECIO_DESAYUNO_NOCHE;
        }
        if (aparcamiento) {
            precioNoche += PRECIO_APARCAMIENTO_NOCHE;
        }

        double subtotal = redondear(precioNoche * noches);
        double descuento = redondear(subtotal * porcentajeDescuento / 100.0);
        double total = redondear(subtotal - descuento);

        return new ResumenEconomico(subtotal, descuento, total);
    }

    /**
     * Creamos este método auxiliar para redondear un importe a 2 decimales y
     * evitar resultados como 12.300000000000001 por la precisión de los double.
     */
    private double redondear(double valor) {
        return Math.round(valor * 100.0) / 100.0;
    }
}
