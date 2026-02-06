package dev.ykzza.pincodeinput.pincode

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.LocalTextStyle
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp

@Composable
fun PinCodeInput(
    codeInput: String,
    awaitCodeSize: Int,
    onCodeInput: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    BasicTextField(
        value = codeInput,
        onValueChange = {
            onCodeInput(it)
        },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword),
        cursorBrush = SolidColor(Color.Transparent),
        textStyle = LocalTextStyle.current.copy(color = Color.Transparent),
        decorationBox = {
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp)
            ) {
                repeat(awaitCodeSize) { index ->
                    val digit = codeInput.getOrElse(index) {
                        ' '
                    }.toString()
                    val isFocused = index == codeInput.length
                    CodeDigit(
                        digit = digit,
                        isFilled = isFocused,
                        filledColor = Color(0xFF00BCD4),
                        unfilledColor = Color.White,
                        modifier = Modifier
                            .weight(1f)
                            .aspectRatio(1f)
                    )
                }
            }
        },
        modifier = modifier
    )
}