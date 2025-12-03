CREATE TABLE IF NOT EXISTS equipos(
  id VARCHAR(50) PRIMARY KEY,
  nombre VARCHAR(200),
  categoria VARCHAR(100)
);

CREATE TABLE IF NOT EXISTS reservas(
  id VARCHAR(50) PRIMARY KEY,
  equipo_id VARCHAR(50),
  inicio TIMESTAMP,
  duracion_minutes INT,
  descripcion VARCHAR(500),
  FOREIGN KEY (equipo_id) REFERENCES equipos(id)
);

INSERT INTO equipos(id,nombre,categoria) VALUES('E01','Osciloscopio','Medicion');
INSERT INTO equipos(id,nombre,categoria) VALUES('E02','Generador de funciones','Medicion');
INSERT INTO equipos(id,nombre,categoria) VALUES('E03','Multimetro','Medicion');
