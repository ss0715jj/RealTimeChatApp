package com.jinyou.realtimechat

import androidx.compose.runtime.Composable
import androidx.compose.runtime.Stable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import kotlinx.coroutines.CoroutineScope

@Stable
data class RtcAppState(
    val controller: NavHostController,
    val scope: CoroutineScope,
)

@Composable
fun rememberRtcAppState(
    controller: NavHostController = rememberNavController(),
    scope: CoroutineScope = rememberCoroutineScope(),
): RtcAppState {
    return remember(controller, scope) {
        RtcAppState(
            controller = controller,
            scope = scope,
        )
    }
}