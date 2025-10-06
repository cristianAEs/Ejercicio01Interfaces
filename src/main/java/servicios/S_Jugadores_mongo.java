package servicios;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Filters;
import com.mongodb.client.result.DeleteResult;

import conectores.InstanciaConexion;
import modelos.Jugador;
import org.bson.Document;
import org.bson.types.ObjectId;

import java.util.ArrayList;
import java.util.List;

import static com.mongodb.client.model.Filters.eq;

public class S_Jugadores_mongo {
    private final InstanciaConexion instancia = InstanciaConexion.getInstancia();

    // LEER COLECCIÓN
    public List<Jugador> getRegistros() {
        List<Jugador> listaJugadores = new ArrayList<>();

        try (MongoClient mongoClient = MongoClients.create(instancia.getCadenaConexion())) {
            MongoDatabase database = mongoClient.getDatabase("fichas");
            MongoCollection<Document> collection = database.getCollection("jugadores");

            for (Document documento : collection.find()) {
                Jugador jugador = new Jugador(
                        documento.get("nombre").toString(), documento.get("apellidos").toString(), documento.get("edad").toString(),
                        documento.get("posicion").toString(), documento.get("club").toString(), documento.get("dorsal").toString(),
                        documento.get("urlFoto").toString(), documento.get("_id").toString()
                );

                listaJugadores.add(jugador);
            }
        }

        return listaJugadores;
    }

    // INSERTAR DOCUMENTO
    public void insertarRegistro(Jugador jugador) {
        try (MongoClient mongoClient = MongoClients.create(instancia.getCadenaConexion())) {
            MongoDatabase database = mongoClient.getDatabase("fichas");
            MongoCollection<Document> collection = database.getCollection("jugadores");

            Document registro = new Document("nombre", jugador.getNombre())
                    .append("apellidos", jugador.getApellidos())
                    .append("edad", jugador.getEdad())
                    .append("posicion", jugador.getPosicion())
                    .append("club", jugador.getClub())
                    .append("dorsal", jugador.getDorsal())
                    .append("urlFoto", jugador.getUrlFoto())
                    .append("id", jugador.getId());

            collection.insertOne(registro);
            System.out.println("Documento insertado correctamente");
        }
    }

    // MODIFICAR DOCUMENTO
    public void modificarRegistro(Jugador jugador) {
        try (MongoClient mongoClient = MongoClients.create(instancia.getCadenaConexion())) {
            MongoDatabase database = mongoClient.getDatabase("fichas");
            MongoCollection<Document> collection = database.getCollection("jugadores");

            Document registro = new Document("nombre", jugador.getNombre())
                    .append("apellidos", jugador.getApellidos())
                    .append("edad", jugador.getEdad())
                    .append("posicion", jugador.getPosicion())
                    .append("club", jugador.getClub())
                    .append("dorsal", jugador.getDorsal())
                    .append("urlFoto", jugador.getUrlFoto())
                    .append("id", jugador.getId())
                    .append("_id", new ObjectId(jugador.getIdMongo()));

            collection.findOneAndReplace(Filters.eq("_id", new ObjectId(jugador.getIdMongo())), registro);
            System.out.println("Documento modificado correctamente");
        }
    }

    // ELIMINAR DOCUMENTO
    public void eliminarRegistro(String idjugador) {
        try (MongoClient mongoClient = MongoClients.create(instancia.getCadenaConexion())) {
            MongoDatabase database = mongoClient.getDatabase("fichas");
            MongoCollection<Document> collection = database.getCollection("jugadores");

            DeleteResult deleteResult = collection.deleteOne(eq("_id", new ObjectId(idjugador)));
            System.out.println("Registros borrados: " + deleteResult.getDeletedCount());
        }
    }

    /*
    private void realizarAccion(String accion) {
        try (MongoClient mongoClient = MongoClients.create(instancia.getCadenaConexion())) {
            MongoDatabase database = mongoClient.getDatabase("fichas");
            MongoCollection<Document> collection = database.getCollection("jugadores");

            switch (accion) {
                case "leer":
                case "insertar":
                case "modificar":
                case "eliminar":
            }
        }
    }
     */
}
