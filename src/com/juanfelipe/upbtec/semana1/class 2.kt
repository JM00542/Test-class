package com.juanfelipe.upbtec.semana1

import java.util.LinkedList

fun main()  {
    val myList : List<Int> = listOf(1, 2, 3)
    val myList2 = listOf<Int>(1, 2, 3)
    val myList3 = listOf(1, 2, 3)
    val myList4 = mutableSetOf(1, 2, 3)//se le puden cambiar los datos de la lista , mutable
    myList4.add(4)


    //set
    val mySet = setOf(1, 2, 3,3)
    println(mySet.size)

    val mySet2 = mutableSetOf(1, 2, 3)

    //map
    val myMap : Map<Int, Int> = mapOf(1 to 2,2 to 2, 5 to 3)
    myMap [5]//3

}