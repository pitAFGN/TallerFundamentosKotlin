package ejercicios

fun ejecutarBloque4() {
    println("4: CICLOS")

    // 16. Conteo Simple
    print("16. For del 1 al 10: ")
    for (i in 1..10) {
        print("$i ")
    }
    println()

    // 17. Cuenta Regresiva
    print("17. DownTo del 10 al 1: ")
    for (i in 10 downTo 1) {
        print("$i ")
    }
    println()

    // 18. Saltos de 3
    print("18. Step 3 ( 1 al 20) ")
    for (i in 1..20 step 3) {
        print("$i ")
    }
    println()

    // 19. While Infinito (Casi)
    var energia = 5
    print("19. cargando: ")
    while (energia > 0) {
        print("[$energia%] ")
        energia--
    }
    println("no hay energía")

    // 20. Do-While
    var contrasena: String
    var NumeroIntentos = 0
    println("20. Simulación de Do-While (contraseña):")
    do {
        contrasena = if (NumeroIntentos < 2) "manolo123" else "12345"
        println("   Intento ${NumeroIntentos + 1}: y la contraseña es: '$contrasena'")
        NumeroIntentos++
    } while (contrasena != "12345")
    println("   ¡puedes entrar :D!")
}