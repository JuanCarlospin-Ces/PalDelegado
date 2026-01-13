CREATE TYPE estado_usuario AS ENUM ('activado', 'desactivado');
-- 1. Tabla Usuario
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

