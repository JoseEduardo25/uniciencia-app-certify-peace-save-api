-- public.certificados_paz_y_salvo definition

-- Drop table

-- DROP TABLE public.certificados_paz_y_salvo;

CREATE TABLE public.certificados_paz_y_salvo (
	numero_certificado serial4 NOT NULL,
	nombre_universidad varchar(150) NOT NULL,
	nombre_estudiante varchar(150) NOT NULL,
	cedula_estudiante varchar(20) NOT NULL,
	profesion_estudiante varchar(100) NOT NULL,
	cantidad_creditos int4 NOT NULL,
	valor_por_credito numeric(10, 2) NOT NULL,
	total_pagado numeric(12, 2) NOT NULL,
	semestre_a_cursar varchar(20) NOT NULL,
	fecha_pago date NOT NULL,
	fecha_emision date NOT NULL,
	medio_de_pago varchar(50) NOT NULL,
	CONSTRAINT certificados_paz_y_salvo_pkey PRIMARY KEY (numero_certificado)
);