-- =========================
-- PARTE 1: CREACIÓN DE BASE DE DATOS
-- =========================
create database vuelos_db;

-- (Conexión a la base de datos)
-- \c vuelos_db;

-- =========================
-- PARTE 1.1: CREACIÓN DE TABLA VUELOS
-- =========================
create table vuelos (
	id serial primary key,
	codigo varchar(10) not null unique,
	precio_boleto numeric(10,2) not null check (precio_boleto >= 0),
	asientos_disponibles int not null check (asientos_disponibles >= 0)
);

-- =========================
-- PARTE 1.2: INSERTAR 20 REGISTROS
-- =========================
insert into vuelos (codigo, precio_boleto, asientos_disponibles) values
('AA-101', 120.50, 10),
('LA-202', 350.75, 4),
('AV-303', 220.00, 15),
('IB-404', 180.25, 2),
('CM-505', 410.90, 0),
('DL-606', 275.40, 8),
('UA-707', 199.99, 1),
('AM-808', 320.50, 20),
('AR-909', 150.00, 3),
('BA-111', 540.60, 12),
('AF-222', 610.30, 0),
('KL-333', 290.10, 7),
('LH-444', 430.80, 5),
('EK-555', 890.99, 18),
('QR-666', 760.45, 0),
('TK-777', 340.00, 6),
('AZ-888', 280.20, 2),
('AC-999', 190.75, 14),
('NH-123', 670.50, 1),
('JL-456', 720.80, 9);

-- =========================
-- PARTE 1.3: CONSULTAS SQL
-- =========================

-- 1. Alerta de vuelos con menos de 5 asientos
select *
from vuelos
where asientos_disponibles < 5;

-- 2. Incrementar 15% precio de un vuelo específico
update vuelos
set precio_boleto = precio_boleto * 1.15
where id = 3;

-- 3. Eliminar vuelos con 0 asientos disponibles
delete from vuelos
where asientos_disponibles = 0;