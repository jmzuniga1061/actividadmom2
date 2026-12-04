CREATE TABLE pedido (
                        id BIGSERIAL PRIMARY KEY,
                        nombre_cliente VARCHAR(100) NOT NULL,
                        nombre_producto VARCHAR(100) NOT NULL,
                        cantidad INTEGER NOT NULL,
                        estado VARCHAR(20) NOT NULL,
                        codigo_verificacion VARCHAR(20) NOT NULL
);