fun main(){
    try{
        println("Введите координаты точек: ")
        println("x1: ")
        val x1 = readln().toDouble()
        println("y1: ")
        val y1 = readln().toDouble()
        println("x2: ")
        val x2 = readln().toDouble()
        println("y2: ")
        val y2 = readln().toDouble()
        println("x3: ")
        val x3 = readln().toDouble()
        println("y3: ")
        val y3 = readln().toDouble()
        println("x4: ")
        val x4 = readln().toDouble()
        println("y4: ")
        val y4 = readln().toDouble()

        val dx1 = x2 - x1
        val dy1 = y2 - y1
        val dx2 = x4 - x3
        val dy2 = y4 - y3
        when{
            dx1 * dy2 == dy1 * dx2 ->
                println("Прямые параллельны")
            else ->{
                val x = ((x1 * y2 - y1 * x2) * (x3 - x4) - (x1 - x2) * (x3 * y4 - y3 * x4)) / ((x1 - x2) * (y3 - y4) - (y1 - y2) * (x3 - x4))
                val y = ((x1 * y2 - y1 * x2) * (y3 - y4) - (y1 - y2) * (x3 * y4 - y3 * x4)) / ((x1 - x2) * (y3 - y4) - (y1 - y2) * (x3 - x4))
                println("Пересекаются в точке (${"%.2f".format(x)}); (${"%.2f".format(y)}) ")
            }
        }
    }catch (e: NumberFormatException){
        println("Введен не тот тип данных, который ожидался")
    }

}