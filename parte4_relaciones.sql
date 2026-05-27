-- =====================================================
-- PARTE 4: RELACIONES MUCHOS A MUCHOS EN POSTGRESQL
-- =====================================================

-- =====================================================
-- 4.1 TABLAS MAESTRAS
-- =====================================================

CREATE TABLE proyectos (
    id SERIAL PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    dias_estimados INTEGER NOT NULL CHECK (dias_estimados > 0)
);

CREATE TABLE tecnologias (
    id SERIAL PRIMARY KEY,
    nombre VARCHAR(50) NOT NULL,
    categoria VARCHAR(30) NOT NULL
);

-- =====================================================
-- 4.2 TABLA INTERMEDIA
-- =====================================================

CREATE TABLE proyectos_tecnologias (
    id_proyecto INTEGER NOT NULL,
    id_tecnologia INTEGER NOT NULL,

    PRIMARY KEY (id_proyecto, id_tecnologia),

    FOREIGN KEY (id_proyecto) REFERENCES proyectos(id),
    FOREIGN KEY (id_tecnologia) REFERENCES tecnologias(id)
);

-- =====================================================
-- 4.3 INSERTS (DATOS DE PRUEBA)
-- =====================================================

-- PROYECTOS
INSERT INTO proyectos (nombre, dias_estimados) VALUES
('Sistema Web Tienda', 15),
('App Movil Banco', 30),
('Sistema Inventario', 20);

-- TECNOLOGIAS
INSERT INTO tecnologias (nombre, categoria) VALUES
('Java', 'Backend'),
('Spring Boot', 'Backend'),
('React', 'Frontend'),
('PostgreSQL', 'Base de Datos');

-- TABLA INTERMEDIA (RELACIONES)
INSERT INTO proyectos_tecnologias (id_proyecto, id_tecnologia) VALUES
(1, 1), -- Java en Sistema Web Tienda
(1, 2), -- Spring Boot en Sistema Web Tienda
(1, 3), -- React en Sistema Web Tienda
(2, 1), -- Java en App Movil Banco
(2, 2), -- Spring Boot en App Movil Banco
(3, 4); -- PostgreSQL en Sistema Inventario

-- =====================================================
-- 4.4 CONSULTAS JOIN
-- =====================================================

-- 1. Tecnologías por proyecto
SELECT t.nombre, t.categoria
FROM proyectos p
JOIN proyectos_tecnologias pt ON p.id = pt.id_proyecto
JOIN tecnologias t ON t.id = pt.id_tecnologia
WHERE p.nombre = 'Sistema Web Tienda';

-- 2. Proyectos por tecnología
SELECT p.nombre, p.dias_estimados
FROM proyectos p
JOIN proyectos_tecnologias pt ON p.id = pt.id_proyecto
JOIN tecnologias t ON t.id = pt.id_tecnologia
WHERE t.id = 1;

-- 3. Reporte de uso tecnológico
SELECT t.nombre,
       COUNT(pt.id_proyecto) AS total_proyectos
FROM tecnologias t
JOIN proyectos_tecnologias pt ON t.id = pt.id_tecnologia
GROUP BY t.nombre
ORDER BY total_proyectos DESC;

