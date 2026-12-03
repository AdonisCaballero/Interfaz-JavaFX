module com.mycompany.reservahotelfx {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.mycompany.reservahotelfx to javafx.fxml;
    exports com.mycompany.reservahotelfx;
}
