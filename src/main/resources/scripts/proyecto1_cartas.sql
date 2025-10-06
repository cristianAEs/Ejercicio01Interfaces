DROP DATABASE IF EXISTS proyecto1;
CREATE DATABASE proyecto1;
USE proyecto1;

-- CREAR TABLA
CREATE TABLE Jugadores (
	idjugador INT PRIMARY KEY AUTO_INCREMENT,
    nombre VARCHAR(50) NULL,
    apellidos VARCHAR(50) NULL,
    edad VARCHAR(3) NULL,
    posicion VARCHAR(50) NULL,
    club VARCHAR(100) NULL,
    dorsal VARCHAR(3) NOT NULL,
    urlFoto VARCHAR(255) NOT NULL
);

-- INSERTAR REGISTROS
INSERT INTO Jugadores (nombre, apellidos, edad, posicion, club, dorsal, urlFoto) VALUES
('Diego', 'Kochen', '19', 'portero', 'Barsa Atletic', '13', '/imagenes/13b-Kochen.jpg'),
('Mamadou', 'Fall', '22', 'defensa', 'Barsa Atletic', '4', '/imagenes/4b-Mbacke.jpg'),
('Álvaro', 'Cortés', '20', 'defensa', 'Barsa Atletic', '14', '/imagenes/14b-Cortes.jpg'),
('Joan', 'Anaya', '20', 'defensa', 'Barsa Atletic', '22', '/imagenes/22b-Anaya.jpg'),
('Alexis', 'Olmedo', '19', 'defensa', 'Barsa Atletic', '23', '/imagenes/23b-Olmedo.jpg'),
('David', 'Oduro', '19', 'defensa', 'Barsa Atletic', '25', '/imagenes/25b-Oduro.jpg'),
('Guillermo', 'Fernández', '17', 'centrocampista', 'Barsa Atletic', '20', '/imagenes/20b-G_Fernandez.jpg'),
('Roger', 'Martínez', '21', 'centrocampista', 'Barsa Atletic', '6', '/imagenes/6b-Martinez.jpg'),
('Daniel', 'Rodríguez', '20', 'delantero', 'Barsa Atletic', '7', '/imagenes/7b-Dani_Rodriguez.jpg'),
('Víctor', 'Barberá', '21', 'delantero', 'Barsa Atletic', '11', '/imagenes/11b-Barbera.jpg'),
('Antonio', 'Fernández', '17', 'delantero', 'Barsa Atletic', '16', '/imagenes/16b-toni_fernandez.jpg'),
('Óscar', 'Ureña', '22', 'delantero', 'Barsa Atletic', '18', '/imagenes/18b-Urena.jpg');
