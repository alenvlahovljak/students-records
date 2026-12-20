module ba.unze.demo {
    requires javafx.controls;
    requires javafx.fxml;

    exports ba.unze.demo;
    opens ba.unze.demo.controllers to javafx.fxml;
}
