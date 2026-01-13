package modelo;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

// Imports necesarios para leer el fichero de propiedades
import static com.mongodb.client.model.Filters.eq;
import org.bson.Document;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;

public class ConnectionDB{
    
    String protocol = "mongodb://";
    private String host;
    private String port;
    private String dbName;
    private String user;
    private String password;

    MongoClient conexion= null;
    MongoDatabase database= null;


    public ConnectionDB(){ 
        
        Properties props = new Properties();

        this.host = host;
        this.port = port;
        this.dbName = dbName;
        this.user = user;
        this.password = password;

        
        try (FileInputStream propStream = new FileInputStream("dbMongo.properties")) {
            
            props.load(propStream);
            
            this.host = props.getProperty("host");
            this.port = props.getProperty("port");
            this.dbName = props.getProperty("dbname");
            this.user = props.getProperty("user");
            this.password = props.getProperty("passwd");
            

        } catch (IOException e) {
            e.printStackTrace();
            return; // Salimos si no hay configuración
        } 
        

        String connectionString = protocol + host + ":" + port + "/" + dbName ;
        // ESTABLECER CONEXIÓN

        conexion = MongoClients.create(connectionString);
        database = conexion.getDatabase(connectionString);
    }
    
    public MongoClient getConexion() {
        return conexion;
    }

    public void closeConnection() {
       
        conexion.close();
    
    }

}
