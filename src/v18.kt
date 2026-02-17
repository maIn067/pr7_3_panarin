import kotlin.math.sqrt

fun main(){
    try {
        println("Введите сторону равностороннего треугольника: ")
        val side = readln().toDouble()
        if (side <= 0){
            println("Сторона должна быть положительным числом")
            return
        }
        val area = (sqrt(3.0) * side * side) / 4
        val inRadius = (sqrt(3.0) * side) / 6
        val outRadius = (sqrt(3.0) * side) / 3
        println("Сторона треугольника: $side")
        println("Площадь: ${"%.2f".format(area)}")
        println("Радиус вписанной окружности: ${"%.2f".format(inRadius)}")
        println("Радиус описанной окружности: ${"%.2f".format(outRadius)}")
    }catch (e: NumberFormatException){
        println("Введен не тот тип данных, который ожидался")
    }

}