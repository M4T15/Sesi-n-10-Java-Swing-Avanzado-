CREATE DATABASE IF NOT EXISTS libreria CHARACTER SET utf8mb4;
USE libreria;

CREATE TABLE IF NOT EXISTS productos (
    id        INT AUTO_INCREMENT PRIMARY KEY,
    nombre    VARCHAR(80)  NOT NULL,
    precio    DECIMAL(8,2) NOT NULL,
    stock     INT          NOT NULL,
    categoria VARCHAR(40)  NOT NULL
);

INSERT INTO productos (nombre, precio, stock, categoria) VALUES
('Lápiz HB', 1.00, 120, 'Lápices'),
('Tijera escolar', 4.50, 45, 'Tijeras'),
('Cuaderno A4 100 hojas', 6.00, 80, 'Cuadernos'),
('Caja de colores x12', 8.50, 60, 'Colores'),
('Pegamento en barra', 3.00, 90, 'Papelería');
