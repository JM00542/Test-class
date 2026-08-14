package com.juanfelipe.upbtec.semana1

data class Producto (
    val nombre : String,
    val categoria : String,
    val precio : Int,
    val stock : Int,

)

private fun productoDisponilbe (productos : List<Producto>) : List<Producto> {
    return productos.filter {it.stock > 0}
}

private fun productoCostoso (productos : List<Producto>) : List<Producto> {
    return productos.filter {it.precio > 100000}
}

private fun analizarStock (
    producto : List<Producto>,
    criterio : (Producto)-> Boolean
) : List<Producto>{
    return producto.filter{ criterio(it)}
}

fun main (){

    val productos = listOf(
        Producto("Minecraft", "Aventura", 100000, 14),
        Producto("GTA V", "Acción", 120000, 20),
        Producto("FIFA 24", "Deportes", 150000, 30),
        Producto("The Legend of Zelda", "Aventura", 180000, 9),


        )

    println ("---Productos Disponibles----")
    productoDisponilbe(productos).forEach {
        println ("Los productos disponibles son ${it.nombre} y tiene un valor de ${it.precio}")
    }

    println ("----Productos Cosotosos----")
    productoCostoso(productos).forEach {println ("Los produvtos mas costosos son ${it.nombre} y tiene un valor ${it.precio}")}

    println ("-------------------------------")
    analizarStock (productos) { producto -> producto.stock > 20
    }.forEach {
        println ("El producto con mayor stock es de  ${it.stock} y es ${it.nombre}") }

    }




