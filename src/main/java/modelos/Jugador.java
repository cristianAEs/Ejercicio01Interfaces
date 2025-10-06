package modelos;


public class Jugador {

    private String nombre;
    private String apellidos;
    private String edad;
    private String posicion;
    private String club;
    private String dorsal;
    private String urlFoto;
    private int id;
    private String idMongo;


    public Jugador() {}

    public Jugador(String nombre, String apellidos, String edad, String posicion, String club, String dorsal) {
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.edad = edad;
        this.posicion = posicion;
        this.club = club;
        this.dorsal = dorsal;
        this.urlFoto = "/imagenes/vacio.jpg";
        this.id = -1;
        this.idMongo = "";
    }

    public Jugador(String nombre, String apellidos, String edad, String posicion, String club, String dorsal, String urlFoto) {
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.edad = edad;
        this.posicion = posicion;
        this.club = club;
        this.dorsal = dorsal;
        this.urlFoto = urlFoto;
        this.id = -1;
        this.idMongo = "";
    }

    public Jugador(String nombre, String apellidos, String edad, String posicion, String club, String dorsal, String urlFoto, int id) {
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.edad = edad;
        this.posicion = posicion;
        this.club = club;
        this.dorsal = dorsal;
        this.urlFoto = urlFoto;
        this.id = id;
        this.idMongo = "";
    }

    public Jugador(String nombre, String apellidos, String edad, String posicion, String club, String dorsal, String urlFoto, String idMongo) {
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.edad = edad;
        this.posicion = posicion;
        this.club = club;
        this.dorsal = dorsal;
        this.urlFoto = urlFoto;
        this.id = -1;
        this.idMongo = idMongo;
    }


    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getEdad() {
        return edad;
    }

    public void setEdad(String edad) {
        this.edad = edad;
    }

    public String getDorsal() { return dorsal; }

    public void setDorsal(String dorsal) { this.dorsal = dorsal; }

    public String getPosicion() {
        return posicion;
    }

    public void setPosicion(String posicion) {
        this.posicion = posicion;
    }

    public String getClub() {
        return club;
    }

    public void setClub(String club) {
        this.club = club;
    }

    public String getUrlFoto() {
        return urlFoto;
    }

    public void setUrlFoto(String urlFoto) {
        this.urlFoto = urlFoto;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getIdMongo() {
        return idMongo;
    }

    public void setIdMongo(String idMongo) {
        this.idMongo = idMongo;
    }

    public String toString() {
        //return nombre + "\n" + apellidos + "\n" + edad + "\n" + posicion + "\n" + club + "\n" + dorsal;
        return nombre + "," + apellidos + "," + edad + "," + posicion + "," + club + "," + dorsal + "," + urlFoto;

    }

    public String formatoCSV() {
        return nombre + "," + apellidos + "," + edad + "," + posicion + "," + club + "," + dorsal + "," + urlFoto;
    }


}
