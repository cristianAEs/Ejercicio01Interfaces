package controladores;

import conectores.ConectorMySQL;
import conectores.ConectorMongoDB;
import conectores.InstanciaConexion;
import funciones.Utilidades;
import javafx.application.Platform;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;

import java.io.IOException;
import java.util.Objects;
import java.util.Optional;
import java.util.ArrayList;
import java.util.List;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.paint.Color;
import javafx.stage.Modality;
import javafx.stage.Stage;
import modelos.*;
import servicios.S_Jugadores;
import servicios.S_Jugadores_mongo;


public class MainAppController {
    @FXML
    ImageView imvFotosJugadores;

    @FXML
    private Label lblNombre, lblEdad, lblPosicion, lblDorsal, lblContadorLista;

    @FXML
    private ChoiceBox cbSelectorTipoArchivo;

    @FXML
    private Button btnPrevio, btnSiguiente, btnModificar, btnBorrar, btnGuardar;

    private final InstanciaConexion instancia = InstanciaConexion.getInstancia();
    private List<Jugador> jugadores = new ArrayList<>();
    private int indice = 0;


    @FXML private void initialize() {
        lblContadorLista.setTextFill(Color.color(1.0F, 1.0F, 1.0F));
        lblContadorLista.setStyle("-fx-font-weight: bold");

        // Asignamos iconos a los botones controladores de la imagen del jugador
        Image icono1 = new Image(getClass().getResourceAsStream("/iconos/arrow-big-left-W.png"));
        Image icono2 = new Image(getClass().getResourceAsStream("/iconos/arrow-big-right-W.png"));
        btnPrevio.setGraphic(new ImageView(icono1));
        btnSiguiente.setGraphic(new ImageView(icono2));

        ObservableList<String> listadoArchivos = FXCollections.observableArrayList();
        listadoArchivos.addAll("txt", "json", "mysql", "mongoDB");
        cbSelectorTipoArchivo.setItems(listadoArchivos);
        cbSelectorTipoArchivo.setValue(listadoArchivos.getFirst());

        cargarContenidoArchivo(listadoArchivos.getFirst());

        cbSelectorTipoArchivo.getSelectionModel().selectedIndexProperty().addListener(new ChangeListener<Number>() {
            @Override
            public void changed(ObservableValue<? extends Number> observableValue, Number valorViejo, Number valorNuevo) {
                cargarContenidoArchivo(listadoArchivos.get((Integer) valorNuevo));
            }
        });
    }

    public void onBtnInsertarClick() {
        String rutaVistaAdd = "/vistas/modalAdd-view.fxml";
        mostrarModal(rutaVistaAdd, "insertar");
    }

    public void onBtnModificarClick() {
        String rutaVistaMod = "/vistas/modalMod-view.fxml";
        mostrarModal(rutaVistaMod, "modificar");
    }

    public void onBtnBorrarClick() {
        String tipoArchivo = cbSelectorTipoArchivo.getValue().toString();

        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("BORRAR REGISTRO");
        alert.setHeaderText(null);
        alert.setContentText("¿Está seguro de que desea eliminar esta ficha?:\n\n" + jugadores.get(indice).toString() + "\n ");
        Optional<ButtonType> botonPulsado = alert.showAndWait();

        if (botonPulsado.get().equals(ButtonType.OK)) {
            if (tipoArchivo.equals("mysql")) { // Si el origen es mysql primero borra registro
                new S_Jugadores().eliminarRegistro(jugadores.get(indice).getId());
            }

            if (tipoArchivo.equals("mongoDB")) {
                new S_Jugadores_mongo().eliminarRegistro(jugadores.get(indice).getIdMongo());
            }

            if (jugadores.size() != 1) { // Después actualiza internamente la lista y el índice
                if (indice == jugadores.size() - 1) {
                    jugadores.remove(indice);
                    indice--;
                } else {
                    jugadores.remove(indice);
                }
                mostrarDatosVista();

            } else {
                indice = 0;
                jugadores.remove(indice);
                mostrarVistaVacia();
            }
        }
    }

    public void onBtnGuardarClick() {
        try {
            Utilidades.guardarArchivo(cbSelectorTipoArchivo.getValue().toString(), jugadores);

            ButtonType continuar = new ButtonType("Continuar", ButtonBar.ButtonData.OK_DONE);
            ButtonType salir = new ButtonType("Salir", ButtonBar.ButtonData.CANCEL_CLOSE);

            Alert alert = new Alert(Alert.AlertType.CONFIRMATION, "", continuar, salir);
            alert.setTitle("GUARDAR ARCHIVO");
            alert.setHeaderText(null);
            alert.setContentText("Archivo guardado correctamente." + "\n\n¿Desea seguir ejecutando el programa?." + "\n ");

            Optional<ButtonType> botonPulsado = alert.showAndWait();

            if (botonPulsado.orElse(continuar) == salir) {
                Platform.exit();
            }

        } catch (Exception e) {
            Alert error = new Alert(Alert.AlertType.ERROR);
            error.setTitle("ERROR");
            error.setHeaderText(null);
            error.setContentText("Se ha producido el siguente error:" + "\n\n" + e + "\n ");
            //e.printStackTrace();
        }
    }

    public void onBtnPrevioClick() {
        if (indice > 0) {
            indice--;
        } else {
            indice = jugadores.size() - 1;
        }
        mostrarDatosVista();
    }

    public void onBtnSiguienteClick() {
        if (indice < jugadores.size() - 1) {
            indice++;
        } else {
            indice = 0;
        }
        mostrarDatosVista();
    }

    public void cargarContenidoArchivo(String tipoArchivo) {
        if (!jugadores.isEmpty()) { // Limpia la lista al cambiar el tipo de archivo
            jugadores.clear();
            indice = 0;
        }

        if (tipoArchivo.equals("mysql")) {
            llamarBDsql();
            btnGuardar.setText("SALIR");
        } else if (tipoArchivo.equals("mongoDB")) {
            llamarBDmongo();
            btnGuardar.setText("SALIR");
        } else {
            jugadores = Utilidades.cargarArchivo(tipoArchivo);
            btnGuardar.setText("GUARDAR");
        }

        if (!jugadores.isEmpty()) {
            mostrarDatosVista();
        } else {
            mostrarVistaVacia();
        }
    }

    public void mostrarDatosVista() {
        lblNombre.setText(jugadores.get(indice).getNombre() + " " + jugadores.get(indice).getApellidos());
        lblEdad.setText(jugadores.get(indice).getEdad() + " años");
        lblPosicion.setText(jugadores.get(indice).getPosicion());
        lblDorsal.setText("Dorsal " + jugadores.get(indice).getDorsal());

        // Dará error si la propiedad urlFoto es String vacío o null
        //Image foto = new Image(getClass().getResourceAsStream(jugadores.get(indice).getUrlFoto()));
        Image foto = new Image(Objects.requireNonNull(getClass().getResourceAsStream(jugadores.get(indice).getUrlFoto())));
        imvFotosJugadores.setImage(foto);

        mostrarContadorLista();
        activarBotoneraFichas(true);
    }

    public void mostrarVistaVacia() {
        lblNombre.setText("Vacío");
        lblEdad.setText("Vacío");
        lblPosicion.setText("Vacío");
        lblDorsal.setText("Vacío");

        Image foto = new Image(Objects.requireNonNull(getClass().getResourceAsStream("/imagenes/vacio.jpg")));
        imvFotosJugadores.setImage(foto);

        mostrarContadorLista();
        activarBotoneraFichas(false);
    }

    public void mostrarModal(String rutaVista, String accion) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(rutaVista));
            Parent root = loader.load();
            Scene scene = new Scene(root);
            Stage stage = new Stage();

            String tipoArchivo = cbSelectorTipoArchivo.getValue().toString();

            switch (accion) {
                case "insertar":
                    stage.setTitle("INSERTAR REGISTRO");
                    ModalAddController modalInsertar = loader.getController();
                    modalInsertar.initialize(jugadores, indice, tipoArchivo); //objetos y arrays se pasan siempre por referencia
                    break;
                case "modificar":
                    stage.setTitle("MODIFICAR REGISTRO");
                    ModalModController modalModificar = loader.getController();
                    modalModificar.initialize(jugadores, indice, tipoArchivo); //objetos y arrays se pasan siempre por referencia
                    break;
            }

            stage.setScene(scene);
            stage.setResizable(false);
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.showAndWait();

            if (tipoArchivo.equals("mysql")) { //
                llamarBDsql();
            }

            if (tipoArchivo.equals("mongoDB")) {
                llamarBDmongo();
            }

            mostrarDatosVista(); // Cada vez que se cierra un modal refresca la vista principal

        } catch (IOException e) {
            System.out.println("ERROR - " + e);
            //e.printStackTrace();
        }
    }

    public void activarBotoneraFichas(boolean seActiva) {
        btnPrevio.setDisable(!seActiva);
        btnSiguiente.setDisable(!seActiva);
        btnModificar.setDisable(!seActiva);
        btnBorrar.setDisable(!seActiva);
    }

    public void mostrarContadorLista() {
        if (!jugadores.isEmpty()) {
            lblContadorLista.setText((indice + 1) + "/" + jugadores.size());
        } else {
            lblContadorLista.setText("Vacío");
        }
    }

    public void llamarBDsql() {
        instancia.limpiarAtributos();

        String host = "localhost";
        String puerto = "3306";
        String esquema = "proyecto1";
        String usuario = "root";
        String clave = "root";
        String tipoBD = "mysql";

        instancia.setHost(host);
        instancia.setPuerto(puerto);
        instancia.setEsquema(esquema);
        instancia.setUsuario(usuario);
        instancia.setClave(clave);
        instancia.setTipoBD(tipoBD);

        ConectorMySQL conector = new ConectorMySQL(host, puerto, esquema, usuario, clave);
        conector.establecerConexion();

        jugadores = new S_Jugadores().getRegistros();
    }

    public void llamarBDmongo() {
        instancia.limpiarAtributos();

        String host = "localhost";
        String puerto = "27017";
        String tipoBD = "mongoDB";

        instancia.setHost(host);
        instancia.setPuerto(puerto);
        instancia.setTipoBD(tipoBD);

        //ConectorMongoDB mongo = new ConectorMongoDB(host, puerto);
        jugadores = new S_Jugadores_mongo().getRegistros();
        //jugadores.forEach(System.out::println);
    }

}
