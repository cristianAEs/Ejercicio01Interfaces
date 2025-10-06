package controladores;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import modelos.Jugador;
import servicios.S_Jugadores;
import servicios.S_Jugadores_mongo;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ModalAddController {
    @FXML
    private TextField txtNombre, txtApellidos, txtEdad, txtPosicion, txtClub, txtDorsal;

    @FXML
    private Button btnInsertar, btnCancelar;

    private List<Jugador> jugadores = new ArrayList<>();
    private int indice;
    private String tipoArchivo = "";


    @FXML
    public void initialize(List<Jugador> listaJugadores, int indiceP, String tipoArc) {
        jugadores = listaJugadores;
        indice = indiceP;
        tipoArchivo = tipoArc;
    }

    public void onBtnAddClick(ActionEvent actionEvent) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("INSERTAR REGISTRO");
        alert.setHeaderText(null);
        alert.setContentText("¿Está seguro de que desea insertar esta ficha?\n\n");
        Optional<ButtonType> botonPulsado = alert.showAndWait();

        if (botonPulsado.get().equals(ButtonType.OK)) {
            Jugador jugador = new Jugador(txtNombre.getText(), txtApellidos.getText(),
                    txtEdad.getText(), txtPosicion.getText(), txtClub.getText(), txtDorsal.getText());
            jugadores.add(jugador);

            if (tipoArchivo.equals("mysql")) {
                new S_Jugadores().insertarRegistro(jugador);
            }

            if (tipoArchivo.equals("mongoDB")) {
                new S_Jugadores_mongo().insertarRegistro(jugador);
            }

            cerrarModal();
        }
    }

    public void onBtnCancelClick(ActionEvent actionEvent) {
        cerrarModal();
    }

    public void cerrarModal() {
        Stage stage = (Stage) btnCancelar.getScene().getWindow();
        stage.close();
    }

}
