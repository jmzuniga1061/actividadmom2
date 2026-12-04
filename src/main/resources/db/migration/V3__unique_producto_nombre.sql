ALTER TABLE producto
    ADD CONSTRAINT uk_producto_nombre
        UNIQUE(nombre);