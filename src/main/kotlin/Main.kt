package ru.netology

val time = 51745

fun main() {
    val minutes = time / 60
    val hours = time / 3600

    when (time) {
        in 0..60 -> println("был(а) только что")

        in 61..3599 -> println("был(а) $minutes ${minuteWord(minutes)} назад")

        in 3600..86399 -> println("был(а) $hours ${hourWord(hours)} назад")

        in 86400..172799 -> println("был(а) вчера")

        in 172800..259199 -> println("был(а) позавчера")

        else -> println("был(а) давно")
    }
}
// функция для вычисления правильного слова для минут
// при выведении на экран вызывается функция в которую отправляется значение минут
// вычесления происходят благодаря остатку от деления которое и означет последнюю цифру в числе
fun minuteWord(value: Int): String {
    return when {
        value % 100 in 11..14 -> "минут"
        value % 10 == 1 -> "минуту"
        value % 10 in 2..4 -> "минуты"
        else -> "минут"
    }
}
// так же как и с минутами
// с 11 до 14 оставил так как вычисления для 5 или 20 были бы длиньше чем оставить такое же вычисление
fun hourWord(value: Int): String {
    return when {
        value % 100 in 11..14 -> "часов"
        value % 10 == 1 -> "час"
        value % 10 in 2..4 -> "часа"
        else -> "часов"
    }
}