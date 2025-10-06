package funciones;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import modelos.Jugador;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


public class Utilidades {

    private Utilidades() {}


    public static List<Jugador> cargarArchivo(String tipoArchivo) {
        List<Jugador> listaTemporal = new ArrayList<>();
        File archivo = new File("src/main/resources/archivos/fichas." + tipoArchivo);

        try (Scanner lectorDatos = new Scanner(archivo)) {
            while (lectorDatos.hasNextLine()) {
                // Creamos array objetos persona en primera lectura
                String linea = lectorDatos.nextLine();

                switch (tipoArchivo) {
                    case "txt":
                        String[] splitCadena = linea.split(",");
                        // Constructor 2 - nombre, apellidos, edad, posicion, club, dorsal, urlFoto
                        Jugador jugador = new Jugador(splitCadena[0], splitCadena[1], splitCadena[2], splitCadena[3], splitCadena[4], splitCadena[5], splitCadena[6]);
                        listaTemporal.add(jugador); // Array cargado al inicio del programa
                        break;
                    case "json":
                        ObjectMapper objMap = new ObjectMapper();
                        listaTemporal = objMap.readValue(linea, new TypeReference<>(){}); // Array cargado al inicio del programa
                        break;
                }
            }

        } catch (FileNotFoundException e) {
            System.out.println("ERROR Lectura.");
            //e.printStackTrace();
        } catch (Exception e) {
            System.out.println("ERROR Lectura JSON");
            //e.printStackTrace();
        }
        // Necesario si los objetos Jugador no tienen la propiedad urlFoto correcta
        //cargarRutaImagenes(listaTemporal, tipoArchivo);

        return listaTemporal;
    }

    public static void guardarArchivo(String tipoArchivo, List<Jugador> registrosJugadores) {
        switch (tipoArchivo) {
            case "txt":
                try {
                    FileWriter escribirArchivo = new FileWriter("src/main/resources/archivos/fichas." + tipoArchivo);
                    for (Jugador jugador : registrosJugadores) {
                        escribirArchivo.write(jugador.formatoCSV());
                        escribirArchivo.write("\n");
                    }
                    escribirArchivo.close();

                } catch (IOException e) {
                    System.out.println("ERROR." + e);
                    //e.printStackTrace();
                }
                break;

            case "json":
                try {
                    ObjectMapper objMap = new ObjectMapper();
                    objMap.writeValue(new File("src/main/resources/archivos/fichas." + tipoArchivo), registrosJugadores);
                } catch (Exception e) {
                    System.out.println("ERROR." + e);
                    //e.printStackTrace();
                }
                break;
        }
    }

    private static void cargarRutaImagenes(List<Jugador> listaTemporal, String tipoArchivo) {
        List<String> rutaImagenes = new ArrayList<>();
        File ruta = new File("src/main/resources/imagenes/");
        File[] rutas = ruta.listFiles();

        for (File f : rutas) {
            String trozo = f.getPath().replace("\\", "/"); // para windows
            String[] trozos = trozo.split("/");
            int size = trozos.length;
            rutaImagenes.add("/imagenes/" + trozos[size - 1]);
        }

        for (Jugador p : listaTemporal) {
            for (String rutaFoto : rutaImagenes) {
                String dorsal = p.getDorsal();
                String dorsalObjetivo = "";

                switch (tipoArchivo) { // Añade la ruta de los recursos de imagen a la propiedad urlFoto de cada jugador
                    case "txt":
                        dorsalObjetivo = rutaFoto.split("/imagenes/")[1].split("f-")[0];
                        break;
                    case "json":
                        dorsalObjetivo = rutaFoto.split("/imagenes/")[1].split("m-")[0];
                }

                if (dorsal.equals(dorsalObjetivo)) {
                    p.setUrlFoto(rutaFoto);
                    break;
                }

            }
        }
    };

}
