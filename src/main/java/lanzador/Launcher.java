package lanzador;

import funciones.AppConsola;
import javafx.application.Application;

public class Launcher {


    public static void main(String[] args) {

        final boolean GUI = false;

        if (GUI) { // Ejecuta programa con GUI
            Application.launch(CartasApp.class, args);

        } else { // Ejecuta programa consola
            AppConsola.ejecutarPrograma();
        }
    }
}
