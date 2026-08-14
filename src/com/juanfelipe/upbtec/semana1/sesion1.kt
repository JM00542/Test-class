package com.juanfelipe.upbtec.semana1

fun main () {
    print("Ingrese numero 1: ")
    val num1 = readln().toInt()
    print("Ingrese numero 2: ")
    val num2 = readln().toInt()
    println ("Digite la operacion a realizar (+,-,*,/):")
    val operation : Char = readln().first()

    var result : Int = 0
    if (operation == '+') {
        result = num1 + num2
    }


    if (operation == '-') {
        result = num1 - num2
    }

    if (operation == '*') {
        result = num1 * num2
    }

    if (operation == '/') {
        println("ERROR no se puede dividir por 0;")
        result = num1 / num2
    }

    println("El resultado de la operacion es $result")





}