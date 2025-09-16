fun main() {
    val plazasAparcamiento = mutableListOf<Boolean>()

    for (i in 0..9) {
        plazasAparcamiento.add(false)
    }


    println("PARKING")
    println("1 APARCAR")
    println("2 ABANDONAR PARKING")
    println("3 MOSTRAR COCHES APARCADOS")
    println("4 SALIR")


    when (opcion) {
        1 ->{}//aparca coche comprueba que hay algun false y lo sustituye por true ademas de indicar la matriudcla del cuche mmm deberia usar un mapquiza no se

        2 ->{}//coje la matricula del  coche y busca su estado comprueba que es true y lo vuelve aponer false

        3 ->{}//muestra una lista de aparcamientos vacios tipo muestrame todos los indices que tengan false y un submenu
        //que permita elegir una segunda lista de las matriculas de los indices que sean true
        0 ->{}

    }




}