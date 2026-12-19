package com.example.shz.data.speech

interface SpeechEngine {
    fun speakChines(text: String)
    fun speakEnglish(text: String)
    fun shutdown()
}