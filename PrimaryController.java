package com.mycompany.reservahotelfx;

import com.mycompany.reservahotelfx.model.ResumenEconomico;
import com.mycompany.reservahotelfx.model.TipoHabitacion;
import com.mycompany.reservahotelfx.service.CalculadoraReserva;
import java.util.Locale;
import java.util.Optional;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ChoiceDialog;
import javafx.scene.control.ColorPicker;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Dialog;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.control.Spinner;
import javafx.scene.control.SpinnerValueFactory;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;

/**
 * Controlador de la pantalla principal (primary.fxml).
 *
 * Su objetivo principal es hacer de puente entre la interfaz y la lógica:
 * lee lo que el usuario ha elegido en los controles, se lo pasa a
 * CalculadoraReserva y muestra el resultado en las etiquetas. Aquí no hay
 * cálculos de precios; esa responsabilidad es de la clase del paquete service.
 *
 * A diferencia de la versión Swing, ya no existe el botón "Calcular": el
 * presupuesto se recalcula automáticamente mediante listeners cada vez que el
 * usuario modifica cualquier dato.
 */
public class PrimaryController {

    private static final int MAX_NOCHES = 30;

    // Locale español para mostrar los importes con coma decimal (1.234,50 €)
    private static final Locale LOCALE_ES = Locale.forLanguageTag("es-ES");

    // Controles de la interfaz. Cada nombre debe coincidir EXACTAMENTE con el
    // fx:id del FXML para que el FXMLLoader los inyecte al cargar la pantalla.
    @FXML private VBox raiz;   // contenedor raíz: sobre él aplicamos el estilo elegido
    @FXML private ComboBox<TipoHabitacion> cmbHabitacion;
    @FXML private Spinner<Integer> spnNoches;
    @FXML private CheckBox chkDesayuno, chkAparcamiento;
    @FXML private Slider sldDescuento;
    @FXML private Label lblPorcentaje, lblSubtotal, lblDescuento, lblTotal;

    // Objeto con la lógica de negocio; lo creamos una sola vez y lo reutilizamos
    private final CalculadoraReserva calculadora = new CalculadoraReserva();

    // Estilo elegido por el usuario desde el menú "Cambiar estilo".
    // null significa "usar el valor definido en estilos.css".
    private String fuenteElegida = null;
    private String colorElegido = null;

    /**
     * JavaFX ejecuta este método automáticamente después de cargar el FXML y
     * de inyectar los controles (por eso no se puede hacer en el constructor).
     * Aquí inicializamos los controles, vinculamos propiedades (binding) y
     * registramos los listeners que recalculan el presupuesto.
     */
    @FXML
    private void initialize() {
        // --- Inicialización de los controles ---
        cmbHabitacion.setItems(FXCollections.observableArrayList(TipoHabitacion.values()));
        cmbHabitacion.getSelectionModel().selectFirst();

        // El spinner necesita una "fábrica de valores": mínimo 1, máximo 30, inicial 1
        spnNoches.setValueFactory(
                new SpinnerValueFactory.IntegerSpinnerValueFactory(1, MAX_NOCHES, 1));

        // --- Binding: el texto de la etiqueta sigue siempre al valor del slider ---
        lblPorcentaje.textProperty().bind(
                sldDescuento.valueProperty().asString("%.0f %%"));

        // --- Listeners: recalculamos cuando cambia cualquier dato ---
        cmbHabitacion.valueProperty().addListener((obs, anterior, nuevo) -> calcular());
        spnNoches.valueProperty().addListener((obs, anterior, nuevo) -> calcular());
        chkDesayuno.selectedProperty().addListener((obs, anterior, nuevo) -> calcular());
        chkAparcamiento.selectedProperty().addListener((obs, anterior, nuevo) -> calcular());
        sldDescuento.valueProperty().addListener((obs, anterior, nuevo) -> calcular());

        // Cálculo inicial para mostrar el presupuesto desde el primer momento
        calcular();
    }

    /**
     * Recoge los valores de los controles, se los pasa a la calculadora y
     * muestra el resumen. Si la calculadora detecta un dato incorrecto,
     * capturamos la excepción y avisamos al usuario con una ventana.
     */
    private void calcular() {
        try {
            ResumenEconomico resumen = calculadora.calcular(
                    cmbHabitacion.getValue(),
                    spnNoches.getValue(),
                    chkDesayuno.isSelected(),
                    chkAparcamiento.isSelected(),
                    (int) Math.round(sldDescuento.getValue()));
            mostrarResumen(resumen);
        } catch (IllegalArgumentException ex) {
            mostrarAviso(ex.getMessage());
        }
    }

    /**
     * Acción del botón "Limpiar" (enlazada en el FXML con onAction="#limpiar").
     * Devuelve cada control a su estado inicial. No hace falta tocar las
     * etiquetas económicas ni la del porcentaje: los listeners y el binding
     * las actualizan solos al restablecer los controles.
     */
    @FXML
    private void limpiar() {
        cmbHabitacion.getSelectionModel().selectFirst();
        spnNoches.getValueFactory().setValue(1);
        chkDesayuno.setSelected(false);
        chkAparcamiento.setSelected(false);
        sldDescuento.setValue(0);
    }

    /**
     * Menú "Cambiar estilo" > "Cambiar tipografía...". Muestra un diálogo con
     * todas las familias tipográficas instaladas y aplica la elegida.
     */
    @FXML
    private void cambiarTipografia() {
        String actual = (fuenteElegida != null) ? fuenteElegida : Font.getDefault().getFamily();

        ChoiceDialog<String> dialogo = new ChoiceDialog<>(actual, Font.getFamilies());
        dialogo.setTitle("Cambiar tipografía");
        dialogo.setHeaderText(null);
        dialogo.setContentText("Tipografía:");

        Optional<String> resultado = dialogo.showAndWait();
        resultado.ifPresent(familia -> {
            fuenteElegida = familia;
            aplicarEstilo();
        });
    }

    /**
     * Menú "Cambiar estilo" > "Cambiar color de los textos...". Muestra un
     * selector de color y aplica el elegido a todos los textos de la pantalla.
     */
    @FXML
    private void cambiarColorTexto() {
        ColorPicker selector = new ColorPicker(
                (colorElegido != null) ? Color.web(colorElegido) : Color.web("#334155"));

        Dialog<Color> dialogo = new Dialog<>();
        dialogo.setTitle("Cambiar color de los textos");
        dialogo.setHeaderText(null);
        dialogo.getDialogPane().setContent(selector);
        dialogo.getDialogPane().getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);
        dialogo.setResultConverter(boton ->
                boton == ButtonType.OK ? selector.getValue() : null);

        Optional<Color> resultado = dialogo.showAndWait();
        resultado.ifPresent(color -> {
            colorElegido = aHex(color);
            aplicarEstilo();
        });
    }

    /**
     * Construye un estilo en línea con la tipografía y el color elegidos y lo
     * aplica al nodo raíz. El estilo en línea tiene prioridad sobre la hoja
     * estilos.css y, al estar en la raíz, se hereda en toda la interfaz. El
     * color se aplica sobrescribiendo las variables -color-* de la hoja.
     */
    private void aplicarEstilo() {
        StringBuilder estilo = new StringBuilder();
        if (fuenteElegida != null) {
            estilo.append("-fx-font-family: \"").append(fuenteElegida).append("\"; ");
        }
        if (colorElegido != null) {
            estilo.append("-color-texto: ").append(colorElegido).append("; ")
                  .append("-color-titulo: ").append(colorElegido).append("; ")
                  .append("-color-porcentaje: ").append(colorElegido).append("; ")
                  .append("-color-total: ").append(colorElegido).append("; ");
        }
        raiz.setStyle(estilo.toString());
    }

    /** Convierte un Color de JavaFX en texto hexadecimal CSS (#rrggbb). */
    private String aHex(Color c) {
        return String.format("#%02x%02x%02x",
                Math.round(c.getRed() * 255),
                Math.round(c.getGreen() * 255),
                Math.round(c.getBlue() * 255));
    }

    /** Escribe en las etiquetas del resumen los importes del objeto recibido. */
    private void mostrarResumen(ResumenEconomico resumen) {
        lblSubtotal.setText(formatearEuros(resumen.getSubtotal()));
        lblDescuento.setText(formatearEuros(resumen.getDescuento()));
        lblTotal.setText(formatearEuros(resumen.getTotal()));
    }

    /** Convierte un número en texto con formato de euros: 1.234,50 € */
    private String formatearEuros(double importe) {
        return String.format(LOCALE_ES, "%,.2f €", importe);
    }

    /** Muestra una ventana emergente de advertencia con el mensaje recibido. */
    private void mostrarAviso(String mensaje) {
        Alert alerta = new Alert(Alert.AlertType.WARNING);
        alerta.setTitle("Datos incompletos");
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }
}
