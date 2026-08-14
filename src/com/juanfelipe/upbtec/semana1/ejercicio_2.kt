package com.juanfelipe.upbtec.semana1

/**
 * Entrada 25C a 25F
 *
 *
 */

fun  main () {
    println("Ingrese la temperatura que desea convertir  : ")
    val input = readln()
    val splitted = input.toCharArray()
    val symbol = splitted.last()

    var temperatureText : String = ""

    for (i in 0 until splitted.lastIndex-1) {

        temperatureText += splitted[i]

    }
    val temperature : Int = temperatureText.toInt()
    val output = when (symbol) {
        'C' -> "Resultado : ${(temperature*9/5)+32}F"
        'F' -> "Resultado : ${(temperature*9/5)+32}C"

        else -> "El simbolo debe ser C o F"
    }
    println(output)


}