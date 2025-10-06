module com.example.cartas {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;
    requires javafx.base;
    requires javafx.graphics;
    requires com.fasterxml.jackson.databind;
    requires com.fasterxml.jackson.core;
    requires java.sql;
    requires org.mongodb.driver.sync.client;
    requires org.mongodb.bson;
    requires org.mongodb.driver.core;


    exports modelos;
    opens modelos to javafx.fxml;
    exports lanzador;
    opens lanzador to javafx.fxml;
    exports controladores;
    opens controladores to javafx.fxml;
}
