package ejercicios

// 29. Extensión de Int
fun Int.Negativo(): Boolean = this < 0

// 30. Extensión de String
fun String.quitarEspacios(): String = this.replace(" ", "")

fun ejecutarBloque6() {
    println("6: COLECCIONES Y EXTENSIONES")

    // 26. Lista de Compras
    val listaMercado = mutableListOf("Arroz", "Pasta", "Huevos")
    println("26. Lista: $listaMercado")
    listaMercado.add("Leche")
    listaMercado.removeAt(1)
    println("Lista actualizada: $listaMercado")

    // 27. Filtro de Precios
    val precios = listOf(12, 45, 20, 85,)
    val baratos = precios.filter { it < 50 }
    println("27. Precios menores a 50: $baratos")

    // 28. Buscador
    val amigos = listOf("Pipe", "Andres", "Luis", "Marcos")
    val primerA = amigos.find { it.startsWith("A") }
    println("28. Primer amigo con letra A: $primerA")

    // 29. Extensión de Int
    val numero = -2
    println("29. ¿Es $numero negativo? ${numero.Negativo()}")

    // 30. Extensión de String
    val textoConEspacios = "R e s i d e n t   E v i l   e s   m u y   b u e n   j u e g o "
    println("30. Texto normalito: '$textoConEspacios'")
    println("texto Sin espacios: '${textoConEspacios.quitarEspacios()}'")
}