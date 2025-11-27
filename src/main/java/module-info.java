module com.example.dimasaper2 {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.dimasaper2 to javafx.fxml;
    exports com.example.dimasaper2;
}