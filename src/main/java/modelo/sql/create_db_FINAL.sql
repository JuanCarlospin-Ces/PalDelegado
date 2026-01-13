DROP SCHEMA IF EXISTS cristo_media CASCADE;
CREATE SCHEMA cristo_media;
SET search_path TO cristo_media;

BEGIN WORK;
SET TRANSACTION READ WRITE;
SET datestyle = DMY;
CREATE TYPE estado_usuario AS ENUM ('activado', 'desactivado');

-- 1. Tabla Usuario
DROP TABLE IF EXISTS Poseer;
DROP TABLE IF EXISTS Contenido;
DROP TABLE IF EXISTS Usuario;

CREATE TABLE Usuario(
    idUsuario INTEGER,
    estado estado_usuario NOT NULL DEFAULT 'activado',
    nombreUsuario VARCHAR(255) NOT NULL,
    correoElectronico VARCHAR(255) UNIQUE NOT NULL,
    contrasenia VARCHAR(255) NOT NULL,
    espacioDisponible BIGINT, -- Usamos BIGINT para representar el tamaño en bytes
    rutaUsuario VARCHAR(255),
    PRIMARY KEY(idUsuario)
);

-- 2. Tabla Contenido
CREATE TABLE Contenido (
    idContenido INTEGER,
    nombreContenido VARCHAR(255) NOT NULL,
    rutaContenido VARCHAR(255) NOT NULL,
    tamanio BIGINT, -- Tamaño en bytes
    PRIMARY KEY(idContenido)
);

-- 3. Tabla Intermedia 'Poseer' (Relación N:M)
CREATE TABLE Poseer (
    idUsuario INTEGER,
    idContenido INTEGER,
    CONSTRAINT fk_usuario FOREIGN KEY (idUsuario)
        REFERENCES Usuario(idUsuario)
        ON DELETE CASCADE,
    CONSTRAINT fk_contenido FOREIGN KEY (idContenido)
        REFERENCES Contenido(idContenido)
        ON DELETE CASCADE,
    PRIMARY KEY (idUsuario, idContenido)
);

-- 4. Tabla Valora (Relación N:M)
CREATE TABLE Valora(

	estrellas INTEGER,
	comentario VARCHAR(255),
	fecha DATE,

	idUsuario INTEGER,
    idContenido INTEGER,
    CONSTRAINT fk_usuario FOREIGN KEY (idUsuario)
        REFERENCES Usuario(idUsuario)
        ON DELETE CASCADE,
    CONSTRAINT fk_contenido FOREIGN KEY (idContenido)
        REFERENCES Contenido(idContenido)
        ON DELETE CASCADE,

    PRIMARY KEY (idUsuario, idContenido, fecha)
);

-- ---------------------------------------------------
-- INSERCIONES 
-- ---------------------------------------------------

-- CONTENIDO
INSERT INTO cristo_media.contenido (idcontenido,nombrecontenido,rutacontenido,tamanio) VALUES
	 (1,'Eso_que_tu_me_das.mp3','/user/musica',40),
	 (2,'Notas.txt','/user',5),
	 (3,'Pablo G','c/Asa',1024),
	 (10,'StarWars','/media/starwars/',261),
	 (4,'contenidoLLuc','rutaContenidoLluc',11),
	 (304,'Readme','/user/carpeta',3333),
	 (65,'FinalFantasyVII(CD1).iso','/home/juanca',12345),
	 (14,'contenidolluc2','rutacontenidolluc2',11),
	 (15,'contenidolluc3','rutalluc3',11),
	 (11,'Pulp Fiction','/media/pulpfiction/',694);
INSERT INTO cristo_media.contenido (idcontenido,nombrecontenido,rutacontenido,tamanio) VALUES
	 (2222,'Will Hunting','/user',456),
	 (12,'TRON','/media/tron/',251),
	 (9878,'El efecto mariposa','/user',999),
	 (77,'salsa_rosa.mp3','/user/musica',30),
	 (50,'meme_movie.mp4','/user/peliculas',500),
	 (30,'poseer.txt','a/a',10);

-- USUARIOS

INSERT INTO cristo_media.usuario (idusuario,estado,nombreusuario,correoelectronico,contrasenia,espaciodisponible,rutausuario) VALUES
	 (0,'activado'::cristo_media."estado_usuario",'Carlos','carlosgue.2024.alumn@cescristorey.com','12343',NULL,NULL),
	 (24,'activado'::cristo_media."estado_usuario",'Sergie','sergiocon.alumn@cescristorey.com','josegras',60,'/media/sergie'),
	 (73,'activado'::cristo_media."estado_usuario",'PabloGut','pablogut@gmail.com','Asa',1000,'c/users'),
	 (304,'activado'::cristo_media."estado_usuario",'Gonzalo','gonzalobou.2023.alumn@cescritorey.com','161005bg',321,'/desktop'),
	 (12,'activado'::cristo_media."estado_usuario",'lluc','lluc@gmail.com','lluc',11,'rutalluc'),
	 (1,'activado'::cristo_media."estado_usuario",'Solana','pablosol.2024.alumn@cescristorey.com','pepe',100,'al'),
	 (2525,'activado'::cristo_media."estado_usuario",'Juan Carlos','Correo_de_Juanca@gmail.com','jc123',2525,'/home/juanca'),
	 (33,'activado'::cristo_media."estado_usuario",'Rafa','rafaelmal.2024.alumn@cescristorey.com','julesMit3',20,'/home');

-- POSEE

INSERT INTO cristo_media.poseer (idusuario,idcontenido) VALUES
	 (24,10),
	 (24,11),
	 (24,12),
	 (1,2),
	 (1,50),
	 (1,77),
	 (12,14),
	 (12,15),
	 (12,4),
	 (1,30);
INSERT INTO cristo_media.poseer (idusuario,idcontenido) VALUES
	 (304,304),
	 (304,2222),
	 (304,9878),
	 (33,10),
	 (33,12),
	 (2525,65);


COMMIT;