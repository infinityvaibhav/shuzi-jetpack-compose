package com.example.shz.presentation.viewmodel

import androidx.lifecycle.ViewModel
import com.example.shz.data.model.GameUiState
import com.example.shz.data.model.Option
import com.example.shz.data.repository.ShuziRepository
import com.example.shz.data.speech.SpeechEngine
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update

class GameViewModel(
    private val speechEngine: SpeechEngine,
    val totalQuestions: Int = 10
): ViewModel() {
    private val _uiState = MutableStateFlow(GameUiState())

    val uiState: StateFlow<GameUiState> = _uiState

    init {
        startGame()
    }

    private fun startGame() {
        val option = ShuziRepository.randomOption()

        _uiState.value = GameUiState(
            currentOption = option,
            options = generateOptions(correct = option)
        )
    }

    private fun generateOptions(correct: Option): List<Option> {
        val wrong = mutableSetOf<Option>()

        while (wrong.size < 3) {
            val random: Option = ShuziRepository.randomOption()
            if (random != correct) wrong.add(random)
        }

        return (wrong + correct).shuffled()
    }

    fun selectOption(selected: Option) {
        val state = _uiState.value
        val correct = state.currentOption
        var newScore = state.score

        // Check if answer is correct, increase the score
        if (selected == correct) newScore++

        //Is the game over
        if (state.currentQuestion >= totalQuestions) {
            //Game Over
            _uiState.update {
                it.copy(
                    score = newScore,
                    isGameOver = true
                )
            }
        } else {
            // Game is not over
            val next = ShuziRepository.randomOption()
            _uiState.update {
                it.copy(
                    score = newScore,
                    currentQuestion = it.currentQuestion + 1,
                    currentOption = next,
                    options = generateOptions(next)
                )
            }
        }
    }

    fun resetGame() {
        startGame()
    }

    fun playAudio(text: String) {
        speechEngine.speakChines(text)
    }

    override fun onCleared() {
        speechEngine.shutdown()
    }
}