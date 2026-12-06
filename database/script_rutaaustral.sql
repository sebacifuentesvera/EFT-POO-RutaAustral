CREATE DATABASE IF NOT EXISTS rutaaustral_db;
USE rutaaustral_db;

CREATE TABLE clientes (
                          rut VARCHAR(12) PRIMARY KEY,
                          nombre_completo VARCHAR(100) NOT NULL,
                          telefono VARCHAR(9) NOT NULL
);

CREATE TABLE arriendos (
                           codigo VARCHAR(6) PRIMARY KEY,
                           tipo_equipo ENUM('CARPA', 'KAYAK', 'BICICLETA') NOT NULL,
                           fecha_retiro DATE NOT NULL,
                           dias_arriendo INT NOT NULL,
                           sucursal ENUM('Puerto Varas', 'Pucón', 'Coyhaique') NOT NULL,
                           estado ENUM('Reservado', 'Entregado', 'Devuelto', 'Revisado') NOT NULL DEFAULT 'Reservado',
                           rut_cliente VARCHAR(12) NOT NULL,

                           capacidad_personas INT NULL,
                           temporada ENUM('tres estaciones', 'cuatro estaciones') NULL,

                           largo_metros DECIMAL(3,1) NULL,
                           plazas INT NULL,

                           aro INT NULL,
                           tipo_bicicleta ENUM('urbana', 'montaña', 'eléctrica') NULL,

                           CONSTRAINT fk_arriendo_cliente
                               FOREIGN KEY (rut_cliente) REFERENCES clientes(rut)
                                   ON UPDATE CASCADE
                                   ON DELETE RESTRICT
);

INSERT INTO clientes (rut, nombre_completo, telefono) VALUES
                                                          ('12345678-9', 'Camila Soto', '987654321'),
                                                          ('98765432-1', 'Diego Morales', '912345678');

INSERT INTO arriendos (codigo, tipo_equipo, fecha_retiro, dias_arriendo, sucursal, estado, rut_cliente, capacidad_personas, temporada)
VALUES ('CA0001', 'CARPA', '2026-12-10', 4, 'Puerto Varas', 'Reservado', '12345678-9', 4, 'cuatro estaciones');

INSERT INTO arriendos (codigo, tipo_equipo, fecha_retiro, dias_arriendo, sucursal, estado, rut_cliente, largo_metros, plazas)
VALUES ('KY0001', 'KAYAK', '2026-12-11', 2, 'Pucón', 'Entregado', '98765432-1', 4.2, 2);
