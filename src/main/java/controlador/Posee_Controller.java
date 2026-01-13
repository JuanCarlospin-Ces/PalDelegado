package controlador;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import modelo.Contenido;
import modelo.Contenido_DAO;
import modelo.Usuario;
import modelo.Usuario_DAO;
import modelo.Posee;
import modelo.Posee_DAO;


public class Posee_Controller {
    
    private Posee_DAO poseeDAO;

    public Posee_Controller(){
        this.poseeDAO = new Posee_DAO();
    }

    public void asociarContenidoUsuario( int idUsuario, int idContenido ){

        poseeDAO.asociarContenidoUsuario( idUsuario, idContenido );

    }

}
