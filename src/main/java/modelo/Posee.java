package modelo;

public class Posee {
    int idUsuario;
    int idContenido;

    //Constructor de la clase
    public Posee(int idUsuario, int idContenido){
        this.idUsuario = idUsuario;
        this.idContenido = idContenido;
    }

    // -- GETS --

    public int getIdContenido() { 
        return idContenido; 
    }

    public int getidUsuario() { 
        return idUsuario; 
    }

    // -- SETS --

    public void setIdContenido(int idContenido) {
         this.idContenido = idContenido; 
    }

    public void setidUsuario(int idUsuario) {
         this.idUsuario = idUsuario; 
    }

    // Las dos siguientes funciones se parecen a una sobrecarga de cout en c++
    
    private String printPosee() {

        String contenidoStr = "ID Usuario: " + idUsuario + "\n" +
                              "ID Contenido: " + idContenido + "\n";
        return contenidoStr;
    
    }

    @Override
    public String toString() {
        return printPosee();    
    }
    
    // Fin de la "sobrecarga"
}
