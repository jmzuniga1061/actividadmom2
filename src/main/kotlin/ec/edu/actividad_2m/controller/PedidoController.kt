package ec.edu.actividad_2m.controller

import ec.edu.actividad_2m.dto.CrearPedidoDTO
import ec.edu.actividad_2m.dto.RecibirPedidoDTO
import ec.edu.actividad_2m.model.Pedido
import ec.edu.actividad_2m.service.PedidoService
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/pedidos")
class PedidoController(
    private val pedidoService: PedidoService
) {

    @PostMapping
    fun crearPedido(
        @RequestBody dto: CrearPedidoDTO
    ): Pedido {

        return pedidoService.crearPedido(dto)
    }

    @PutMapping("/{id}/enviar")
    fun enviarPedido(
        @PathVariable id: Long
    ): Pedido {

        return pedidoService.enviarPedido(id)
    }

    @PutMapping("/{id}/recibir")
    fun recibirPedido(
        @PathVariable id: Long,
        @RequestBody dto: RecibirPedidoDTO
    ): Pedido {

        return pedidoService.recibirPedido(
            id,
            dto.codigoVerificacion
        )
    }
}