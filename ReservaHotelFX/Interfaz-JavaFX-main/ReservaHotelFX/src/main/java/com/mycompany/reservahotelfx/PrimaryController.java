package com.mycompany.reservahotelfx;

import com.mycompany.reservahotelfx.model.ResumenEconomico;
import com.mycompany.reservahotelfx.model.TipoHabitacion;
import com.mycompany.reservahotelfx.service.CalculadoraReserva;
import java.util.Locale;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.control.Spinner;
import javafx.scene.control.SpinnerValueFactory;

/**
 * Controlador de la pantalla principal (primary.fxml).
 *
 * Su objetivo principal es hacer de puente entre la interfaz y la lógica:
 * lee lo que el usuario ha elegido en los controles, se lo pasa a
 * CalculadoraReserva y muestra el resultado en las etiquetas. Aquí no hay
 * cálculos de precios; esa responsabilidad es de la clase del paquete service.
 */
public class PrimaryController {

    private static final int MAX_NOCHES = 30;

    // Locale español para mostrar los importes con coma decimal (1.234,50€)
    private static final Locale LOCALE_ES = new Locale("es", "ES");

    // Controles de la interfaz. Cada nombre debe coincidir con el fx:id del FXML
    // para que JavaFX los enlace automáticamente al cargar la pantalla.
    @FXML private ComboBox<TipoHabitacion> cbHabitacion;
    @FXML private Spinner<Integer> SpNumNoches;
    @FXML private CheckBox chkDesayuno;
    @FXML private CheckBox chkAlojamiento;   // en la interfaz es el checkbox de "Aparcamiento"
    @FXML private Slider slDescuento;
    @FXML private Label lblPorcentajeDescuento;
    @FXML private Label lblPrecioSubtotal;
    @FXML private Label lblPrecioDescuento;
    @FXML private Label lblPrecioTotal;
    @FXML private Button btnCalcular;
    @FXML private Button btnLimpiar;

    // Objeto con la lógica de negocio; lo creamos una sola vez y lo reutilizamos
    private final CalculadoraReserva calculadora = new CalculadoraReserva();

    /**
     * Creamos este método de inicialización, que JavaFX ejecuta
     * automáticamente justo después de cargar el FXML (cuando los controles ya
     * existen). Aquí dejamos preparada la pantalla: rellenamos el combo,
     * configuramos el spinner y el slider, y asignamos a cada botón lo que
     * debe hacer al pulsarlo.
     */
    @FXML
    private void initialize() {
        // Rellenamos el combo con los tipos de habitación del enumerado
        cbHabitacion.setItems(FXCollections.observableArrayList(TipoHabitacion.values()));
        cbHabitacion.setPromptText("Seleccione...");

        // El spinner necesita una "fábrica de valores": mínimo 1, máximo 30, inicial 1
        SpNumNoches.setValueFactory(
                new SpinnerValueFactory.IntegerSpinnerValueFactory(1, MAX_NOCHES, 1));

        // El slider se ajusta a valores enteros (snapToTicks) y, con un listener,
        // actualizamos la etiqueta "X %" cada vez que el usuario lo mueve
        slDescuento.setMax(CalculadoraReserva.DESCUENTO_MAXIMO);
        slDescuento.setSnapToTicks(true);
        slDescuento.valueProperty().addListener((obs, anterior, nuevo) ->
                lblPorcentajeDescuento.setText(Math.round(nuevo.doubleValue()) + " %"));

        btnCalcular.setOnAction(event -> calcular());
        btnLimpiar.setOnAction(event -> limpiar());
    }

    /**
     * Creamos este método que se ejecuta al pulsar "Calcular". Recogemos los
     * valores de los controles, se los pasamos a la calculadora y mostramos el
     * resumen. Si la calculadora detecta un dato incorrecto (por ejemplo, que
     * no hemos elegido habitación), capturamos la excepción y avisamos al
     * usuario con una ventana en lugar de dejar que la aplicación falle.
     */
    private void calcular() {
        try {
            ResumenEconomico resumen = calculadora.calcular(
                    cbHabitacion.getValue(),
                    SpNumNoches.getValue(),
                    chkDesayuno.isSelected(),
                    chkAlojamiento.isSelected(),
                    (int) Math.round(slDescuento.getValue()));
            mostrarResumen(resumen);
        } catch (IllegalArgumentException ex) {
            mostrarAviso(ex.getMessage());
        }
    }

    /**
     * Creamos este método que se ejecuta al pulsar "Limpiar". Devuelve cada
     * control a su estado inicial y pone el resumen económico a cero.
     */
    private void limpiar() {
        cbHabitacion.getSelectionModel().clearSelection();
        SpNumNoches.getValueFactory().setValue(1);
        chkDesayuno.setSelected(false);
        chkAlojamiento.setSelected(false);
        slDescuento.setValue(0);
        mostrarResumen(ResumenEconomico.vacio());
    }

    /**
     * Creamos este método que escribe en las tres etiquetas del resumen
     * (subtotal, descuento y total) los importes del objeto recibido.
     */
    private void mostrarResumen(ResumenEconomico resumen) {
        lblPrecioSubtotal.setText(formatearEuros(resumen.getSubtotal()));
        lblPrecioDescuento.setText(formatearEuros(resumen.getDescuento()));
        lblPrecioTotal.setText(formatearEuros(resumen.getTotal()));
    }

    /**
     * Creamos este método que convierte un número en texto con formato de
     * euros: dos decimales, coma como separador decimal y punto para los miles.
     */
    private String formatearEuros(double importe) {
        return String.format(LOCALE_ES, "%,.2f€", importe);
    }

    /**
     * Creamos este método que muestra una ventana emergente de advertencia con
     * el mensaje recibido. showAndWait() detiene la ejecución hasta que el
     * usuario cierra la ventana.
     */
    private void mostrarAviso(String mensaje) {
        Alert alerta = new Alert(Alert.AlertType.WARNING);
        alerta.setTitle("Datos incompletos");
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }
}
