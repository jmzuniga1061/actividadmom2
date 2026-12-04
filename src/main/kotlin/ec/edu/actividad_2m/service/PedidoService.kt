package ec.edu.actividad_2m.service

import ec.edu.actividad_2m.dto.CrearPedidoDTO
import ec.edu.actividad_2m.enums.EstadoPedido
import ec.edu.actividad_2m.model.Pedido
import ec.edu.actividad_2m.repository.PedidoRepository
import ec.edu.actividad_2m.repository.ProductoRepository
import org.springframework.stereotype.Service
import kotlin.random.Random

@Service
class PedidoService(
    private val pedidoRepository: PedidoRepository,
    private val productoRepository: ProductoRepository
) {

    fun crearPedido(dto: CrearPedidoDTO): Pedido {

        val pedidoPendiente =
            pedidoRepository.findByNombreClienteAndEstado(
                dto.nombreCliente,
                EstadoPedido.PENDIENTE
            )

        if (pedidoPendiente != null) {
            throw RuntimeException(
                "El cliente ya tiene un pedido pendiente"
            )
        }

        val producto = productoRepository
            .findByNombre(dto.nombreProducto)
            ?: throw RuntimeException(
                "El producto no existe"
            )

        if (producto.stock < dto.cantidad) {
            throw RuntimeException(
                "Stock insuficiente"
            )
        }

        producto.stock -= dto.cantidad

        productoRepository.save(producto)

        val codigo =
            Random.nextInt(100000, 999999).toString()

        val pedido = Pedido(
            nombreCliente = dto.nombreCliente,
            nombreProducto = dto.nombreProducto,
            cantidad = dto.cantidad,
            estado = EstadoPedido.PENDIENTE,
            codigoVerificacion = codigo
        )

        return pedidoRepository.save(pedido)
    }
    fun enviarPedido(id: Long): Pedido {

        val pedido = pedidoRepository.findById(id)
            .orElseThrow {
                RuntimeException("Pedido no encontrado")
            }

        pedido.estado = EstadoPedido.ENVIADO

        return pedidoRepository.save(pedido)
    }
    fun recibirPedido(
        id: Long,
        codigo: String
    ): Pedido {

        val pedido = pedidoRepository.findById(id)
            .orElseThrow {
                RuntimeException("Pedido no encontrado")
            }

        if (pedido.estado != EstadoPedido.ENVIADO) {
            throw RuntimeException(
                "El pedido debe estar en estado ENVIADO"
            )
        }

        if (pedido.codigoVerificacion != codigo) {
            throw RuntimeException(
                "Código de verificación incorrecto"
            )
        }

        pedido.estado = EstadoPedido.RECIBIDO

        return pedidoRepository.save(pedido)
    }

}