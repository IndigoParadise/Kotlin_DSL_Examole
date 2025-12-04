@DslMarker
annotation class PerrosDsl

fun perro(block: PerroBuilder.() -> Unit): Perro =
    PerroBuilder().apply(block).build()

@PerrosDsl
class PerroBuilder {
    private var nombre: String? = null;
    private var edad: Int? = null;
    private var tratamiento: Tratamiento? = null;

    fun nombre(nombre: String) = apply { this.nombre = nombre }
    fun edad(edad: Int) = apply { this.edad = edad }
    fun tratamiento(tratamiento: Tratamiento) = apply { this.tratamiento = tratamiento };

    fun tratamiento(block: TratamientoBuilder.() -> Unit) {
        tratamiento = TratamientoBuilder().apply(block).build()
    }

    fun build(): Perro {
        return Perro(
            nombre ?: error("nombre es requerido"),
            edad ?: error("edad es requerida"),
            tratamiento
        )
    }
}

@PerrosDsl
class TratamientoBuilder {
    var urgente: Boolean = false
    var descripcion: String? = null

    fun build() = Tratamiento(urgente, descripcion)
}

data class Perro(val nombre: String ,val edad: Int, val tratamiento: Tratamiento? = null)
data class Tratamiento ( val urgente: Boolean = false, val descripcion: String? = null)



