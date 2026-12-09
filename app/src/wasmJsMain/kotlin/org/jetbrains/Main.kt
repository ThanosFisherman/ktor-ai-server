package org.jetbrains

import androidx.compose.material.MaterialTheme
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.window.ComposeViewport
import kotlinx.browser.document
import org.jetbrains.chat.ui.ChatScreen

@OptIn(ExperimentalComposeUiApi::class)
fun main() =
    ComposeViewport(document.body!!) {
        MaterialTheme { ChatScreen() }
    }
