package com.example.shz.data.model

data class GameUiState(
    val currentOption: Option? = null,
    val options: List<Option> = emptyList(),
    val currentQuestion: Int = 1,
    val score: Int = 0,
    val isGameOver: Boolean = false
)
