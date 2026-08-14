package com.juanfelipe.upbtec.semana1.Activada_11

data class Estudiante (
    val nombre : String,
    val edad : Int,
    val notas: List<Double>,


){
    val promedioCoror="%.2f".format(promedio())

    fun promedio() : Double{
        return notas.average()
    }

}
private fun aprobado (estudiante : List<Estudiante>) : List <Estudiante>{
    return estudiante.filter { it.promedio() >= 3.0 }
}

private fun analizarEstudiante (
    estudiante : List<Estudiante>,
    criterio : (Estudiante) -> Boolean
):List<Estudiante>{
    return estudiante.filter{criterio(it)}
}


fun main (){
    val estudiantes = listOf(
        Estudiante ("Pipito",20,listOf(1.2,2.3,0.0,)) ,
        Estudiante("Juanito", 19, listOf(2.8, 3.6, 4.5)),
        Estudiante("Carlitos", 22, listOf(4.7, 4.1, 3.9)),
        Estudiante("Pepito", 21, listOf(3.5, 4.2, 4.0)),

    )
    estudiantes.forEach {estudiante->

        println("El promedio de ${estudiante.nombre} es de ${estudiante.promedioCoror}")
    }


    print("------------------------------------")

    println("Estudaintes Aprobados:")
    aprobado(estudiantes).forEach{
        println("El estudiante ${it.nombre} aprobo el curso")}


    print("------------------------------------")

    println("Estudiantes reprobados")
    analizarEstudiante(estudiantes) {estudiante-> estudiante.promedio()<3.0
    }.forEach {
        println("${it.nombre} reprobo con ${it.promedioCoror}")
    }
    print("------------------------------------")

}