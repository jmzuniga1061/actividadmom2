package ec.edu.actividad_2m.model

import jakarta.persistence.*

@Entity
@Table(name = "producto")
class Producto(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null,

    @Column(nullable = false)
    var nombre: String = "",

    @Column(nullable = true)
    var descripcion: String = "",

    @Column(nullable = false)
    var stock: Int = 0
)