// Crear y usar la base de datos

// use cristo_media;

// Sentencia para la ejecucion en terminal:

// load("C:/Users/juanc/Desktop/2DAM/Acceso a datos/MangoDB/createdb.js")
// RECORDAR INVERTIR LAS BARRAS, COMO EN UNIX

// Limpiar colecciones si existen (Equivalente a DROP TABLE)
db.usuarios.drop();
db.contenidos.drop();
db.poseer.drop();
db.valora.drop();

// ---------------------------------------------------
// INSERCIONES EN 'contenidos'
// ---------------------------------------------------
db.contenidos.insertMany([
  { "_id": 1, "nombreContenido": "Eso_que_tu_me_das.mp3", "rutaContenido": "/user/musica", "tamanio": NumberLong(40) },
  { "_id": 2, "nombreContenido": "Notas.txt", "rutaContenido": "/user", "tamanio": NumberLong(5) },
  { "_id": 3, "nombreContenido": "Pablo G", "rutaContenido": "c/Asa", "tamanio": NumberLong(1024) },
  { "_id": 10, "nombreContenido": "StarWars", "rutaContenido": "/media/starwars/", "tamanio": NumberLong(261) },
  { "_id": 4, "nombreContenido": "contenidoLLuc", "rutaContenido": "rutaContenidoLluc", "tamanio": NumberLong(11) },
  { "_id": 304, "nombreContenido": "Readme", "rutaContenido": "/user/carpeta", "tamanio": NumberLong(3333) },
  { "_id": 65, "nombreContenido": "FinalFantasyVII(CD1).iso", "rutaContenido": "/home/juanca", "tamanio": NumberLong(12345) },
  { "_id": 14, "nombreContenido": "contenidolluc2", "rutaContenido": "rutacontenidolluc2", "tamanio": NumberLong(11) },
  { "_id": 15, "nombreContenido": "contenidolluc3", "rutaContenido": "rutalluc3", "tamanio": NumberLong(11) },
  { "_id": 11, "nombreContenido": "Pulp Fiction", "rutaContenido": "/media/pulpfiction/", "tamanio": NumberLong(694) },
  { "_id": 2222, "nombreContenido": "Will Hunting", "rutaContenido": "/user", "tamanio": NumberLong(456) },
  { "_id": 12, "nombreContenido": "TRON", "rutaContenido": "/media/tron/", "tamanio": NumberLong(251) },
  { "_id": 9878, "nombreContenido": "El efecto mariposa", "rutaContenido": "/user", "tamanio": NumberLong(999) },
  { "_id": 77, "nombreContenido": "salsa_rosa.mp3", "rutaContenido": "/user/musica", "tamanio": NumberLong(30) },
  { "_id": 50, "nombreContenido": "meme_movie.mp4", "rutaContenido": "/user/peliculas", "tamanio": NumberLong(500) },
  { "_id": 30, "nombreContenido": "poseer.txt", "rutaContenido": "a/a", "tamanio": NumberLong(10) }
]);

// ---------------------------------------------------
// INSERCIONES EN 'usuarios'
// ---------------------------------------------------
db.usuarios.insertMany([
  { "_id": 0, "estado": "activado", "nombreUsuario": "Carlos", "correoElectronico": "carlosgue.2024.alumn@cescristorey.com", "contrasenia": "12343", "espacioDisponible": null, "rutaUsuario": null },
  { "_id": 24, "estado": "activado", "nombreUsuario": "Sergie", "correoElectronico": "sergiocon.alumn@cescristorey.com", "contrasenia": "josegras", "espacioDisponible": NumberLong(60), "rutaUsuario": "/media/sergie" },
  { "_id": 73, "estado": "activado", "nombreUsuario": "PabloGut", "correoElectronico": "pablogut@gmail.com", "contrasenia": "Asa", "espacioDisponible": NumberLong(1000), "rutaUsuario": "c/users" },
  { "_id": 304, "estado": "activado", "nombreUsuario": "Gonzalo", "correoElectronico": "gonzalobou.2023.alumn@cescritorey.com", "contrasenia": "161005bg", "espacioDisponible": NumberLong(321), "rutaUsuario": "/desktop" },
  { "_id": 12, "estado": "activado", "nombreUsuario": "lluc", "correoElectronico": "lluc@gmail.com", "contrasenia": "lluc", "espacioDisponible": NumberLong(11), "rutaUsuario": "rutalluc" },
  { "_id": 1, "estado": "activado", "nombreUsuario": "Solana", "correoElectronico": "pablosol.2024.alumn@cescristorey.com", "contrasenia": "pepe", "espacioDisponible": NumberLong(100), "rutaUsuario": "al" },
  { "_id": 2525, "estado": "activado", "nombreUsuario": "Juan Carlos", "correoElectronico": "Correo_de_Juanca@gmail.com", "contrasenia": "jc123", "espacioDisponible": NumberLong(2525), "rutaUsuario": "/home/juanca" },
  { "_id": 33, "estado": "activado", "nombreUsuario": "Rafa", "correoElectronico": "rafaelmal.2024.alumn@cescristorey.com", "contrasenia": "julesMit3", "espacioDisponible": NumberLong(20), "rutaUsuario": "/home" }
]);

// ---------------------------------------------------
// INSERCIONES EN 'poseer' (Relación N:M)
// ---------------------------------------------------
db.poseer.insertMany([
  { "idUsuario": 24, "idContenido": 10 },
  { "idUsuario": 24, "idContenido": 11 },
  { "idUsuario": 24, "idContenido": 12 },
  { "idUsuario": 1, "idContenido": 2 },
  { "idUsuario": 1, "idContenido": 50 },
  { "idUsuario": 1, "idContenido": 77 },
  { "idUsuario": 12, "idContenido": 14 },
  { "idUsuario": 12, "idContenido": 15 },
  { "idUsuario": 12, "idContenido": 4 },
  { "idUsuario": 1, "idContenido": 30 },
  { "idUsuario": 304, "idContenido": 304 },
  { "idUsuario": 304, "idContenido": 2222 },
  { "idUsuario": 304, "idContenido": 9878 },
  { "idUsuario": 33, "idContenido": 10 },
  { "idUsuario": 33, "idContenido": 12 },
  { "idUsuario": 2525, "idContenido": 65 }
]);

// Crear índice único para simular la Primary Key compuesta de 'poseer'
db.poseer.createIndex({ "idUsuario": 1, "idContenido": 1 }, { unique: true });

// TABLA 'valora' (Estructura preparada para inserciones)
// db.valora.createIndex({ "idUsuario": 1, "idContenido": 1, "fecha": 1 }, { unique: true });