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


INSERT INTO cliente (nombre, email) VALUES
('Ana Torres', 'ana.torres@email.com'),
('Carlos Mendoza', 'cmendoza@email.com'),
('Lucía Fernández', 'lucia.f@email.com');

INSERT INTO libro (codigo, titulo, autor, precio_base, estado, cliente_id) VALUES
('LIB000000001', 'Cien años de soledad', 'Gabriel García Márquez', 18990, 'Disponible', 1),
('LIB000000002', '1984', 'George Orwell', 12500, 'Vendido', 2),
('LIB000000003', 'Clean Code', 'Robert C. Martin', 34990, 'Disponible', 1),
('LIB000000004', 'El Principito', 'Antoine de Saint-Exupéry', 8990, 'Reservado', 3),
('LIB000000005', 'Dune', 'Frank Herbert', 24500, 'Disponible', 2);

INSERT INTO libro_fisico (codigo, paginas, encuadernacion) VALUES
('LIB000000001', 496, 'Tapa dura'),
('LIB000000002', 328, 'Tapa blanda'),
('LIB000000005', 784, 'Tapa dura');

INSERT INTO libro_digital (codigo, formato, tamano_mb, licencia) VALUES
('LIB000000003', 'PDF', 15, 'Personal'),
('LIB000000004', 'EPUB', 4, 'Familiar');