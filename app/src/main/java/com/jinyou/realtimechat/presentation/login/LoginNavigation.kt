package com.jinyou.realtimechat.presentation.login

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import kotlinx.serialization.Serializable

@Serializable data object LoginRoute

fun NavGraphBuilder.loginScreen() {
    composable<LoginRoute> {
        LoginRoute()
    }
}