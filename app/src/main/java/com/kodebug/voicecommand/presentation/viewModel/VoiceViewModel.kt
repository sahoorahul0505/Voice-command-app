package com.kodebug.voicecommand.presentation.viewModel

import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.kodebug.voicecommand.domain.CommandParser
import com.kodebug.voicecommand.domain.model.Command
import com.kodebug.voicecommand.domain.repository.SystemControlRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject


@HiltViewModel
class VoiceViewModel @Inject constructor(
    private val repo: SystemControlRepository,
    @ApplicationContext private val app: Context
) : ViewModel() {

    var lastMessage by mutableStateOf<String?>(null)
        private set

    var torchOn by mutableStateOf(false)
        private set

    fun handle(raw: String) {
        val cmd = CommandParser.parse(raw)
        when (cmd) {
            is Command.OpenCamera -> {
                repo.openCamera(app)
                lastMessage = "Opening camera"
            }
            is Command.Call -> {
                val res = repo.callNumber(app, cmd.number)
                lastMessage = res.fold({ "Calling ${cmd.number}" }, { "Call failed: ${it.message}" })
            }

            is Command.FlashTorch.On -> {
                lastMessage = repo.setTorch(true).fold(
                    { torchOn = true; "Flash ON" },
                    { "Failed: ${it.message}" }
                )
            }
            is Command.FlashTorch.Off -> {
                lastMessage = repo.setTorch(false).fold(
                    { torchOn = false; "Flash OFF" },
                    { "Failed: ${it.message}" }
                )
            }
            is Command.FlashTorch.Toggle -> {
                lastMessage = repo.toggleFlashTorch().fold(
                    { torchOn = it; "Flash ${if (it) "ON" else "OFF"}" },
                    { "Failed: ${it.message}" }
                )
            }
            null -> lastMessage = "Unknown command"
        }
    }
}