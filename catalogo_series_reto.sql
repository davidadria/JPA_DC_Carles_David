CREATE DATABASE IF NOT EXISTS catalogo_series_reto
    CHARACTER SET utf8mb4;
USE catalogo_series_reto;

CREATE TABLE IF NOT EXISTS serie (
    id INT PRIMARY KEY,
    titulo VARCHAR(120) NOT NULL,
    anio_estreno INT NOT NULL
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS episodio (
    id INT PRIMARY KEY,
    titulo VARCHAR(120) NOT NULL,
    numero INT NOT NULL,
    duracion_minutos INT NOT NULL,
    serie_id INT NOT NULL,
    FOREIGN KEY (serie_id) REFERENCES serie(id)
) ENGINE=InnoDB;

INSERT INTO serie (id, titulo, anio_estreno) VALUES
    (1, 'Horizonte Norte', 2018), (2, 'Órbita Azul', 2022)
ON DUPLICATE KEY UPDATE titulo = VALUES(titulo),
    anio_estreno = VALUES(anio_estreno);

INSERT INTO episodio (id, titulo, numero, duracion_minutos, serie_id)
VALUES
    (11, 'La señal', 1, 12, 1),
    (12, 'Punto de partida', 2, 24, 1),
    (13, 'Interludio', 3, 8, 1),
    (21, 'Despegue', 1, 9, 2),
    (22, 'La baliza', 2, 6, 2)
ON DUPLICATE KEY UPDATE titulo = VALUES(titulo),
    numero = VALUES(numero), duracion_minutos = VALUES(duracion_minutos),
    serie_id = VALUES(serie_id);
