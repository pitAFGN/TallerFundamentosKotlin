package ejercicios

fun saludar(nombre: String): String {
    return "Hola, $nombre, aca el tallersito 5"
}

fun sumar(a: Int, b: Int) = a + b

fun creacionRectangulo(ancho: Int, alto: Int = 10) {
    println(" Rectángulo de $ancho x $alto")
}

fun convertirDolaresAPesos(dolares: Double): Double {
    val tasaDeCambio = 4000.0 // Ejemplo: 1 dolar son 4000 pesos
    return dolares * tasaDeCambio
}

fun ejecutarBloque5() {
    println("5: FUNCIONES")

    // 21. Saludo Personalizado
    println("21. ${saludar("Andres")}")

    // 22. Suma Exprés
    println("22. Suma de 30 + 20 = ${sumar(30, 20)}")

    // 23. Parámetro por Defecto
    println("23. Creando rectángulo: ")
    creacionRectangulo(4)

    // 24. Argumentos Nombrados
    println("24. Creando rectángulo con los y  argumentos nombrados ya tu sabe:")
    creacionRectangulo(ancho = 30)

    // 25. Conversacion
    val usd = 25.0
    println("25. $usd USD equivalen a ${convertirDolaresAPesos(usd)} pesos")
}