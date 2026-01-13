package modelo;

public class Contenido {

    private int idContenido; 
    private String nombreContenido;
    private String rutaContenido;
    private long tamanio; // Para coincidir con BIGINT

    // Constructor 
    public Contenido(int idContenido, String nombreContenido, String rutaContenido, long tamanio) {
        this.idContenido = idContenido;
        this.nombreContenido = nombreContenido;
        this.rutaContenido = rutaContenido;
        this.tamanio = tamanio;
    }

    // -- GETS --
    public int getIdContenido() { 
        return idContenido; 
    }
    public String getNombreContenido() { 
        return nombreContenido; 
    }

    public String getRutaContenido() {
         return rutaContenido; 
    }

    public long getTamanio() { 
        return tamanio; 
    }

    // -- SETS --
    public void setIdContenido(int idContenido) {
         this.idContenido = idContenido; 
    }

    public void setNombreContenido(String nombreContenido) { 
        this.nombreContenido = nombreContenido; 
    }
    
    public void setRutaContenido(String rutaContenido) { 
        this.rutaContenido = rutaContenido; 
    }

    public void setTamanio(long tamanio) { 
        this.tamanio = tamanio; 
    }
    
    // Las dos siguientes funciones se parecen a una sobrecarga de cout en c++
    
    private String printContenido() {
        String contenidoStr = "ID Contenido: " + idContenido + "\n" +
                              "Título: " + nombreContenido + "\n" +
                              "Ruta de Acceso: " + rutaContenido + "\n" +
                              "Tamaño: " + tamanio + "\n";
        return contenidoStr;
    }

    @Override
    public String toString() {
        return printContenido();    
    }
    
    // Fin de la "sobrecarga"
}
