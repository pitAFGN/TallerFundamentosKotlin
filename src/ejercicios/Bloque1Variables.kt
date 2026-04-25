package ejercicios

object Constants {
    const val velocidadLuz = 300000
}

fun ejecutarBloque1() {
    println(" 1: VARIABLES")

    // 1. Usuarios

    val nombre = "Andres"
    var ciudad = "Medellin"
    println("1. Nombre: $nombre, Ciudad inicial: $ciudad")
    ciudad = "Bogota"
    println("   Ciudad cambiada a: $ciudad, que asquito")

    // 2. Calculadora de Años

    val anoNacimiento = 2007
    val anoActual = 2026
    val edad = anoActual - anoNacimiento
    println("2. Año de nacimiento: $anoNacimiento, Edad aproximada del pelao: $edad")

    // 3. Tipos Explícitos y eso

    val precioCoche: Double = 30000.50
    val pesoNaranja: Float = 0.50f
    val poblacionMundial: Long = 8100000000L
    println("3. Coche: $$precioCoche, Naranja: ${pesoNaranja}kg, Población del mundo: $poblacionMundial")

    // 4. Inferencias y esas cosas

    val Lloviendo = false
    println("4. ¿Esta cayendo un aguacero? $Lloviendo (Tipo: ${Lloviendo::class.simpleName})")


    // 5. Constantes Reales
    println("5. la velocidad de la luz es: ${Constants.velocidadLuz} m/s")
}

