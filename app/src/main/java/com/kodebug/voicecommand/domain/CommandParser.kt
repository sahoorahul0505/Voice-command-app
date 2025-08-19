package com.kodebug.voicecommand.domain

import com.kodebug.voicecommand.domain.model.Command

object CommandParser {
    fun parse(input: String): Command? {
        val stream = input.lowercase().trim()
        return when {
            stream in setOf("open camera","camera","take photo") -> Command.OpenCamera
            stream in setOf("flash on","torch on","light on") -> Command.FlashTorch.On
            stream in setOf("flash off","torch off","light off") -> Command.FlashTorch.Off
            stream in setOf("flash toggle","torch toggle","light toggle","toggle flash") -> Command.FlashTorch.Toggle
            stream.startsWith("call ") -> {
                val num = stream.removePrefix("call ").filter { it.isDigit() || it == '+' }
                if (num.isNotEmpty()) Command.Call(num) else null
            }
            else -> null
        }
    }
}