module com.rutaaustral.rutaaustral {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.rutaaustral.rutaaustral to javafx.fxml;
    exports com.rutaaustral.rutaaustral;
}