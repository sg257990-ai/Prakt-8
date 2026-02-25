fun main() {
    var calls = Array(2) { Phone() }
    println("Введите данные для звонков:" + "-".repeat(2))
    for (i in 0 until 2) {
        println("Звонок ${i + 1}:")
        println("Номер телефона - ")
        calls[i].phonenumber = readln()
        println("Дата разговора:")
        calls[i].calldate = readln()
        println("Продолжительность:")
        calls[i].time = readln()!!.toInt()
        println("Код города:")
        calls[i].citycode = readln()!!.toInt()
        println("Звонок добавлен")
    }
    println("Результаты:")
    println("-".repeat(2))
    for (i in 0 until 2) {
        calls[i].printCallInfo(i)
    }
}