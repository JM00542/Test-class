package com.juanfelipe.upbtec.semana1.Activada_11

fun main(){

    val suma = {a:Int , b:Int->a+b}
    println(suma(5,3))

    val nombre = "Felipe"
    nombre.saludar()
    nombre.saludoSeguro()

    val nombre2 : String? = null
    nombre2.saludoSeguro()

}

fun String.saludar(){
    println("Hola $this , tu nombre contiene ${this.length}  caracteres")

}

fun String?.saludoSeguro(){
    this?.let {    println("Hola $this , tu nombre contiene ${this.length}  caracteres")
    }?:println("No se puede saludar si no tiene nombre gilipolla")
}