package dev.ykzza.pincodeinput.pincode

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
fun PinCodeInputScreen(
    modifier: Modifier = Modifier,
    viewModel: PinCodeViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    Box(
        modifier = modifier
            .fillMaxSize()
    ) {
        PinCodeInput(
            codeInput = state.inputCode,
            awaitCodeSize = 5,
            onCodeInput = {
                viewModel.onValueChange(it)
            },
            modifier = Modifier
                .align(Alignment.Center)
        )
    }
}