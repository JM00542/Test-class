package com.juanfelipe.upbtec.semana1
// safe call
fun main (){
    var name :String?= "JuanFelipe"
    var notNullName:String?= "JuanFelipe"

    // Safe Call = si es diferente de null se ejecuta simbolo = (?.)
    println(name?.length)//retorna null o la longitud del texto
    name = null
    println(name?.length)//retorna null o la longitud del texto

    //elvis = si lo de la ixzquieda no es null se ejecuta lo de la dorecha y debe ser no null
    name = null
    var notNullName2 :String? = name?: "JuanFelipe"
    println(notNullName)
    println(name?.length?:5)

    // not null assertion
    name = ""
    println(name!!.length)

    //excepciones permito pero arrija error

    val number = "58".toInt() //toInt pasa los numero que esten en string a numero
    println(number)



    //Let = para usarla variable cunado es diferentre de null
    var name3: String? = "JuanFelipe"
    name3?.let { println(it) }

    //lo mismo que
    if (name3 != null) {
        println(name3)

    }

    // run = resultados a  aparti de un obeto no null
    class  Usuario (
        var nombre : String,
        var apellido : String,
    )
    val usuario = Usuario("Sharith","Salazar")

     val nombreCompleto = usuario.run {// no existe la variable it, en cambio usa el this
        "$nombre $apellido"
         }
    println(nombreCompleto)

    //apply = modificar la varibler

    val usuario3 = Usuario("Sharith","Salazar")

    usuario3.apply {
        nombre = "Juanfelipe"
        apellido = "Salazar"
    }
    println(usuario3.nombre)
    println(usuario3.apellido)

    // also =  hacer coasa ajena a la clase
    usuario3.also {
        // guarda logs
        println("Juan estuvo aqui ")
    }

    val name4 : String = "Paula"
    println(name4.length)
    println(name4.uppercase())

    //with = hacer varios llmado a la instacia o objeto sin llamarlo
    with(receiver= name4 ){
        println(length)
        println(uppercase())

    }
}