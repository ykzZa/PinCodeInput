package dev.ykzza.pincodeinput.pincode

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.innerShadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun CodeDigit(
    digit: String,
    isFilled: Boolean,
    filledColor: Color,
    unfilledColor: Color,
    modifier: Modifier = Modifier
) {
    val backgroundColor by animateColorAsState(
        targetValue = if (isFilled) filledColor else unfilledColor
    )
    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
            .background(
                color = backgroundColor,
                shape = RoundedCornerShape(8.dp)
            )
            .innerShadow(
                shape = RoundedCornerShape(8.dp),
                block = {
                    radius = 7f
                    spread = 0f
                    alpha = 0.35f
                }
            )
    ) {
        AnimatedContent(
            targetState = digit,
            contentKey = { it },
            transitionSpec = {
                (scaleIn() + fadeIn()).togetherWith(
                    (scaleOut() + fadeOut())
                )
            }
        ) { state ->
            Text(
                text = state,
                fontWeight = FontWeight.Bold,
                fontSize = 32.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .matchParentSize()
            )
        }
    }
}