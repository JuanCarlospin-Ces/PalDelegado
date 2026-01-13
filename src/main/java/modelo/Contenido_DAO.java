package modelo;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class Contenido_DAO {

     //CONEXIÓN A LA BASE DE DATOS
    //Creo una variable que mantenga la conexión a la base de datos, para que asi se pueda
    //manejar la misma entre diferentes metodos. 
    // El atributo es privado porque nadie deberia ser capaz de tocar la conexión fuera el controlador
    
    private ConnectionDB conexionDB;

    /**
     * @brief Constructor del DAO.
     */
    public Contenido_DAO() { }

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

    /**
     * @brief Función que inserta datos en la tabla Contenido de la base de datos
     * @pre La conexión debe estar establecida y el objeto Contenido válido.
     * @post Se inserta una nueva fila en la base de datos.
     * @param c Objeto contenido con la información a insertar
     */
    public void insertarDatos(Contenido c) {
        
        conectarBD();

        String sentenciaSql = "INSERT INTO cristo_media.Contenido (idContenido, nombreContenido, rutaContenido, tamanio) VALUES (?, ?, ?, ?)";
        PreparedStatement sentencia = null;

        try {
            sentencia = this.conexionDB.getConexion().prepareStatement(sentenciaSql);

            sentencia.setInt(1, c.getIdContenido()); 
            sentencia.setString(2, c.getNombreContenido());
            sentencia.setString(3, c.getRutaContenido());
            sentencia.setLong(4, c.getTamanio()); 

            sentencia.executeUpdate();
            System.out.println("Contenido insertado correctamente."); 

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

    /**
     * @brief Función que modifica datos existentes en la tabla Contenido
     * @pre El ID del contenido debe existir.
     * @post Se actualiza el registro y se cierra la conexión.
     * @param c Objeto Contenido con los datos actualizados.
     */
    public void modificarDatos(Contenido c) {
        
        conectarBD(); 

        String sentenciaSql = "UPDATE cristo_media.Contenido SET nombreContenido = ?, rutaContenido = ?, tamanio = ? WHERE idContenido = ?";
        PreparedStatement sentencia = null;

        try {
            sentencia = this.conexionDB.getConexion().prepareStatement(sentenciaSql);

            sentencia.setString(1, c.getNombreContenido());
            sentencia.setString(2, c.getRutaContenido());
            sentencia.setLong(3, c.getTamanio());
            sentencia.setInt(4, c.getIdContenido());

            sentencia.executeUpdate();
            System.out.println("Contenido actualizado correctamente.");

        } catch (SQLException sqle) {
            sqle.printStackTrace();
        } finally {
            
            if (sentencia != null) {
                try {
                    sentencia.close();
                } catch (SQLException sqle) {
                    sqle.printStackTrace();
                }
            }
            if (conexionDB != null) {
                conexionDB.closeConnection();
            }
        }

        finalizarConexionBD();
    }

    /**
     * @brief Función que elimina un registro de la tabla Contenido
     * @param id_contenido ID del contenido a eliminar
     */
    public void borrarDatos(int id_contenido) {
        
        conectarBD(); 

        String sentenciaSql = "DELETE FROM cristo_media.Contenido WHERE idContenido = ?";
        PreparedStatement sentencia = null;

        try {
            sentencia = this.conexionDB.getConexion().prepareStatement(sentenciaSql);
            sentencia.setInt(1, id_contenido);
            
            sentencia.executeUpdate();
            System.out.println("Contenido eliminado correctamente.");

        } catch (SQLException sqle) {
            sqle.printStackTrace();
        } finally {
           
            if (sentencia != null) {
                try {
                    sentencia.close();
                } catch (SQLException sqle) {
                    sqle.printStackTrace();
                }
            }
            if (conexionDB != null) {
                conexionDB.closeConnection();
            }
        }
        
        finalizarConexionBD();
    }

    /**
     * @brief Función que consulta todos los registros de la base de datos
     * @return ArrayList con los objetos Contenido encontrados
     */
    public ArrayList<Contenido> consultarDB() {
        
        conectarBD(); 

        String sentenciaSql = "SELECT * FROM cristo_media.Contenido";
        PreparedStatement sentencia = null;
        ResultSet resultado = null;
        ArrayList<Contenido> lista = new ArrayList<>();

        try {
            sentencia = this.conexionDB.getConexion().prepareStatement(sentenciaSql);
            resultado = sentencia.executeQuery();
            
            while (resultado.next()) {
                Contenido c = new Contenido(
                    resultado.getInt("idContenido"),
                    resultado.getString("nombreContenido"),
                    resultado.getString("rutaContenido"),
                    resultado.getLong("tamanio")
                );
                lista.add(c);
            }

        } catch (SQLException sqle) {
            sqle.printStackTrace();
        } finally {
            // 2. Cerramos Statement, ResultSet y Conexión
            try {
                if (sentencia != null) sentencia.close();
                if (resultado != null) resultado.close();
            } catch (SQLException sqle) {
                sqle.printStackTrace();
            }
            if (conexionDB != null) {
                conexionDB.closeConnection();
            }
        }
        finalizarConexionBD();
        
        return lista;
    }
}