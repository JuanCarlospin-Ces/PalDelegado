package modelo;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class Usuario_DAO {

    // CONEXIÓN A LA BASE DE DATOS
    private ConnectionDB conexionDB;

    /**
     * @brief Constructor del DAO.
     */
    public Usuario_DAO() { }

    /**
     * @brief Método para establecer la conexión.
     */
    private void conectarBD() {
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
     * @brief Función que inserta datos en la tabla Usuario de la base de datos
     * @pre La conexión debe estar establecida y el objeto Usuario válido.
     * @post Se inserta una nueva fila en la base de datos.
     * @param u Objeto Usuario con la información a insertar
     */
    public void insertarDatos(Usuario u) {
        
        conectarBD(); 

        String sentenciaSql = "INSERT INTO cristo_media.Usuario (idUsuario, estado, nombreUsuario, correoElectronico, contrasenia, espacioDisponible, rutaUsuario) VALUES (?, ?::cristo_media.estado_usuario, ?, ?, ?, ?, ?)";
        PreparedStatement sentencia = null;

        try {
            sentencia = this.conexionDB.getConexion().prepareStatement(sentenciaSql);

            sentencia.setInt(1, u.getIdUsuario()); 
            sentencia.setString(2, u.getEstado()); // Debe ser 'activado' o 'desactivado'
            sentencia.setString(3, u.getNombreUsuario());
            sentencia.setString(4, u.getCorreoElectronico());
            sentencia.setString(5, u.getContrasenia());
            sentencia.setLong(6, u.getEspacioDisponible());
            sentencia.setString(7, u.getRutaUsuario());

            sentencia.executeUpdate();
            //System.out.println("Usuario insertado correctamente.");

        } catch (SQLException sqle) {
            sqle.printStackTrace();
        } finally {
            // Cierro Statement y Conexión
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
     * @brief Función que modifica datos existentes en la tabla Usuario
     * @pre El ID del usuario debe existir.
     * @post Se actualiza el registro y se cierra la conexión.
     * @param u Objeto Usuario con los datos actualizados.
     */
    public void modificarDatos(Usuario u) {
        
        conectarBD(); 

        String sentenciaSql = "UPDATE cristo_media.Usuario SET estado = ?::estado_usuario, nombreUsuario = ?, correoElectronico = ?, contrasenia = ?, espacioDisponible = ?, rutaUsuario = ? WHERE idUsuario = ?";
        PreparedStatement sentencia = null;

        try {
            sentencia = this.conexionDB.getConexion().prepareStatement(sentenciaSql);

            sentencia.setString(1, u.getEstado());
            sentencia.setString(2, u.getNombreUsuario());
            sentencia.setString(3, u.getCorreoElectronico());
            sentencia.setString(4, u.getContrasenia());
            sentencia.setLong(5, u.getEspacioDisponible());
            sentencia.setString(6, u.getRutaUsuario());
            sentencia.setInt(7, u.getIdUsuario()); // ID para el WHERE

            sentencia.executeUpdate();
            System.out.println("Usuario actualizado correctamente.");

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
     * @brief Función que elimina un registro de la tabla Usuario
     * @param id_usuario ID del usuario a eliminar
     */
    public void borrarDatos(int id_usuario) {
        
        conectarBD(); 

        String sentenciaSql = "DELETE FROM cristo_media.Usuario WHERE idUsuario = ?";
        PreparedStatement sentencia = null;

        try {
            sentencia = this.conexionDB.getConexion().prepareStatement(sentenciaSql);
            sentencia.setInt(1, id_usuario);
            
            sentencia.executeUpdate();
            System.out.println("Usuario eliminado correctamente.");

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
     * @return ArrayList con los objetos Usuario encontrados
     */
    public ArrayList<Usuario> consultarDB() {
        
        conectarBD(); 

        String sentenciaSql = "SELECT * FROM cristo_media.Usuario";
        PreparedStatement sentencia = null;
        ResultSet resultado = null;
        ArrayList<Usuario> lista = new ArrayList<>();

        try {
            sentencia = this.conexionDB.getConexion().prepareStatement(sentenciaSql);
            resultado = sentencia.executeQuery();
            
            while (resultado.next()) {
                Usuario u = new Usuario(
                    resultado.getInt("idUsuario"),
                    resultado.getString("estado"),
                    resultado.getString("nombreUsuario"),
                    resultado.getString("correoElectronico"),
                    resultado.getString("contrasenia"),
                    resultado.getLong("espacioDisponible"),
                    resultado.getString("rutaUsuario")
                );
                lista.add(u);
            }

        } catch (SQLException sqle) {
            sqle.printStackTrace();
        } finally {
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