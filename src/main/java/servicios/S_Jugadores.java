package servicios;

import conectores.InstanciaConexion;
import modelos.Jugador;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class S_Jugadores {
    private Connection conn = null;
    private Statement stmt = null;
    private ResultSet rs = null;

    private ArrayList<String> nombresColumnas;
    private final InstanciaConexion instancia = InstanciaConexion.getInstancia();

    public ArrayList<String> getNombresColumnas() {
        return this.nombresColumnas;
    }

    // LEER TABLA
    public List<Jugador> getRegistros() {
        List<Jugador> registros = new ArrayList<>();

        try {
            String CONSULTA = "SELECT * FROM Jugadores";
            conn = DriverManager.getConnection(instancia.getCadenaConexion(), instancia.getUsuario(), instancia.getClave());
            stmt = conn.createStatement();
            rs = stmt.executeQuery(CONSULTA);
            nombresColumnas = new ArrayList<>();

            if (rs != null) {
                for (int i = 1; i <= rs.getMetaData().getColumnCount(); i++) {
                    nombresColumnas.add(rs.getMetaData().getColumnName(i));
                }
            }

            while (rs.next()) {
                int id = rs.getInt("idjugador");
                String nombre = rs.getString("nombre");
                String apellidos = rs.getString("apellidos");
                String edad = rs.getString("edad");
                String posicion = rs.getString("posicion");
                String club = rs.getString("club");
                String dorsal = rs.getString("dorsal");
                String urlFoto = rs.getString("urlFoto");

                registros.add(new Jugador(nombre, apellidos, edad, posicion, club, dorsal, urlFoto, id));
            }

        } catch (SQLException e) {
            System.out.println(e);

        } finally {
            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException e) { System.out.println(e); }

                rs = null;
            }

            if (stmt != null) {
                try {
                    stmt.close();
                } catch (SQLException e) { System.out.println(e); }

                stmt = null;
            }

            if (conn != null) {
                try {
                    conn.close();
                } catch (SQLException e) { System.out.println(e); }

                conn = null;
            }
        }

        if (!registros.isEmpty()) {
            return registros;

        } else {
            return null;
        }
    }

    // INSERTAR REGISTRO
    public void insertarRegistro(Jugador jugador) {
        try {
            String CONSULTA =
                    String.format("INSERT INTO jugadores (nombre, apellidos, edad, posicion, club, dorsal, urlFoto)" +
                                    " VALUES ('%s', '%s', '%s', '%s', '%s', '%s', '%s')",
                            jugador.getNombre(), jugador.getApellidos(), jugador.getEdad(), jugador.getPosicion(),
                            jugador.getClub(), jugador.getDorsal(), "/imagenes/vacio.jpg");

            conn = DriverManager.getConnection(instancia.getCadenaConexion(), instancia.getUsuario(), instancia.getClave());
            stmt = conn.createStatement();
            stmt.executeUpdate(CONSULTA);
            System.out.println("INSERCIÓN REALIZADA");

        } catch (SQLException e) {
            System.out.println(e);

        } finally {
            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException e) {
                    System.out.println(e);
                }

                rs = null;
            }

            if (stmt != null) {
                try {
                    stmt.close();
                } catch (SQLException e) {
                    System.out.println(e);
                }

                stmt = null;
            }

            if (conn != null) {
                try {
                    conn.close();
                } catch (SQLException e) {
                    System.out.println(e);
                }

                conn = null;
            }
        }
    }

    // MODIFICAR REGISTRO
    public void modificarRegistro(Jugador jugador) {
        try {
            String CONSULTA =
                    String.format("UPDATE jugadores " +
                                    "SET nombre = '%s', apellidos = '%s', edad = '%s', posicion = '%s', club = '%s', " +
                                    "dorsal = '%s', urlFoto = '%s'" +
                                    "WHERE idjugador = %d",
                            jugador.getNombre(), jugador.getApellidos(), jugador.getEdad(), jugador.getPosicion(),
                            jugador.getClub(), jugador.getDorsal(), jugador.getUrlFoto(), jugador.getId());

            conn = DriverManager.getConnection(instancia.getCadenaConexion(), instancia.getUsuario(), instancia.getClave());
            stmt = conn.createStatement();
            stmt.executeUpdate(CONSULTA);
            System.out.println("MODIFICACIÓN REALIZADA");

        } catch (SQLException e) {
            System.out.println(e);

        } finally {
            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException e) {
                    System.out.println(e);
                }

                rs = null;
            }

            if (stmt != null) {
                try {
                    stmt.close();
                } catch (SQLException e) {
                    System.out.println(e);
                }

                stmt = null;
            }

            if (conn != null) {
                try {
                    conn.close();
                } catch (SQLException e) {
                    System.out.println(e);
                }

                conn = null;
            }
        }
    }

    // ELIMINAR REGISTRO
    public void eliminarRegistro(int idjugador) {
        try {
            String CONSULTA = String.format("DELETE FROM jugadores WHERE idjugador=%d", idjugador);
            conn = DriverManager.getConnection(instancia.getCadenaConexion(), instancia.getUsuario(), instancia.getClave());
            stmt = conn.createStatement();
            stmt.executeUpdate(CONSULTA);
            System.out.println("REGISTRO ELIMINADO");

        } catch (SQLException e) {
            System.out.println(e);

        } finally {
            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException e) {
                    System.out.println(e);
                }

                rs = null;
            }

            if (stmt != null) {
                try {
                    stmt.close();
                } catch (SQLException e) {
                    System.out.println(e);
                }

                stmt = null;
            }

            if (conn != null) {
                try {
                    conn.close();
                } catch (SQLException e) {
                    System.out.println(e);
                }

                conn = null;
            }
        }
    }
}
