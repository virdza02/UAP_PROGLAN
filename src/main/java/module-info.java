module com.example.foodorder {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;

    opens com.example.foodorder to javafx.fxml;
    exports com.example.foodorder;
}