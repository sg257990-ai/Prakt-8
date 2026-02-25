import java.time.LocalDate

class Phone {
    var phonenumber: String = " "
    var calldate: String = " "
    var time: Int = 0
    var citycode: Int = 0

fun GetCallType(): String {
    return when {
        time < 5 -> "Короткий звонок"
        time < 15 -> "Средний звонок"
        else -> "Длинный"
    }
}
fun GetCallCost(): Int {
 return time * 2
}
fun printCallInfo(index: Int) {
  println("Звонок ${index + 1}:")
  println("Номер телефона: $phonenumber")
  println("Дата разговора: $calldate")
  println("Длительность: $time")
  println("Код города: $citycode")
  println("Тип звонка: ${GetCallType()}")
  println("Стоимость: ${GetCallCost()}")
  }
}


