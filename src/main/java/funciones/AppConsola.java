package funciones;

import modelos.Jugador;
import java.io.File;
import java.io.IOException;
import java.util.*;

public class AppConsola {
    // dos scanners para evitar errores de captura de teclado
    static Scanner leerCadenaTeclado = new Scanner(System.in);
    static String datoCadena = "";
    static Scanner leerNumeroTeclado = new Scanner(System.in);
    static int datoNumerico;

    static String tipoArchivo = "";
    static boolean continuarEjecucion = true;
    static List<Jugador> jugadores = new ArrayList<>();

    public AppConsola() {}

    public static void ejecutarPrograma() {
        do {
            menuSeleccion();

            if (tipoArchivo.equals("txt") || tipoArchivo.equals("json")) {
                comprobarExistenciaFicheros();
            } else {
                cargarListaFichas();
            }

            menuPrincipal();

        } while (continuarEjecucion);
    }

    static void comprobarExistenciaFicheros() {
        try {
            File archivo = new File("src/main/resources/archivos/fichas." + tipoArchivo);

            if (archivo.createNewFile()) {
                System.out.println("\n>> Creado archivo vacío \"" + archivo.getName() + "\" <<");
            } else {
                System.out.println("\n<< Cargado archivo existente >>");
                cargarListaFichas(); // Si existe carga los registros del archivo en el arrayList
            }

        } catch (IOException e) {
            System.out.println("ERROR Comprobación inicial archivo");
            //e.printStackTrace();
        }
    }

    static void cargarListaFichas() {
        switch (tipoArchivo) {
            case "txt":
            case "json":
                jugadores = Utilidades.cargarArchivo(tipoArchivo);
                break;
            case "mysql":
                //TODO IMPLEMENTAR
                //jugadores = blabla;
                //break;
            case "mongodb":
                //jugadores = bla;
                break;
        }
    }

    static void menuSeleccion() {
        do {
            System.out.print("\nSELECCIONE TIPO DE ARCHIVO (.JSON .TXT): ");
            datoCadena = leerCadenaTeclado.nextLine().toLowerCase();

        } while (!datoCadena.equals(".json") && !datoCadena.equals(".txt") && !datoCadena.equals("json") && !datoCadena.equals("txt"));

        tipoArchivo = datoCadena.contains("txt") ? "txt" : "json";
    }

    static void menuPrincipal() {
        do {
            System.out.println("\nMENÚ PRINCIPAL (" + tipoArchivo.toUpperCase() + ")\n");
            System.out.println("1. ALTA FICHA");
            System.out.println("2. MOSTRAR FICHAS");
            System.out.println("3. MODIFICAR");
            System.out.println("4. BORRAR");
            System.out.println("0. GUARDAR Y SALIR\n");

            do {
                try {
                    System.out.print("Seleccione una opción: ");
                    datoNumerico = leerNumeroTeclado.nextInt();

                    switch(datoNumerico) {
                        case 1:
                            menuAltaFicha();
                            break;
                        case 2:
                            menuMostrarFicha();
                            break;
                        case 3:
                            menuModificarFicha();
                            break;
                        case 4:
                            menuBorrarFicha();
                            break;
                        case 0:
                            continuarEjecucion = false;
                            guardarSalir();
                            break;
                    }
                } catch (InputMismatchException e) {
                    //e.printStackTrace();
                    leerNumeroTeclado.nextLine(); // limpia el buffer en caso de no insertar un número
                }
            } while (datoNumerico < 0 || datoNumerico > 4);

        } while (continuarEjecucion);
    }

    static void menuAltaFicha() {
        boolean continuarInsercion = true;
        List<String> datosPersona = new ArrayList<>();

        System.out.println("\nMENU ALTA FICHA");

        do {
            System.out.print("Introduce nombre: ");
            datosPersona.add(leerCadenaTeclado.nextLine());
            System.out.print("Introduce apellidos: ");
            datosPersona.add(leerCadenaTeclado.nextLine());
            System.out.print("Introduce edad: ");
            datosPersona.add(leerCadenaTeclado.nextLine());
            System.out.print("Introduce posición: ");
            datosPersona.add(leerCadenaTeclado.nextLine());
            System.out.print("Introduce club: ");
            datosPersona.add(leerCadenaTeclado.nextLine());
            System.out.print("Introduce dorsal: ");
            datosPersona.add(leerCadenaTeclado.nextLine());

            Jugador jugador = new Jugador(datosPersona.get(0), datosPersona.get(1), datosPersona.get(2),
                    datosPersona.get(3), datosPersona.get(4), datosPersona.get(5));
            jugadores.add(jugador); // añade la nueva alta a la lista
            datosPersona.clear();

            do {
                try {
                    System.out.print("¿Desea añadir otra ficha? (1.Sí 2.No): ");
                    datoNumerico = leerNumeroTeclado.nextInt();

                    if (datoNumerico == 2) {
                        continuarInsercion = false;
                        break;
                    }
                } catch (InputMismatchException e) {
                    //e.printStackTrace();
                    leerNumeroTeclado.nextLine();
                }
            } while (datoNumerico != 1);

        } while (continuarInsercion);
    }

    static void menuMostrarFicha() {
        boolean continuarListado = true;
        System.out.println("\nMENÚ MOSTRAR FICHAS (" + tipoArchivo.toUpperCase() + ")\n");

        do {
            mostrarRegistros();
            System.out.println("\nOrdenar por: 1.Nombre 2.Apellidos 3.Edad 4.Posición 5.Club 6.Dorsal (0 para salir)");

            do {
                try {
                    System.out.print("Seleccione opción: ");
                    datoNumerico = leerNumeroTeclado.nextInt();

                    if (datoNumerico == 0) {
                        continuarListado = false;
                        break;
                    }

                } catch (InputMismatchException e) {
                    //e.printStackTrace();
                    leerNumeroTeclado.nextLine();
                }
            } while (datoNumerico < 0 || datoNumerico > 6);

            if (!continuarListado) {
                break;
            }

            switch (datoNumerico) {
                case 1:
                    //Collections.sort(personas, Comparator.comparing(Persona::getNombre));
                    jugadores.sort(Comparator.comparing(Jugador::getNombre));
                    break;
                case 2:
                    jugadores.sort(Comparator.comparing(Jugador::getApellidos));
                    break;
                case 3:
                    jugadores.sort(Comparator.comparing(Jugador::getEdad));
                    break;
                case 4:
                    jugadores.sort(Comparator.comparing(Jugador::getPosicion));
                    break;
                case 5:
                    jugadores.sort(Comparator.comparing(Jugador::getClub));
                    break;
                case 6:
                    jugadores.sort(Comparator.comparing(Jugador::getDorsal));
            }

            do {
                try {
                    System.out.print("¿Desea ver el resultado y continuar? (1.Sí 2.No): ");
                    datoNumerico = leerNumeroTeclado.nextInt();

                    if (datoNumerico == 2) {
                        continuarListado = false;
                        break;
                    }
                } catch (InputMismatchException e) {
                    //e.printStackTrace();
                    leerNumeroTeclado.nextLine();
                }
            } while (datoNumerico != 1);

        } while (continuarListado);
    }

    static void menuModificarFicha() {
        boolean continuarModificacion = true;
        boolean estaVacio = jugadores.isEmpty();
        int indicePersona;
        int indiceCampo;
        String[] PROPIEDADES = new String[]{"nombre", "apellidos", "edad", "posición", "club", "dorsal"};

        System.out.println("\nMENU MODIFICAR FICHA (" + tipoArchivo.toUpperCase() + ")\n");

        do {
            if (!estaVacio) {
                mostrarRegistros();
                saltoLinea();

                do {
                    try {
                        System.out.print("Seleccione un registro (1-" + jugadores.size() + ", 0 para cancelar): ");
                        datoNumerico = leerNumeroTeclado.nextInt();

                        if (datoNumerico == 0) {
                            continuarModificacion = false;
                            break;
                        }

                    } catch (InputMismatchException e) {
                        //e.printStackTrace();
                        leerNumeroTeclado.nextLine();
                    }
                } while (datoNumerico < 0 || datoNumerico > jugadores.size());

                if (!continuarModificacion) {
                    break;
                }

                indicePersona = datoNumerico - 1;
                System.out.println("\n Selección -> " + jugadores.get(indicePersona).formatoCSV() + "\n");

                do {
                    try {
                        System.out.print("Seleccione campo a modificar (1.nombre 2.apellidos 3.edad 4.posición 5.club 6.dorsal): ");
                        datoNumerico = leerNumeroTeclado.nextInt();

                    } catch (InputMismatchException e) {
                        //e.printStackTrace();
                        leerNumeroTeclado.nextLine();
                    }
                } while (datoNumerico < 1 || datoNumerico > 6);

                indiceCampo = datoNumerico;
                System.out.print("Nuevo valor (" + PROPIEDADES[indiceCampo - 1] + "): ");
                datoCadena = leerCadenaTeclado.nextLine();

                switch (indiceCampo) {
                    case 1:
                        jugadores.get(indicePersona).setNombre(datoCadena);
                        break;
                    case 2:
                        jugadores.get(indicePersona).setApellidos(datoCadena);
                        break;
                    case 3:
                        jugadores.get(indicePersona).setEdad(datoCadena);
                        break;
                    case 4:
                        jugadores.get(indicePersona).setPosicion(datoCadena);
                        break;
                    case 5:
                        jugadores.get(indicePersona).setClub(datoCadena);
                        break;
                    case 6:
                        jugadores.get(indicePersona).setDorsal(datoCadena);
                }

            } else {
                System.out.println("El archivo está vacío");
                continuarModificacion = false;
                break;
            }

            do {
                try {
                    System.out.print("¿Desea modificar otra ficha? (1.Sí 2.No): ");
                    datoNumerico = leerNumeroTeclado.nextInt();

                    if (datoNumerico == 2) {
                        continuarModificacion = false;
                        break;
                    }
                } catch (InputMismatchException e) {
                    //e.printStackTrace();
                    leerNumeroTeclado.nextLine();
                }
            } while (datoNumerico != 1);
        } while (continuarModificacion);
    }

    static void menuBorrarFicha() {
        boolean continuarBorrado = true;
        boolean estaVacio = jugadores.isEmpty();
        System.out.println("\nMENÚ BORRAR FICHA (" + tipoArchivo.toUpperCase() + ")\n");

        do {
            if (!estaVacio) {
                mostrarRegistros();
                saltoLinea();

                do {
                    try {
                        if (jugadores.size() > 1) {
                            System.out.print("Seleccione la línea que quiere borrar (1-" + jugadores.size() + ", 0 para cancelar): ");
                        } else {
                            System.out.print("Seleccione la línea que quiere borrar (0 para cancelar): ");
                        }

                        datoNumerico = leerNumeroTeclado.nextInt();

                        if (datoNumerico == 0) {
                            continuarBorrado = false;
                            break;
                        }

                    } catch (InputMismatchException e) {
                        //e.printStackTrace();
                        leerNumeroTeclado.nextLine();
                    }
                } while (datoNumerico < 0 || datoNumerico > jugadores.size());

                if (!continuarBorrado) {
                    break;
                }

                jugadores.remove(datoNumerico - 1);

                do {
                    try {
                        System.out.print("¿Desea borrar otra ficha? (1.Sí 2.No): ");
                        datoNumerico = leerNumeroTeclado.nextInt();

                        if (datoNumerico == 2) {
                            continuarBorrado = false;
                            break;
                        }
                    } catch (InputMismatchException e) {
                        //e.printStackTrace();
                        leerNumeroTeclado.nextLine();
                    }
                } while (datoNumerico != 1);

            } else {
                System.out.println("El archivo está vacío");
                continuarBorrado = false;
                break;
            }
        } while (continuarBorrado);
    }

    static void mostrarRegistros() {
        boolean estaVacio = jugadores.isEmpty();

        if (estaVacio) {
            System.out.println("El archivo está vacío");
        } else {
            for (int i = 0; i < jugadores.size(); i++) {
                System.out.println((i + 1) + " - " + jugadores.get(i));
            }
        }
    }

    static void guardarSalir() {
        Utilidades.guardarArchivo(tipoArchivo, jugadores);
    }

    static void saltoLinea() {
        System.out.println();
    }

}
