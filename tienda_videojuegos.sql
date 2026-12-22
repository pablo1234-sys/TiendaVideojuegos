CREATE DATABASE tienda_videojuegos;
USE tienda_videojuegos;
CREATE TABLE videojuegos (
	idVideojuego INT PRIMARY KEY AUTO_INCREMENT,
    titulo VARCHAR(100),
    plataforma VARCHAR(50),
    precio DOUBLE
);