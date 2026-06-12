-- ============================================================
--  PRUEBA TÉCNICA — FX OPERACIONES
--  Ejecutar en PostgreSQL antes de iniciar el desarrollo
--  Tiempo estimado de ejecución: < 1 minuto
-- ============================================================

-- 1. Crear base de datos (ejecutar como superusuario si es necesario)
-- CREATE DATABASE fx_prueba;
-- \c fx_prueba

-- 2. Tabla principal de operaciones FX
CREATE TABLE fx_operacion (
    id              BIGSERIAL       PRIMARY KEY,
    moneda_origen   VARCHAR(3)      NOT NULL,
    moneda_destino  VARCHAR(3)      NOT NULL,
    monto_origen    NUMERIC(18,4)   NOT NULL,
    tipo_cambio     NUMERIC(10,6)   NOT NULL,
    monto_destino   NUMERIC(18,4)   GENERATED ALWAYS AS (monto_origen * tipo_cambio) STORED,
    fecha_operacion DATE            NOT NULL DEFAULT CURRENT_DATE,
    estado          VARCHAR(20)     NOT NULL DEFAULT 'PENDIENTE',
    created_at      TIMESTAMP       DEFAULT NOW()
);

-- 3. Constraint de validación de estados permitidos
ALTER TABLE fx_operacion
    ADD CONSTRAINT chk_estado
    CHECK (estado IN ('PENDIENTE', 'EJECUTADA', 'ANULADA'));

-- 4. Constraint: moneda origen ≠ destino
ALTER TABLE fx_operacion
    ADD CONSTRAINT chk_monedas_distintas
    CHECK (moneda_origen <> moneda_destino);

-- 5. Índice para filtro por estado (GET con query param)
CREATE INDEX idx_fx_operacion_estado ON fx_operacion(estado);

-- 6. Datos de prueba iniciales (opcional — para verificar que la tabla funciona)
INSERT INTO fx_operacion (moneda_origen, moneda_destino, monto_origen, tipo_cambio, estado)
VALUES
    ('USD', 'PEN', 1000.0000, 3.720000, 'PENDIENTE'),
    ('EUR', 'USD', 500.0000,  1.085000, 'EJECUTADA'),
    ('USD', 'EUR', 2500.0000, 0.921000, 'PENDIENTE');

-- 7. Verificación
SELECT
    id,
    moneda_origen,
    moneda_destino,
    monto_origen,
    tipo_cambio,
    monto_destino,   -- columna calculada automáticamente
    fecha_operacion,
    estado,
    created_at
FROM fx_operacion
ORDER BY id;

-- ============================================================
--  NOTAS PARA EL CANDIDATO
-- ============================================================
--
--  • monto_destino es GENERATED ALWAYS AS (...) STORED
--    → No incluirla en el INSERT, PostgreSQL la calcula sola
--    → En Spring Boot/JPA: marcar el campo como @Column(insertable=false, updatable=false)
--
--  • Estados válidos: PENDIENTE | EJECUTADA | ANULADA
--    → El constraint chk_estado está en la BD, pero también
--      debes validarlo en la capa de servicio
--
--  • Monedas soportadas en esta prueba: USD, PEN, EUR
--
--  • application.properties sugerido:
--    spring.datasource.url=jdbc:postgresql://localhost:5432/fx_prueba
--    spring.datasource.username=<tu_usuario>
--    spring.datasource.password=<tu_password>
--    spring.jpa.hibernate.ddl-auto=validate
--    spring.jpa.show-sql=true
--
-- ============================================================
