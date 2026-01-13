DROP SCHEMA IF EXISTS cristo_media CASCADE;
CREATE SCHEMA cristo_media;
SET search_path TO cristo_media;

BEGIN WORK;
SET TRANSACTION READ WRITE;
SET datestyle = DMY;

-- create tables
CREATE TABLE contenido (
    id_contenido INTEGER,
    titulo VARCHAR(200) NOT NULL,
    ruta_acceso VARCHAR(300) NOT NULL,

    PRIMARY KEY (id_contenido)
);

COMMIT;