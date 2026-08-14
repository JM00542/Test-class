package com.juanfelipe.upbtec.semana1

fun main () {
    val fruts = listOf("Pera", "Manzana","Uva", "Pera")
    val frutas =setOf("Pera", "Manzana","Uva", "Pera")
    val frutasUnit = fruts.distinct()
    println(fruts)
    println(frutas)
    println(frutasUnit)


    for ((index,frutas) in frutas.withIndex()) {
        println("${index + 1}.$frutas") }

    println("Lista de frutas: ")
    frutas.forEachIndexed {index , frutas -> println("${index + 1}.$frutas")}

    println("Ingrese el numero de la fruta que desea consultar: ")
    val num = readln().toInt()

    if (num == 1){
        println(frutasUnit)}
    if (num == 2){
        println(frutasUnit)}
    if (num == 3){
        println(frutasUnit)}
    else {
        println("fruta no encontrada")
    }


}


