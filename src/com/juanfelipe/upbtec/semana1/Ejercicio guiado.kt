package com.juanfelipe.upbtec.semana1

enum class EstadoVehiculo {
    APAGADO,
    ENCENDIDO,
    EN_MOVIMIENTO
}

interface Conducible {
    fun conducir()
}

class Vehiculo(
    val marca: String,
    val velocidadMaxima: Int,
    var estado: EstadoVehiculo = EstadoVehiculo.APAGADO,
    private var velocidadActual: Int = 0


) : Conducible {



    fun encender() {
        println("Encendiendo $marca")
        estado = EstadoVehiculo.ENCENDIDO
    }

    fun apagar (){
        if (velocidadActual == 0) {
            estado = EstadoVehiculo.APAGADO
            println("Vehiculo de la marca $marca ya esta encendido")
        }

    }

    // void
    fun cambiarVelocidad (nuevaVelocidad: Int) {
        if (estado == EstadoVehiculo.APAGADO) {
            println("Primero debe encender el vehiculo")

        } else if (nuevaVelocidad < 0) {
            println("La velocidad no puede ser negativa ")

        } else if (nuevaVelocidad > velocidadMaxima) {
            println("No puede superar la velocidad maxima")

        } else {
            velocidadActual = nuevaVelocidad
            println("velociadad actual : $velocidadActual ")
        }
    }

    fun mostrarInfo() {
        println("Vehículo: $marca")
        println("Estado: $estado")
        println("Velocidad actual: $velocidadActual")
    }

    override fun conducir() {
        if (estado == EstadoVehiculo.ENCENDIDO) {
            println("Vehículo en movimiento de marca $marca")
            estado = EstadoVehiculo.EN_MOVIMIENTO
        } else {
            println("El vehículo $marca no  se puede conducir por que esta $estado")
        }

    }

}

fun main () {
    val bmw = Vehiculo(marca = "BMW", velocidadMaxima = 280)
    val chevrolet = Vehiculo(marca = "Chevrolet", velocidadMaxima = 100)
    val toyota = Vehiculo(marca = "Toyota", velocidadMaxima = 180)
    val ferrari = Vehiculo(marca = "Ferrari", velocidadMaxima = 300)

    val vehiculos = listOf(ferrari)

    //mostrar info
    mostrarInfoVehiculos(vehiculos)


    // encender vehiculo
    bmw.encender()
    chevrolet.encender()
    ferrari.encender()



    // conduccion
    bmw.conducir()
    toyota.conducir()



    // mostrar info
    mostrarInfoVehiculos(vehiculos)

    // variable
    ferrari.apagar()
    ferrari.cambiarVelocidad(0)


}

private fun mostrarInfoVehiculos(vehicles: List<Vehiculo>) {
    println("------------------------------")
    vehicles.forEach { vehicle -> vehicle.mostrarInfo() }
}