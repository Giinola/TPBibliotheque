module com.example.tp8biblio {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    exports com.example.tp8biblio;
    exports com.example.tp8biblio.DAO;
    exports com.example.tp8biblio.model;
    exports com.example.tp8biblio.controller;

    opens com.example.tp8biblio to javafx.fxml;
    opens com.example.tp8biblio.DAO to javafx.fxml;
    opens com.example.tp8biblio.model to javafx.fxml;
    opens com.example.tp8biblio.controller to javafx.fxml; // ✅ AJOUTE CETTE LIGNE
}
