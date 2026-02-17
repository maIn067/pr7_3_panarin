import java.lang.NumberFormatException

fun main(){
    try{
        println("Введите х: ")
        var x = readln().toInt()
        println("Введите Y: ")
        var y = readln().toInt()
        println("Введите номер графика (а - d)")
        var varin = readln()
        var res = when (varin) {
            "a" -> when{
                x in -3..1 && y in -1..1 -> "Принадлежит области а"
                else -> "Не принадлежит области а"
            }
            "b" -> when{
                x in -1..1 && y in -2..2 -> "Принадлежит области b"
                else -> "Не принадлежит области b"
            }
            "c" -> when{
                x in -1..1 && y in -1..2 -> "Принадлежит области c"
                else -> "Не принадлежит области c"
            }
            "d" -> when{
                x in -2..1 && y in -2..1 -> "Принадлежит области d"
                else -> "Не принадлежит области d"
            }else -> "Ошибка"
        }

        println("$res")


    }catch(e: NumberFormatException){
        println("Введен не тот тип данных, который ожидался")
    }
}