fun main() {

    // COMENTARIOS 1 LINEA

    /*
    COMENTARIOS MULTILINEA
     */

    // VARIABLES: ESPACIO EN MEMORIA QUE PERMITEN ALMACENAR DATOS DE TIPO  ALFANUMERICO
    // QUE PUEDEN CAMBIAR DURANTE EL CICLO DE EJECUCION

    // VARIABLES - var
    // Variables pueden cambiar

    // Variables - val
    // SON CONSTANTES

    /*
    // salida por consola
    println("VARIABLES DE TIPO IMPLICITO")

    var numero = 45   // variable de tipo entero

    var decimal = 12.5 // variable decimal

    var texto= "Hola Mundo"  //

    val fecha = "2026-03-12"

    val pi = 3.141516

    println("el numero entero es: ${numero}")
    println("el numero decimal es: ${decimal}")
    println("la variable de texto: ${texto}")
    println("la constante: ${fecha}")
    println("la constante: ${pi}")
*/


    /*
    // variables de tipo explicito

    println("VARIABLES DE TIPO EXPLICITO")

    var numero1: Int = 45
    var numero2: Int = 36

    var decimal1: Double = 23.5

    var caracterer: Char = 'a'

    println("LA VARIABLE ENTERA ES: ${numero1}")
    println("LA VARIABLE DECIMAL ES: ${decimal1}")
    println("LA VARIABLE CARACTER ES: ${caracterer}")


    var suma = numero1+numero2
    var resta = numero1-numero2
    var multi = numero1*numero2
    var div = numero1/numero2

    println("LA SUMA ES: ${suma}")
    println("LA RESTA ES: ${resta}")
    println("LA MULTIPLICACION ES: ${multi}")
    println("LA DIVISION ES: ${div}")
*/

    /*
    println("""
        
        opcion 1
        opcion 2
        opcion 3
        opcion 4
        
    """.trimIndent())

    // CONVERSIONES TIPOS DE DATOS

    var total = "10"

    var convertir  = total.toInt()*20

    println("valor convertido ${convertir}")

    // INGRESAN DATOS POR TECLADO

    println("INGRESE EL PRIMER VALOR ENTERO")
    var n1 = readln().toInt()

    println("INGRESE EL SEGUNDO VALOR ENTERO")
    var n2 = readln().toInt()

    var suma = n1+n2

    println("LA SUMA ENTRE ${n1} y ${n2} ES: ${suma}")
*/

    // ESTRUCTURAS

    // CONDICIONALES IF - ELSE

    /*

    if(condicion){
        Instruccion V
    }else{
    Instruccion F
    }

     */

    /*
    println("INGRESE SU EDAD")
    var edad = readln().toInt()

    if(edad >= 18){
        println("ERES MAYOR DE EDAD")

    }else{
        println("ERES MENOR DE EDAD")
    }
*/
    /*
    println("INGRESE UN NUMERO ENTERO")
    var numero = readln().toInt()

    if (numero > 0) {
        println("NUMERO ES POSITIVO")

    } else if (numero < 0) {
        println("NUMERO ES NEGATIVO")

    } else {
        println("NUMERO ES NEUTRO")
    }
*/

    // WHEN  -> Match - Switch
/*
    println(""""
        INGRESE UNA OPCION
        1. SUMA
        2. RESTA
        3. MULTIPLICACION
        4. DIVISION
        """".trimMargin())

    var op = readln().toInt()

    when (op){
        1 -> {
            println("VAMOS A HACER UNA SUMA")
            println("OPERACION SUMA")

        }
        2 -> {
            println("VAMOS A HACER UNA RESTA")
            println("OPERACION RESTA")
        }
        3->{
            println("VAMOS A HACER UNA MULTIPLICACION")
            println("OPERACION MULTIPLICACION")
        }
        4 ->{
            println("VAMOS A HACER UNA DIVISION")
            println("OPERACION DIVISION")
        }
        else -> println("operacion no existe")
        }
*/


    // CICLOS

    /*
    for(i in 1 .. 100 ){
        println(i)
    }
*/

    /*
    for(i in 1 .. 100 step 3 ){
        println(i)
    }
*/
/*
    for(i in 100 downTo  1 step 2 ){
        println(i)
    }
*/













}