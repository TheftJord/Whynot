module com.glasses {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.glasses to javafx.fxml;
    exports com.glasses;
}
