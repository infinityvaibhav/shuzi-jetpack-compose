package com.example.shz.data.model

data class GameUiState(
    val currentOption: Option? = null,
    val options: List<Option> = emptyList(),
    val currentQuestion: Int = 1,
    val score: Int = 0,
    val isGameOver: Boolean = false
)

//data class GameUiState(
//    val currentOption: Option? = Option.FOUR,
//    val options: List<Option> = listOf(
//        Option.ONE,
//        Option.TWO,
//        Option.THREE,
//        Option.FOUR,
//    ),
//    val currentQuestion: Int = 1,
//    val score: Int = 0,
//    val isGameOver: Boolean = true
//)

