CREATE TABLE producto(
                         id BIGSERIAL PRIMARY KEY,
                         nombre VARCHAR(100) NOT NULL,
                         descripcion VARCHAR(255),
                         stock INTEGER NOT NULL
);