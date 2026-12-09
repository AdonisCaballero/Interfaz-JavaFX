package com.mycompany.reservahotelfx;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

/**
 * Clase principal de la aplicación JavaFX.
 *
 * Su objetivo principal es arrancar el programa: crea la ventana, carga el
 * diseño de primary.fxml dentro de ella y la muestra. No contiene lógica de
 * negocio ni de interfaz; de eso se encargan los demás paquetes.
 */
public class App extends Application {

    /**
     * Creamos este método, que JavaFX llama al iniciar la aplicación, para
     * montar la ventana. No indicamos un tamaño fijo en la escena para que la
     * ventana se ajuste al contenido del FXML y no se corte ningún control.
     */
    @Override
    public void start(Stage stage) throws IOException {
        Scene scene = new Scene(loadFXML("primary"));
        stage.setTitle("Reserva de habitaciones");
        stage.setScene(scene);
        stage.show();
    }

    /**
     * Creamos este método auxiliar que carga un archivo FXML (sin escribir la
     * extensión) desde la carpeta de recursos y devuelve su contenido ya
     * convertido en controles. Al cargarlo, JavaFX crea también el controlador
     * indicado en el atributo fx:controller del FXML.
     */
    private static Parent loadFXML(String fxml) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource(fxml + ".fxml"));
        return fxmlLoader.load();
    }

    public static void main(String[] args) {
        launch();
    }
}
