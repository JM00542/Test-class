package com.juanfelipe.upbtec.semana1.Activada_11

data class Usario ( // data almacena la infomracion pero no la guarda
    val nombre: String,
    val edad: Int,
    val email: String?,
)

private fun mostrarUsuario(usuario: Usario?=null) {
    usuario?.let {
        val safeEmail = it.email ?:"Email no registrado"// el evils es para no mostrar null y que no se use el if
        println("Nombre: ${it.nombre}")
        println("Edad :${it.edad}")
        println("Email: $safeEmail")
    }

}

private  fun validarEdad(edad: Int) : Boolean {
    if (edad < 18) {
        throw Exception("El usuario debe ser mayor de edad")

    }

    return true
}

fun main(){
    val pipito = Usario(nombre = "Pipito" , edad = 20, email = "juanfe2@gmial.com")
    val messi = Usario(nombre = "Messi" , edad = 15, email = null)
    val usuarios = listOf(pipito,messi)

    println("Ingrese el email a buscar:")
    val email = readln()
    val usuario=usuarios.filter { it.email==email }.firstOrNull()

    usuario?.let {
        println("El usuario : ${it.nombre} fue encontrado")
    }?:println("Elu suario con correo $email no puede estar encontrado")

    usuarios.forEach {
        validarEdad(it.edad)
    }
}