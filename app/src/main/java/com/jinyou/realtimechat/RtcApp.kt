package com.jinyou.realtimechat

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun RtcApp(
    appState: RtcAppState,
    modifier: Modifier = Modifier,
) {
    Surface {
        Box(
            modifier = modifier
                .fillMaxSize()
        ) {
            RtcNavHost(
                appState = appState
            )
        }
    }
}