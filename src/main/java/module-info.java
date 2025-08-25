module com.cinthiasystems.lineas2 {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;
    requires javafx.graphics;
    requires java.desktop;

    opens com.cinthiasystems.lineas2 to javafx.fxml;
    exports com.cinthiasystems.lineas2;
    exports com.cinthiasystems.lineas2.controller;
    opens com.cinthiasystems.lineas2.controller to javafx.fxml;
}