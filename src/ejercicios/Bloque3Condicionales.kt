package ejercicios

fun ejecutarBloque3() {
    println("3: CONDICIONALES")

    // 11. Mayoría de Edad
    val edad = 20
    if (edad >= 18) {
        println("11. Puede votar :)")
    } else {
        println("11. No puede votar :(")
    }

    // 12. If como Expresión
    val nota = 4.2
    val resultado = if (nota >= 3.0) "Aprobado" else "Reprobado"
    println("12. Resultado es: $resultado")

    // 13. Semáforo
    val colorDelSemaforo = "Rojo"
    print("13. Semáforo en $colorDelSemaforo: ")
    when (colorDelSemaforo) {
        "Rojo" -> println("Pare, porfi")
        "Amarillo" -> println("cuidadito")
        "Verde" -> println("Adelante viejo")
        else -> println("Color que no existe")
    }

    // 14. Rangos en When
    val temperatura = 22
    print("14. Temperatura $temperatura°C: ")
    when {
        temperatura < 15 -> println("Frío ay noo")
        temperatura in 15..25 -> println("normalito")
        temperatura > 25 -> println("Calor uuff")
    }

    // 15. Verificación de Tipo
    val variableSinNombre: Any = "Soy un String papi"
    print("15. Tipo de dato: ")
    when (variableSinNombre) {
        is String -> println("Es un String :D")
        is Int -> println("Es un Int :/")
        is Boolean -> println("Es un Booleano >:( ")
        else -> println("Tipo desconocido :c")

    }
}
