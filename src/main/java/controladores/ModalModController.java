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

public class ModalModController {
    @FXML
    private TextField txtNombre, txtApellidos, txtEdad, txtPosicion, txtClub, txtDorsal;

    @FXML
    private Button btnModificar, btnCancelar;

    private List<Jugador> jugadores = new ArrayList<>();
    private int indice;
    private String tipoArchivo = "";


    @FXML
    public void initialize(List<Jugador> listaJugadores, int indiceP, String tipoArc) {
        jugadores = listaJugadores;
        indice = indiceP;
        tipoArchivo = tipoArc;
        cargarCampos();
    }

    public void cargarCampos() {
        txtNombre.setText(jugadores.get(indice).getNombre());
        txtApellidos.setText(jugadores.get(indice).getApellidos());
        txtEdad.setText(jugadores.get(indice).getEdad());
        txtPosicion.setText(jugadores.get(indice).getPosicion());
        txtClub.setText(jugadores.get(indice).getClub());
        txtDorsal.setText(jugadores.get(indice).getDorsal());
    }

    public void onBtnModClick(ActionEvent actionEvent) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("MODIFICAR REGISTRO");
        alert.setHeaderText(null);
        alert.setContentText("¿Está seguro de que desea modificar esta ficha?\n\n");
        Optional<ButtonType> botonPulsado = alert.showAndWait();

        if (botonPulsado.get().equals(ButtonType.OK)) {
            jugadores.get(indice).setNombre(txtNombre.getText());
            jugadores.get(indice).setApellidos(txtApellidos.getText());
            jugadores.get(indice).setEdad(txtEdad.getText());
            jugadores.get(indice).setPosicion(txtPosicion.getText());
            jugadores.get(indice).setClub(txtClub.getText());
            jugadores.get(indice).setDorsal(txtDorsal.getText());

            if (tipoArchivo.equals("mysql")) {
                new S_Jugadores().modificarRegistro(jugadores.get(indice));
            }

            if (tipoArchivo.equals("mongoDB")) {
                new S_Jugadores_mongo().modificarRegistro(jugadores.get(indice));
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
