-- =====================================================================
-- VideoGameStore - Base de datos (MySQL / MariaDB)
-- Crea la base de datos videogamestore_db, sus tablas y los datos iniciales.
-- Ejecuta el script completo.
-- =====================================================================

DROP DATABASE IF EXISTS videogaamestoore_db;
CREATE DATABASE videogaamestoore_db CHARACTER SET utf8mb4 COLLATE utf8mb4_spanish_ci;
USE videogaamestoore_db;

-- Catálogo de plataformas
CREATE TABLE plataforma (
    id_plataforma INT         NOT NULL AUTO_INCREMENT,
    nombre        VARCHAR(40) NOT NULL,
    CONSTRAINT pk_plataforma PRIMARY KEY (id_plataforma),
    CONSTRAINT uq_plataforma_nombre UNIQUE (nombre)
);

-- Clientes: un cliente puede tener varios videojuegos.
CREATE TABLE cliente (
    id_cliente INT          NOT NULL AUTO_INCREMENT,
    rut        VARCHAR(20)  NOT NULL,
    nombre     VARCHAR(80)  NOT NULL,
    correo     VARCHAR(100) NOT NULL,
    CONSTRAINT pk_cliente PRIMARY KEY (id_cliente),
    CONSTRAINT uq_cliente_rut UNIQUE (rut)
);

-- Videojuegos.
-- id_tipo: 1 = Físico, 2 = Digital, 3 = Coleccionista.
-- codigo: 3 letras y 3 números (AAA999), único.
-- estado: Ingresado, Disponible, Vendido.
CREATE TABLE videojuego (
    id              INT           NOT NULL AUTO_INCREMENT,
    id_plataforma   INT           NOT NULL,
    id_cliente      INT           NOT NULL,
    codigo          VARCHAR(20)   NOT NULL,
    nombre          VARCHAR(100)  NOT NULL,
    precio          INT           NOT NULL,
    id_tipo         INT           NOT NULL,
    estado          VARCHAR(20)   NOT NULL DEFAULT 'Ingresado',
    condicion       VARCHAR(20)   NULL,
    tamano_descarga DECIMAL(5,2)  NULL,
    extras          VARCHAR(150)  NULL,
    reservado       BOOLEAN       NULL,
    idioma          VARCHAR(20)   NULL,
    tienda_digital  VARCHAR(30)   NULL,
    CONSTRAINT pk_videojuego PRIMARY KEY (id),
    CONSTRAINT uq_videojuego_codigo UNIQUE (codigo),
    CONSTRAINT fk_videojuego_plataforma FOREIGN KEY (id_plataforma)
        REFERENCES plataforma (id_plataforma),
    CONSTRAINT fk_videojuego_cliente FOREIGN KEY (id_cliente)
        REFERENCES cliente (id_cliente),
    CONSTRAINT ck_videojuego_precio CHECK (precio BETWEEN 1000 AND 10000000),
    CONSTRAINT ck_videojuego_tipo CHECK (id_tipo BETWEEN 1 AND 3),
    CONSTRAINT ck_videojuego_estado CHECK (estado IN ('Ingresado', 'Disponible', 'Vendido'))
);

-- Datos iniciales
INSERT INTO plataforma (nombre) VALUES ('PC');
INSERT INTO plataforma (nombre) VALUES ('PS5');
INSERT INTO plataforma (nombre) VALUES ('XBOX');
INSERT INTO plataforma (nombre) VALUES ('SWITCH');

INSERT INTO cliente (rut, nombre, correo) VALUES
    ('11.111.111-1', 'Cliente Demo Uno', 'cliente.demo1@example.com'),
    ('22.222.222-2', 'Cliente Demo Dos', 'cliente.demo2@example.com');

INSERT INTO videojuego (id_plataforma, id_cliente, codigo, nombre, precio, id_tipo, estado, condicion, tamano_descarga, extras, reservado, idioma, tienda_digital) VALUES
    (4, 1, 'ZEL001', 'The Legend of Zelda: Tears of the Kingdom', 59990, 1, 'Disponible', 'Nuevo', NULL, NULL, NULL, 'Español', NULL),
    (2, 1, 'GTA002', 'Grand Theft Auto VI', 79990, 2, 'Disponible', NULL, 150.00, NULL, NULL, NULL, 'PlayStation Store'),
    (1, 2, 'COD003', 'Call of Duty: Modern Warfare 4', 69990, 2, 'Disponible', NULL, 80.00, NULL, NULL, NULL, 'Steam'),
    (2, 1, 'CYB004', 'CyberPunk', 39999, 2, 'Disponible', NULL, 80.00, NULL, NULL, NULL, 'PlayStation Store'),
    (1, 1, 'MIN005', 'Minecraft: Java y Bedrock para PC', 33490, 2, 'Disponible', NULL, 4.00, NULL, NULL, NULL, 'Epic Games'),
    (3, 2, 'HCE006', 'Halo: Campaign Evolved Collector''s Edition', 200000, 3, 'Ingresado', NULL, NULL, 'Incluye una réplica iluminada con LED del chip de Cortana con su cargador, un estuche SteelBook y piezas de arte conceptual', TRUE, NULL, NULL);
