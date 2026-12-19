package com.example.shz.data.repository

import com.example.shz.data.model.Option

object ShuziRepository {
    val allOptions: List<Option> = (1..99)
        .map { num ->
            Option(
                number = num,
                chines = chinesFor(num),
                pinyin = pinyinFor(num)
            )
        }

    fun randomOption() = allOptions.randomOrNull() ?: Option.ONE

    fun chinesFor(number: Int): String {
        val digits: List<String> = listOf("一", "二", "三", "四", "五", "六", "七", "八", "九")
        return when {
            number <= 10 -> if (number == 10) "十" else digits[number - 1]
            number < 20 -> "十${digits[number % 10 - 1]}"
            else -> {
                val tens = digits[number / 10 - 1]
                val ones = if (number % 10 == 0) "" else digits[number % 10 - 1]
                "${tens}十${ones}"
            }
        }
    }

    fun pinyinFor(number: Int): String {
        val digits: List<String> = listOf("yī", "èr", "sān", "sì", "wǔ", "liù", "qī", "bā", "jiǔ")
        return when {
            number <= 10 -> if (number == 10) "Shí" else digits[number - 1].replaceFirstChar { it.uppercase() }
            number < 20 -> "Shí ${digits[number % 10 - 1]}"
            else -> {
                val tens = digits[number / 10 - 1].replaceFirstChar { it.uppercase() }
                val ones = if (number % 10 == 0) "" else " ${digits[number % 10 - 1]}"
                "$tens shí$ones"
            }
        }
    }
}