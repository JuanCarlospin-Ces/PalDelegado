package vista.terminal;

import java.util.Scanner;
import java.sql.Date;
import java.time.LocalDate;

import controlador.Contenido_Controller;
import controlador.Usuario_Controller;
import controlador.Posee_Controller;


public class Terminal {
    
    //Scanner para la selección del switch-
    private static Scanner scanner = new Scanner(System.in);

    /**
     * @brief Muestra el menú y gestiona la interacción con el usuario.
     * @param control Controlador ya instanciado.
     */
    public static void imprimirMenuContenidos(Contenido_Controller control) {

        int opcion = 0;

        while (opcion != -1) {
            
            System.out.println("\n---------------- MENU CONTENIDOS ----------------");
            System.out.println("1 - Listar contenidos (Read)");
            System.out.println("2 - Crear nuevo contenido (Create)");
            System.out.println("3 - Modificar contenido (Update)");
            System.out.println("4 - Eliminar contenido (Delete)");
            System.out.println("-1 - Salir");
            System.out.print("Seleccione una opción: ");

            opcion = scanner.nextInt();
            
            
            //Limpieza de buffer
            scanner.nextLine(); 

            switch (opcion) {
                case 1: // Listar
                    System.out.print("--- LISTADO DE CONTENIDO --- \n");
                    control.imprimirListaContenidos();
                    break;

                case 2: // Crear
                    System.out.println("\n--- CREAR CONTENIDO ---");
                    System.out.print("Introduce ID (int): ");
                    int idNuevo = scanner.nextInt();
                    scanner.nextLine(); // Limpiar buffer tras numero

                    System.out.print("Introduce Nombre: ");
                    String nombreNuevo = scanner.nextLine();

                    System.out.print("Introduce Ruta: ");
                    String rutaNuevo = scanner.nextLine();

                    System.out.print("Introduce Tamaño (bytes): ");
                    long tamNuevo = scanner.nextLong();
                    
                    control.insertarDatos(idNuevo, nombreNuevo, rutaNuevo, tamNuevo);
                    break;

                case 3: // Modificar
                    System.out.println("\n--- MODIFICAR CONTENIDO ---");
                    System.out.print("Introduce el ID del contenido a modificar: ");
                    int idMod = scanner.nextInt();
                    scanner.nextLine(); // Limpiar buffer

                    System.out.print("Nuevo Nombre: ");
                    String nombreMod = scanner.nextLine();

                    System.out.print("Nueva Ruta: ");
                    String rutaMod = scanner.nextLine();

                    System.out.print("Nuevo Tamaño: ");
                    long tamMod = scanner.nextLong();

                    control.modificarDatos(idMod, nombreMod, rutaMod, tamMod);
                    break;

                case 4: // Eliminar
                    System.out.println("\n--- ELIMINAR CONTENIDO ---");
                    System.out.print("Introduce el ID a eliminar: ");
                    int idDel = scanner.nextInt();
                    control.borrarDatos(idDel);
                    break;
                                    
                case -1:
                    System.out.println("Volviendo al menú principal...");
                    break;

                default:
                    System.out.println("Opción no válida. Inténtelo de nuevo.");
            }
        }
    }

    /**
     * @brief Menú específico para la entidad USUARIO
     */
    public static void imprimirMenuUsuarios(Usuario_Controller control) {
        int opcion = 0;

        while (opcion != -1) {
            System.out.println("\n---------------- MENU USUARIOS ----------------");
            System.out.println("1 - Listar usuarios");
            System.out.println("2 - Crear nuevo usuario");
            System.out.println("3 - Modificar usuario");
            System.out.println("4 - Eliminar usuario");

            System.out.println("-1 - VOLVER A MENU PRINCIPAL");
            System.out.print("Opción: ");

            opcion = scanner.nextInt();
            scanner.nextLine(); // Limpiar buffer

            switch (opcion) {
                case 1:
                    System.out.println("--- LISTADO DE USUARIOS ---");
                    control.imprimirListaUsuarios();
                    break;
                case 2:
                    System.out.println("\n--- CREAR USUARIO ---");
                    System.out.print("ID (int): "); int id = scanner.nextInt(); scanner.nextLine();
                    System.out.print("Estado (activado/desactivado): "); String est = scanner.nextLine();
                    System.out.print("Nombre: "); String nom = scanner.nextLine();
                    System.out.print("Email: "); String mail = scanner.nextLine();
                    System.out.print("Contraseña: "); String pass = scanner.nextLine();
                    System.out.print("Espacio (long): "); long esp = scanner.nextLong(); scanner.nextLine();
                    System.out.print("Ruta Usuario: "); String rut = scanner.nextLine();

                    control.insertarUsuario(id, est, nom, mail, pass, esp, rut);
                    break;
                case 3:
                    System.out.println("\n--- MODIFICAR USUARIO ---");
                    System.out.print("ID a modificar: "); int idMod = scanner.nextInt(); scanner.nextLine();
                    System.out.print("Nuevo Estado: "); String estMod = scanner.nextLine();
                    System.out.print("Nuevo Nombre: "); String nomMod = scanner.nextLine();
                    System.out.print("Nuevo Email: "); String mailMod = scanner.nextLine();
                    System.out.print("Nueva Contraseña: "); String passMod = scanner.nextLine();
                    System.out.print("Nuevo Espacio: "); long espMod = scanner.nextLong(); scanner.nextLine();
                    System.out.print("Nueva Ruta: "); String rutMod = scanner.nextLine();

                    control.modificarUsuario(idMod, estMod, nomMod, mailMod, passMod, espMod, rutMod);
                    break;
                case 4:
                    System.out.println("\n--- ELIMINAR USUARIO ---");
                    System.out.print("ID a eliminar: "); int idDel = scanner.nextInt();
                    control.borrarUsuario(idDel);
                    break;
                case -1:
                    System.out.println("Volviendo al menú principal...");
                    break;
                default:
                    System.out.println("Opción incorrecta.");
            }
        }
    }
    
    public static void imprimirAsociacionContenidoUser(Posee_Controller control){
        
        System.out.print("ID del usuario: "); int idU = scanner.nextInt(); scanner.nextLine();
        System.out.print("ID del contenido a asociar: "); int idC = scanner.nextInt(); scanner.nextLine();
        
        control.asociarContenidoUsuario( idU, idC );

    }

    /* ***********************************************************************************************
    ****************************************   MAIN  *************************************************
    *********************************************************************************************** */
    public static void main(String[] args) {

        
        //Creación del objeto controlador de CONTENIDO
        Contenido_Controller contenidos = new Contenido_Controller();
        Usuario_Controller usuarios = new Usuario_Controller();
        Posee_Controller asociar = new Posee_Controller();

        System.out.println("Bienvenido al terminal de la aplicación del CRISTO MEDIA.");

        int opcionPrincipal = 0;

        while (opcionPrincipal != -1) {
            System.out.println("\n#################################################");
            System.out.println("######   SELECCIÓN DE ENTIDAD ######");
            System.out.println("#################################################");
            System.out.println("1 - GESTIONAR CONTENIDOS");
            System.out.println("2 - GESTIONAR USUARIOS");
            System.out.println("\n3 - ASOCIAR CONTENIDO A USUARIO");
            System.out.println("\n-1 - Salir de la aplicación");
            System.out.print("Seleccione una opción: ");

            opcionPrincipal = scanner.nextInt();
            scanner.nextLine(); // Limpiar buffer

            switch (opcionPrincipal) {
                case 1:
                    // Entramos al sub-bucle de contenidos
                    imprimirMenuContenidos(contenidos);
                    break;
                case 2:
                    // Entramos al sub-bucle de usuarios
                    imprimirMenuUsuarios(usuarios);
                    break;
                case 3:
                    imprimirAsociacionContenidoUser(asociar);
                    break;
                case -1:
                    System.out.println("Cerrando aplicación... ¡Hasta luego!");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        }
        
        scanner.close();
    }

    
}
    