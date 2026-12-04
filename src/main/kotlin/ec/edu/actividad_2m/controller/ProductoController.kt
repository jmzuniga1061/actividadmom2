package ec.edu.actividad_2m.controller

import ec.edu.actividad_2m.model.Producto
import ec.edu.actividad_2m.repository.ProductoRepository
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/productos")
class ProductoController(
    private val productoRepository: ProductoRepository
) {

    @GetMapping
    fun listar(): List<Producto> {
        return productoRepository.findAll()
    }

    @PostMapping
    fun guardar(
        @RequestBody producto: Producto
    ): Producto {
        return productoRepository.save(producto)
    }
}