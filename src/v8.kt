fun main(){
    try{
        println("Введите коэффициент а (а не равен 0):")
        val a = readln().toDouble()
        if (a == 0.0){
            println("Ошибка: а не может быть равен 0")
            return
        }
        println("Введите коэффициент b:")
        val b = readln().toDouble()
        println("Введите коэффициент c:")
        val c = readln().toDouble()
        val x0 = -b / (2 * a)
        val y0 = a * x0 * x0 + b * x0 + c
        println("Вершина параболы: ($x0, $y0)")

    }catch(e: NumberFormatException){
        println("Введен не тот тип данных, который ожидался")
    }
}