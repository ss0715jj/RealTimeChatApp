package com.jinyou.realtimechat

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import com.jinyou.realtimechat.presentation.login.LoginRoute
import com.jinyou.realtimechat.presentation.login.loginScreen

@Composable
fun RtcNavHost(
    appState: RtcAppState,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = appState.controller,
        startDestination = LoginRoute,
        modifier = modifier
    ) {
        loginScreen()
    }
}