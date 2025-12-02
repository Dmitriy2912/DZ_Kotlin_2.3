package ru.netology

fun main() {
    val itemPrece = 15_000
    val discoin = 100
    val discount2 = 0.05
    val discount3 = 0.99
    // если постоянный покупатель то true, есди обычный то false
    val aregularcustomer = false //true

    val totalPrice = if (itemPrece <= 1000){
        0
    }else if (itemPrece in 1001.. 10_000){
         discoin
    } else {
        (itemPrece * discount2).toInt()
    }
    val totalamount = itemPrece - totalPrice

    val finalPraice = if (aregularcustomer){
        (totalamount * discount3).toInt()
    }else
        totalamount
    println("$finalPraice")

}