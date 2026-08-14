package com.juanfelipe.upbtec.semana1
fun main (){
    println("Ingrese su edad: ")
    val age = readln().toInt()
    val range= when (age) {
        in 0..12 ->"Niño"
        in 13..17 ->"Adolecente"
        in 18..59 ->"Adulto"
        else -> "Adulto Mayor"


    }
println(range)


}