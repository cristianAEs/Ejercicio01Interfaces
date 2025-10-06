package lanzador;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class CartasApp extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(CartasApp.class.getResource("/vistas/mainApp-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load());

        // Carga de estilos css por código
        String css = this.getClass().getResource("/estilos/vistaPrincipal.css").toExternalForm();
        scene.getStylesheets().add(css);

        stage.setTitle("CRUD Cartas");
        stage.setScene(scene);
        stage.show();
        stage.setResizable(false);
        stage.centerOnScreen();
    }
}
