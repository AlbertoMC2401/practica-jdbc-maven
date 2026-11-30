-- Ejecutar una vez en una instancia de desarrollo sin el esquema davante.
CREATE DATABASE davante CHARACTER SET utf8mb4;
USE davante;

CREATE TABLE alumnos (
    idAlumno INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(50),
    edad INT,
    email VARCHAR(100)
) ENGINE = InnoDB;

CREATE TABLE matriculas (
    idMatricula INT AUTO_INCREMENT PRIMARY KEY,
    curso VARCHAR(50),
    idAlumno INT,
    FOREIGN KEY (idAlumno) REFERENCES alumnos(idAlumno) ON DELETE CASCADE
) ENGINE = InnoDB;

START TRANSACTION;

INSERT INTO alumnos (idAlumno, nombre, edad, email) VALUES
    (1, 'Ana', 20, 'ana@example.com'),
    (2, 'Luis', 21, 'luis@example.com'),
    (3, 'Juan', 18, 'juan@example.com');

INSERT INTO matriculas (curso, idAlumno) VALUES
    ('Programación', 1),
    ('Bases de Datos', 1),
    ('Entornos', 2),
    ('Inglés', 2),
    ('Matemática', 3);

COMMIT;
