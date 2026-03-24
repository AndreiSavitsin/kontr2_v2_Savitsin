import kotlinx.coroutines.*
import java.lang.NumberFormatException
fun main() = runBlocking{
    try{
    val insects = Array(3){i -> Insect("", 0.0, "", "", "")}
    for (i in 0..2)
    {
        println("Насекомое ${i+1}")

        println("Введите название:")
        var name = readln()

        println("Введите скорость (км/ч):")
        var speed = readln()!!.toDouble()
        while (speed < 1.0)
        {
            println("Скорость не может быть <1")
            println("Введите скорость (км/ч):")
            speed = readln()!!.toDouble()
        }

        println("Введите окрас:")
        var color = readln()

        println("Введите пищу:")
        var food = readln()

        println("Введите среду обитания:")
        var habitat = readln()

        insects[i] = Insect(name, speed, color, food, habitat)
        println()
    }

    println("Введите количество запусков:")
    var n = readln()!!.toInt()
    while (n < 1)
    {
        println("Значение не может быть <1")
        println("Введите количество запусков:")
        n = readln()!!.toInt()
    }

    println("displayInfo() с задержкой 1 секунда")
    for (i in 0..2)
    {
        insects[i].displayInfo()
        delay(1000)
    }

    println("SpeedInsect() $n запуска")
    launch {
        for (i in 1..n)
        {
            for (i in 0..2)
            {
                insects[i].SpeedInsect()
            }
            delay(500)
        }
    }.join()
}catch (e: NumberFormatException)
{
    println("Неверное значение")
}}