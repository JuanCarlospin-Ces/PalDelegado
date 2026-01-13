package controlador;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import modelo.Contenido;
import modelo.Contenido_DAO;
import modelo.Usuario;
import modelo.Usuario_DAO;

public class Contenido_Controller {

    private Contenido_DAO contenidoDAO;

    // Array de contenido
    ArrayList<Contenido> listaContenidos;

    public Contenido_Controller() {
        this.contenidoDAO = new Contenido_DAO();
    }
    
    /**
     * @brief Recibe los datos de la vista, crea el objeto y lo manda al DAO.
     * @param id ID del contenido (int)
     * @param nombre Nombre del contenido
     * @param ruta Ruta del archivo
     * @param tamanio Tamaño en bytes (long)
     */
    public void insertarDatos(int id, String nombre, String ruta, long tamanio) {
        // Creo el objeto con los datos
        Contenido nuevoContenido = new Contenido(id, nombre, ruta, tamanio);
        
        // Guardo los objetos
        contenidoDAO.insertarDatos(nuevoContenido);
    }

    /**
     * @brief Modifica un contenido existente.
     * @param id ID del contenido a modificar
     * @param nombre Nuevo nombre
     * @param ruta Nueva ruta
     * @param tamanio Nuevo tamaño
     */
    public void modificarDatos(int id, String nombre, String ruta, long tamanio) {

        Contenido contenidoModificado = new Contenido(id, nombre, ruta, tamanio);
        contenidoDAO.modificarDatos(contenidoModificado);
    
    }

    /**
     * @brief Elimina un contenido por su ID.
     * @param id ID del contenido a borrar
     */
    public void borrarDatos(int id) {

        contenidoDAO.borrarDatos(id);

    }

    /**
     * @brief Obtiene la lista del DAO e imprime los resultados en pantalla.
     */
        public void imprimirListaContenidos() {

        listaContenidos = contenidoDAO.consultarDB();
        
        System.out.println("Lista de contenidos disponibles:");

            for (int i = 0; i < listaContenidos.size(); i++) {
                Contenido c = listaContenidos.get(i); 
                System.out.println(c);
            }
        
    }


}