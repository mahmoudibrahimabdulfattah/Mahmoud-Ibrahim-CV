package com.mif.mahmoudcv

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.CubicBezierEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.ComposeUIViewController
import kotlinx.coroutines.launch
import kotlinx.coroutines.coroutineScope
import mahmoudibrahimcv.composeapp.generated.resources.Res
import mahmoudibrahimcv.composeapp.generated.resources.mk_badge
import org.jetbrains.compose.resources.vectorResource
import com.mif.mahmoudcv.theme.DarkBackground

fun MainViewController() = ComposeUIViewController {
    Box(Modifier.fillMaxSize()) {
        App()
        LaunchHandoff()
    }
}

// Continues the static launch screen (same badge, size and canvas), then plays the same exit as Android.
@androidx.compose.runtime.Composable
private fun LaunchHandoff() {
    var done by remember { mutableStateOf(false) }
    if (done) return
    val badge = remember { Animatable(0f) }
    val canvas = remember { Animatable(1f) }
    LaunchedEffect(Unit) {
        val easeOut = CubicBezierEasing(0.2f, 0f, 0f, 1f)
        coroutineScope {
            launch { badge.animateTo(1f, tween(280, easing = easeOut)) }
            launch { canvas.animateTo(0f, tween(280, delayMillis = 70, easing = easeOut)) }
        }
        done = true
    }
    Box(
        Modifier.fillMaxSize().graphicsLayer { alpha = canvas.value }.background(DarkBackground),
        contentAlignment = Alignment.Center
    ) {
        Image(
            imageVector = vectorResource(Res.drawable.mk_badge),
            contentDescription = null,
            modifier = Modifier.size(120.dp).graphicsLayer {
                val s = 1f + 0.12f * badge.value
                scaleX = s; scaleY = s; alpha = 1f - badge.value
            }
        )
    }
}
