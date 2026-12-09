package com.mycompany.reservahotelfx.model;

/**
 * Enumerado que representa los tipos de habitación que ofrece el hotel.
 *
 * Su objetivo principal es guardar en un único lugar el nombre y el precio por
 * noche de cada tipo de habitación. Así, si algún día cambia una tarifa, solo
 * tenemos que modificarla aquí y el resto de la aplicación se actualiza sola.
 */
public enum TipoHabitacion {

    // Cada constante recibe el nombre que se mostrará al usuario y su precio por noche (en €)
    INDIVIDUAL("Individual", 50.0),
    DOBLE("Doble", 75.0),
    SUITE("Suite", 120.0);

    private final String nombre;
    private final double precioPorNoche;

    /**
     * Creamos este constructor, que Java ejecuta automáticamente para cada
     * constante del enumerado, para guardar su nombre y su precio.
     */
    TipoHabitacion(String nombre, double precioPorNoche) {
        this.nombre = nombre;
        this.precioPorNoche = precioPorNoche;
    }

    public double getPrecioPorNoche() {
        return precioPorNoche;
    }

    /**
     * Sobrescribimos toString() para que el ComboBox muestre "Doble" en lugar
     * de "DOBLE". El ComboBox usa este método para saber qué texto pintar.
     */
    @Override
    public String toString() {
        return nombre;
    }
}
