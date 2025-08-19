package com.kodebug.voicecommand.presentation

import android.Manifest
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.kodebug.voicecommand.presentation.viewModel.VoiceViewModel

@Composable
fun VoiceApp(
    viewModel: VoiceViewModel = hiltViewModel()
) {
    val requestPerms = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestMultiplePermissions()
    ) { }

    LaunchedEffect(Unit) {
        requestPerms.launch(
            arrayOf(
                Manifest.permission.CAMERA,
                Manifest.permission.CALL_PHONE
            )
        )
    }

    var input by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            Text(
                "Voice Command Demo",
                style = MaterialTheme.typography.titleLarge,
                modifier = Modifier.padding(16.dp)
            )
        }
    ) { p ->

        val commandsList = listOf("open camera", "flash on", "flash off", "flash toggle", "call 100")

        Column(
            Modifier
                .padding(p)
                .padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                commandsList.forEach { cmd ->
                    AssistChip(onClick = { viewModel.handle(cmd) }, label = { Text(cmd) })
                }
            }
            OutlinedTextField(
                value = input,
                onValueChange = { input = it },
                label = { Text("Type a command") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
            Button(onClick = { viewModel.handle(input) }, modifier = Modifier.fillMaxWidth()) { Text("Run") }

            viewModel.lastMessage?.let { Text(it, style = MaterialTheme.typography.bodyLarge) }
            HorizontalDivider()
            Text("Next step: plug in SpeechRecognizer here for real voice.")
        }
    }
}