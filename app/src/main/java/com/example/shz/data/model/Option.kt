package com.example.shz.data.model

import java.util.UUID
import kotlin.uuid.Uuid

data class Option(
    val id: String = UUID.randomUUID().toString(),
    val number: Int,
    val chines: String,
    val pinyin: String
) {
    companion object {
        val ONE = Option(
            number = 1,
            chines = "一",
            pinyin = "Yī"
        )
        val TWO = Option(
            number = 2,
            chines = "二",
            pinyin = "Èr"
        )
        val THREE = Option(
            number = 3,
            chines = "三",
            pinyin = "Sān"
        )
        val FOUR = Option(
            number = 4,
            chines = "四",
            pinyin = "Sì"
        )
        val FIVE = Option(
            number = 5,
            chines = "五",
            pinyin = "Wǔ"
        )
    }
}
