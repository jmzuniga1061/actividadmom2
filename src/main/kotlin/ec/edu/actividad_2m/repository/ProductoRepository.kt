package ec.edu.actividad_2m.repository

import ec.edu.actividad_2m.model.Producto
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface ProductoRepository : JpaRepository<Producto, Long> {

    fun findByNombre(nombre: String): Producto?

}