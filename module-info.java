/**
 * Descriptor del módulo de la aplicación.
 *
 * Indica qué módulos de JavaFX necesitamos y qué paquetes deben ser accesibles
 * para que JavaFX pueda funcionar.
 */
module com.mycompany.reservahotelfx {
    requires javafx.controls;
    requires javafx.fxml;

    // Abrimos el paquete a javafx.fxml para que pueda crear el controlador y
    // rellenar sus campos @FXML mediante reflexión
    opens com.mycompany.reservahotelfx to javafx.fxml;
    exports com.mycompany.reservahotelfx;
}
