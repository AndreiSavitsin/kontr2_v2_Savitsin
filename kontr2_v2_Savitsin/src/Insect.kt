import kotlinx.coroutines.*
import  InsectInterface.*
class Insect (
    var name: String,
    var speed: Double,
    var color: String,
    var food: String,
    var habitat: String
) : AbstractInsect()
{
    override fun displayInfo() {
        println("Название насекомого: $name")
        println("Скорость передвижения: $speed")
        println("Окрас: $color")
        println("Используемая пища: $food")
        println("Среда обитания: $habitat")
        println()
    }

    override fun SpeedInsect() {
        when
        {
            speed<3.0 -> println("Название: $name, скорость: $speed, Медленная скорость")
            speed<5.0 -> println("Название: $name, скорость: $speed, Средняя скорость")
            speed<10.0 -> println("Название: $name, скорость: $speed, Быстрая скорость")
            else -> println("Название: $name, скорость: $speed, Очень быстрая скорость")
        }
        println()
    }
}