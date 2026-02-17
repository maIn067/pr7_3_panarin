import java.lang.NumberFormatException
import kotlin.math.sqrt

fun main(){
    try{
        println("Введите три вещественных числа (длины сторон треугольника):")
        println("a = ")
        val a = readln().toDouble()
        println("b = ")
        val b = readln().toDouble()
        println("c = ")
        val c = readln().toDouble()

         when{
             a <= 0 || b <= 0 || c <= 0 ->
                 println("Стороны треугольника должны быть положительными")
             a + b > c && a + c > b && b + c > a -> {
                 val perimetr = a + b + c
                 val halfper = perimetr / 2
                 val area = sqrt(halfper * (halfper - a) * (halfper - b) * (halfper - c))
                 println("Периметр: ${"%.2f".format(perimetr)}")
                 println("Площадь: ${"%.2f".format(area)}")
             }
             else ->
                 println("Треугольника с такими сторонами не существует")
         }

    }catch (e: NumberFormatException){
        println("Введен не тот тип данных, который ожидался")
    }
}