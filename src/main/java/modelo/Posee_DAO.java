package modelo;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class Posee_DAO {

     //CONEXIÓN A LA BASE DE DATOS
    //Creo una variable que mantenga la conexión a la base de datos, para que asi se pueda
    //manejar la misma entre diferentes metodos. 
    // El atributo es privado porque nadie deberia ser capaz de tocar la conexión fuera el controlador
    
    private ConnectionDB conexionDB;

    /**
     * @brief Constructor del DAO.
     */
    public Posee_DAO() { }

    /**
     * @brief Método auxiliar para establecer la conexión antes de cada operación.
     */
    private void conectarBD() {
        // Ajusta las credenciales si han cambiado
        this.conexionDB = new ConnectionDB();
    }
    
    /*
    @brief Función que finaliza la conexión con nuestra base de datos 
    @pre Debe existir la base de datos del objeto
    @post Se cierra la conexion
    */
    public void finalizarConexionBD (){

        this.conexionDB.closeConnection();

    }

    public void asociarContenidoUsuario(int idU, int idC){

        conectarBD();

        String sentenciaSql = "INSERT INTO cristo_media.poseer (idContenido, idUsuario) VALUES (?, ?)";
        PreparedStatement sentencia = null;

        try {
            sentencia = this.conexionDB.getConexion().prepareStatement(sentenciaSql);

            sentencia.setInt(1, idC ); 
            sentencia.setInt(2, idU );
             
            sentencia.executeUpdate();
            System.out.println("Contenido Asociado correctamente."); 

        } catch (SQLException sqle) {
            sqle.printStackTrace();
        } finally {
            if (sentencia != null)
                try {
                    sentencia.close();
                } catch (SQLException sqle) {
                    sqle.printStackTrace();
                }
        }

        finalizarConexionBD();
    }
    
}
