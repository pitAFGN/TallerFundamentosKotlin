package ejercicios

fun ejecutarBloque2() {
    println("2: NULL SAFETY")

    // 6. El Opcional
    val apodo: String? = null
    println("6. Apodo: $apodo")

    // 7. Operador Elvis
    val resultadoApodo = apodo ?: "Vinagre"
    println("7. Elvis: $resultadoApodo")

    // 8. Llamada Segura
    println("8. tu apodo mide: ${apodo?.length}")

    // 9. Uso de Let
    val correo: String? = "ejemplito123@correo.com"
    print("9. ")
    correo?.let {
        println("Correo enviado pa $it")
    } ?: println("No hay nada, serio pues")

    // 10. Aserción No Nula
    val valorNoNulo: String? = "agua"
    println("10. Longitud con !!: ${valorNoNulo!!.length}")
}