package conectores;

import java.sql.*;

public class ConectorMySQL {
    private final String servidor;
    private final String puerto;
    private final String baseDatos;
    private final String cadenaConexion;
    private final String usuario;
    private final String clave;

    private Connection conn = null;
    private Statement stmt = null;
    private ResultSet rs = null;


    public ConectorMySQL(String nombreServidor, String puerto, String nombreBaseDatos, String usuario, String clave) {
        if (nombreServidor.equals("localhost")) {
            this.servidor = "127.0.0.1";
        } else {
            this.servidor = nombreServidor;
        }

        this.puerto = puerto;
        this.baseDatos = nombreBaseDatos;
        this.usuario = usuario;
        this.clave = clave;
        this.cadenaConexion = String.format("jdbc:mysql://%s:%s/%s", nombreServidor, puerto, nombreBaseDatos);
    }

    public void establecerConexion() {
        String conexionSatisfactoria = String.format(
            """
                Conexión MySQL realizada satisfactoriamente:
            
                Host: %s
                Puerto: %s
                Esquema: %s
                Usuario: %s
            """,
            this.servidor, this.puerto, this.baseDatos, this.usuario
        );

        try {
            conn = DriverManager.getConnection(cadenaConexion, usuario, clave);
            //System.out.println(conexionSatisfactoria);

        } catch (SQLException e) {
            System.out.println(e);

        } finally {
            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException e) {
                    System.out.println(e);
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

}
