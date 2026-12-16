SET NAMES utf8mb4;
DROP DATABASE IF EXISTS tulibro;
CREATE DATABASE tulibro CHARACTER SET utf8mb4;
USE tulibro;
CREATE TABLE cliente (
  id INT AUTO_INCREMENT PRIMARY KEY,
  nombre VARCHAR(80) NOT NULL,
  email VARCHAR(100) NOT NULL UNIQUE
);
CREATE TABLE libro (
  codigo CHAR(12) PRIMARY KEY,
  titulo VARCHAR(120) NOT NULL,
  autor VARCHAR(80) NOT NULL,
  precio_base INT NOT NULL CHECK (precio_base > 0),
  estado VARCHAR(20) NOT NULL DEFAULT 'Disponible' CHECK (estado IN ('Disponible','Reservado','Vendido')),
  cliente_id INT NOT NULL,
  FOREIGN KEY (cliente_id) REFERENCES cliente(id)
);
CREATE TABLE libro_fisico (
  codigo CHAR(12) PRIMARY KEY,
  paginas INT NOT NULL CHECK (paginas BETWEEN 1 AND 3000),
  encuadernacion VARCHAR(20) NOT NULL CHECK (encuadernacion IN ('Tapa dura','Tapa blanda')),
  FOREIGN KEY (codigo) REFERENCES libro(codigo) ON DELETE CASCADE
);
CREATE TABLE libro_digital (
  codigo CHAR(12) PRIMARY KEY,
  formato VARCHAR(10) NOT NULL CHECK (formato IN ('PDF','EPUB')),
  tamano_mb INT NOT NULL CHECK (tamano_mb BETWEEN 1 AND 500),
  licencia VARCHAR(20) NOT NULL CHECK (licencia IN ('Personal','Familiar')),
  FOREIGN KEY (codigo) REFERENCES libro(codigo) ON DELETE CASCADE
);

INSERT INTO cliente (id, nombre, email) VALUES
(1, 'Camila Rojas', 'camila.rojas@correo.cl'),
(2, 'Diego Soto', 'diego.soto@correo.cl');

INSERT INTO libro (codigo, titulo, autor, precio_base, estado, cliente_id) VALUES
('LIB-FIS-0001', 'Cien años de soledad', 'Gabriel García Márquez', 12000, 'Disponible', 1),
('LIB-FIS-0002', 'La casa de los espíritus', 'Isabel Allende', 11000, 'Reservado', 2),
('LIB-FIS-0003', 'El principito', 'Antoine de Saint-Exupéry', 7000, 'Vendido', 1),
('LIB-DIG-0001', 'Rayuela', 'Julio Cortázar', 6000, 'Disponible', 2),
('LIB-DIG-0002', 'Don Quijote de la Mancha', 'Miguel de Cervantes', 5000, 'Disponible', 1);

INSERT INTO libro_fisico (codigo, paginas, encuadernacion) VALUES
('LIB-FIS-0001', 471, 'Tapa dura'),
('LIB-FIS-0002', 454, 'Tapa blanda'),
('LIB-FIS-0003', 96, 'Tapa blanda');

INSERT INTO libro_digital (codigo, formato, tamano_mb, licencia) VALUES
('LIB-DIG-0001', 'EPUB', 3, 'Personal'),
('LIB-DIG-0002', 'PDF', 12, 'Familiar');
