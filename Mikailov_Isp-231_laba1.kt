fun main(){             // 1 задание
    println("Ваша любимая игра ?")
    var game= readln()
    println("Ваша любимая игра $game")

    println("Ваша любимая цифра ?")
    var num= readln()
    println("Ваша любимая цифра $num")

    println("Введите значение числа пи")
    var pi= readln()
    println("Значение числа пи $pi")

    println("Ваша любимая буква алфавита ?")
    var alb= readln()
    println("Ваша любимая буква алфавита $alb")


    // 2 задание
    println("Введите значение числа пи")
    var p6= readln()
    println("Значение числа пи $p6")

    // 3 задание
    val pi23 = 3.140
    val rad = 5
    println("площадь круга = ${pi23 * rad * rad}")


    // 4 ЗАДАНИЕ
    println("Введите ваше имя")
    var name = readln()

    println("Введите нынешний год")
    var b = readln().toInt()

    println("Введите год вашего рождения")
    var year = readln().toInt()

    println("${name} вам ${b - year} лет")



    //задание5
    println("Введите первое число")
    var num1 = readln().toInt()

    println("Введите второе число")
    var num2 = readln().toInt()

    println("${num1} - ${num2} = ${num1-num2}")
    println("${num1} * ${num2} = ${num1*num2}")

    //задание 6
    println("Введите число")
    var number = readln().toInt()
    val sum = number / 100 + (number / 10) % 10 + number % 10
    println("${number} - ${sum}")



    //7задание
    val strokarazdilitel = readln()
    val number1 = readln()
    val number2 = readln()
    val number3 = readln()
    println("$number1 $strokarazdilitel $number2 $strokarazdilitel $number3")


    //8задание
    println("Введите первое число")
    val nomer1 = readln().toInt()
    val nomer2 = nomer1 + 1
    val nomer3 = nomer1 + 2
    println(nomer1)
    println(nomer2)
    println(nomer3)

    //Задание9
    println("Введите трехзначное число")
    val chislo = readln().toInt()
    val cifra1 = chislo % 10
    val cifra2 = (chislo / 10) % 10
    val cifra3 = chislo / 100
    val myau = cifra1 * 100 + cifra2 * 10 + cifra3
    println(myau)



    //задание10
    println("Введите число")
    val c = readln().toInt()
    val z = (c / 100) % 10
    println(z)



}


