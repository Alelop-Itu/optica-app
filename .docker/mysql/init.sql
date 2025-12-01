CREATE DATABASE IF NOT EXISTS optica;
USE optica;

CREATE TABLE IF NOT EXISTS producto (
                                        id INT AUTO_INCREMENT PRIMARY KEY,
                                        nombre VARCHAR(100) NOT NULL,
    precio DOUBLE NOT NULL,
    stock INT NOT NULL
    );

INSERT INTO producto(nombre, precio, stock) VALUES
                                                ('Lentes clásicos', 40.50, 15),
                                                ('Lentes deportivos', 55.00, 8),
                                                ('Lentes de lectura', 25.00, 20);
