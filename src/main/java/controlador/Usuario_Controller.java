package controlador;

import java.lang.reflect.Array;
import java.util.ArrayList;

import modelo.Usuario;
import modelo.Usuario_DAO;

import modelo.Contenido;
import modelo.Contenido_DAO;

public class Usuario_Controller {

    private Usuario_DAO usuarioDAO;

    // Array de usuarios
    ArrayList<Usuario> listaUsuarios;

    public Usuario_Controller() {
        this.usuarioDAO = new Usuario_DAO();
    }
    
    /**
     * @brief Recibe los datos de la vista, crea el objeto Usuario y lo manda al DAO.
     * @param id ID del usuario
     * @param estado Estado ('activado' o 'desactivado')
     * @param nombre Nombre de usuario
     * @param correo Correo electrónico
     * @param pass Contraseña
     * @param espacio Espacio disponible (bytes)
     * @param ruta Ruta del directorio del usuario
     */
    public void insertarUsuario(int id, String estado, String nombre, String correo, String pass, long espacio, String ruta) {
        
        Usuario nuevoUsuario = new Usuario(id, estado, nombre, correo, pass, espacio, ruta);
        
        usuarioDAO.insertarDatos(nuevoUsuario);
    }

    /**
     * @brief Modifica un usuario existente.
     */
    public void modificarUsuario(int id, String estado, String nombre, String correo, String pass, long espacio, String ruta) {
        Usuario usuarioModificado = new Usuario(id, estado, nombre, correo, pass, espacio, ruta);
        usuarioDAO.modificarDatos(usuarioModificado);
    }

    /**
     * @brief Elimina un usuario por su ID.
     */
    public void borrarUsuario(int id) {
        usuarioDAO.borrarDatos(id);
    }

    /**
     * @brief Obtiene la lista del DAO e imprime los resultados en pantalla.
     */
    public void imprimirListaUsuarios() {
        listaUsuarios = usuarioDAO.consultarDB();
        
        System.out.println("Lista de usuarios registrados:");

        for (int i = 0; i < listaUsuarios.size(); i++) {
            Usuario u = listaUsuarios.get(i);
            System.out.println(u.toString());
        }
    }
    
}