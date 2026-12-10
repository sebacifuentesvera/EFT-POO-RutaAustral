module com.rutaaustral.rutaaustral {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    opens com.rutaaustral.rutaaustral.controlador to javafx.fxml;
    exports com.rutaaustral.rutaaustral.controlador;



    opens com.rutaaustral.rutaaustral to javafx.fxml;
    exports com.rutaaustral.rutaaustral;
}