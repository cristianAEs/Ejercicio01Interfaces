package conectores;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import modelos.Jugador;
import org.bson.Document;

import java.util.ArrayList;
import java.util.List;


public class ConectorMongoDB {
    private final String servidor;
    private final String puerto;
    //private final String baseDatos;
    //private final String cadenaConexion;
    //private final String usuario;
    //private final String clave;
    private final String uri;

    public ConectorMongoDB(String servidor, String puerto) {
        this.servidor = servidor;
        this.puerto = puerto;

        this.uri = String.format("mongodb://%s:%s", servidor, puerto);
    }
/*
use fichas; (switched to db fichas)
db.jugadores.updateMany( { urlFoto: "imagenes/vacio.jpg" }, { $set: { urlFoto: "/imagenes/vacio.jpg" } } );
 */
}
