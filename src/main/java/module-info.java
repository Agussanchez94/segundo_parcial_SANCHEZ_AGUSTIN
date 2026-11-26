module com.mycompany.modelo {
    requires javafx.controls;
    requires javafx.fxml;
    opens modelo to javafx.base;

    opens com.mycompany.modelo to javafx.fxml;
    exports com.mycompany.modelo;
}
