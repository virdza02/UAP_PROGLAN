module com.example.moduluap {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;

    opens com.example.moduluap to javafx.fxml;
    exports com.example.moduluap;
}