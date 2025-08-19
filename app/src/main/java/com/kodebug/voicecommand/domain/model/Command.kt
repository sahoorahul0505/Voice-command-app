package com.kodebug.voicecommand.domain.model

sealed class Command {
    data object OpenCamera : Command()
    data class Call(val number: String) : Command()

    sealed class FlashTorch : Command() {
        data object On : FlashTorch()
        data object Off : FlashTorch()
        data object Toggle : FlashTorch()
    }
}
