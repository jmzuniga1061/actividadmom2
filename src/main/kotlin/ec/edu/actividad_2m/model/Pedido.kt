package ec.edu.actividad_2m.model

import ec.edu.actividad_2m.enums.EstadoPedido
import jakarta.persistence.*

@Entity
@Table(name = "pedido")
class Pedido(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null,

    @Column(name = "nombre_cliente", nullable = false)
    var nombreCliente: String = "",

    @Column(name = "nombre_producto", nullable = false)
    var nombreProducto: String = "",

    @Column(nullable = false)
    var cantidad: Int = 0,

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    var estado: EstadoPedido = EstadoPedido.PENDIENTE,

    @Column(name = "codigo_verificacion", nullable = false)
    var codigoVerificacion: String = ""

)
