package conectores;


public class InstanciaConexion {

    private static final InstanciaConexion instancia = new InstanciaConexion();

    private String host;
    private String puerto;
    private String esquema;
    private String usuario;
    private String clave;
    private String tipoBD;


    private InstanciaConexion() {}


    public String getHost() {
        return host;
    }

    public String getPuerto() {
        return puerto;
    }

    public String getEsquema() {
        return esquema;
    }

    public String getUsuario() {
        return usuario;
    }

    public String getClave() {
        return clave;
    }

    public String getTipoBD() {
        return tipoBD;
    }

    public static InstanciaConexion getInstancia() {
        return instancia;
    }

    public String[] getDatosConexion() {
        return new String[] {host, puerto, esquema, usuario, clave};
    }

    public String getCadenaConexion() {
        if (tipoBD.equals("mysql")) {
            return String.format("jdbc:mysql://%s:%s/%s", host, puerto, esquema);
        }
        if (tipoBD.equals("mongoDB")) {
            return String.format("mongodb://%s:%s", host, puerto);
            // prueba con Atlas
            //return "mongodb+srv://root:root@cluster0.m6rrr28.mongodb.net/";
        }

        return "CADENA VACÍA";
    }

    public void setHost(String host) {
        this.host = host;
    }

    public void setPuerto(String puerto) {
        this.puerto = puerto;
    }

    public void setEsquema(String esquema) {
        this.esquema = esquema;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public void setClave(String clave) {
        this.clave = clave;
    }

    public void setTipoBD(String tipoBD) {
        this.tipoBD = tipoBD;
    }

    public void limpiarAtributos() {
        setHost("");
        setPuerto("");
        setEsquema("");
        setUsuario("");
        setClave("");
        setTipoBD("");
    }

}
