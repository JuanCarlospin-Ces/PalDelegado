package modelo;

public class Usuario {

    private int idUsuario;
    private String estado; // Mapeo del ENUM 'estado_usuario' (activado/desactivado)
    private String nombreUsuario;
    private String correoElectronico;
    private String contrasenia;
    private long espacioDisponible; // BIGINT en SQL -> long en Java
    private String rutaUsuario;

    // Constructor
    public Usuario(int idUsuario, String estado, String nombreUsuario, String correoElectronico, String contrasenia, long espacioDisponible, String rutaUsuario) {
        this.idUsuario = idUsuario;
        this.estado = estado;
        this.nombreUsuario = nombreUsuario;
        this.correoElectronico = correoElectronico;
        this.contrasenia = contrasenia;
        this.espacioDisponible = espacioDisponible;
        this.rutaUsuario = rutaUsuario;
    }

    // -- GETS --
    public int getIdUsuario() {
        return idUsuario;
    }

    public String getEstado() {
        return estado;
    }

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public String getCorreoElectronico() {
        return correoElectronico;
    }

    public String getContrasenia() {
        return contrasenia;
    }

    public long getEspacioDisponible() {
        return espacioDisponible;
    }

    public String getRutaUsuario() {
        return rutaUsuario;
    }

    // -- SETS --
    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public void setNombreUsuario(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }

    public void setCorreoElectronico(String correoElectronico) {
        this.correoElectronico = correoElectronico;
    }

    public void setContrasenia(String contrasenia) {
        this.contrasenia = contrasenia;
    }

    public void setEspacioDisponible(long espacioDisponible) {
        this.espacioDisponible = espacioDisponible;
    }

    public void setRutaUsuario(String rutaUsuario) {
        this.rutaUsuario = rutaUsuario;
    }

    // Sobrecarga de la impresión en pantalla, como en Contenido

    private String printUsuario() {
        String usuarioStr = "ID Usuario: " + idUsuario + "\n" +
                            "Estado: " + estado + "\n" +
                            "Nombre: " + nombreUsuario + "\n" +
                            "Correo: " + correoElectronico + "\n" +
                            "Espacio Disp: " + espacioDisponible + " bytes\n" +
                            "Ruta: " + rutaUsuario + "\n";
        return usuarioStr;
    }

    @Override
    public String toString() {
        return printUsuario();
    }
}