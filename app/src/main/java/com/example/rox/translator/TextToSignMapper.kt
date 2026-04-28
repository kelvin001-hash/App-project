package com.example.rox.translator

object TextToSignMapper {

    fun map(text: String): List<String> {
        return when (text.lowercase()) {
            "hello" -> listOf("HELLO_SIGN")
            "thank you" -> listOf("THANK_YOU")
            else -> listOf("UNKNOWN")
        }
    }
}