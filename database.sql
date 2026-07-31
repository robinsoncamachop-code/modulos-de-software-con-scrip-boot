
CREATE DATABASE morales_picture;

USE morales_picture;

CREATE TABLE clientes (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(80) NOT NULL,
    correo VARCHAR(100) NOT NULL,
    telefono VARCHAR(20) NOT NULL,
    servicio VARCHAR(40) NOT NULL,
    fecha_sesion DATE NOT NULL,
    paquete VARCHAR(40) NOT NULL,
    observaciones VARCHAR(180)
);

SELECT * FROM clientes;