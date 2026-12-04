package ec.edu.actividad_2m.repository

import ec.edu.actividad_2m.enums.EstadoPedido
import ec.edu.actividad_2m.model.Pedido
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface PedidoRepository : JpaRepository<Pedido, Long> {

    fun findByNombreClienteAndEstado(
        nombreCliente: String,
        estado: EstadoPedido
    ): Pedido?
    fun findByNombreCliente(nombreCliente: String): List<Pedido>

}