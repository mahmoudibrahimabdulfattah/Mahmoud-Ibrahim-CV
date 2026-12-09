package com.mif.mahmoudcv

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.WindowPlacement
import androidx.compose.ui.window.WindowState
import androidx.compose.ui.window.application
import kotlinx.coroutines.delay
import java.awt.Taskbar
import javax.imageio.ImageIO
import mahmoudibrahimcv.composeapp.generated.resources.Res
import mahmoudibrahimcv.composeapp.generated.resources.mk_badge
import org.jetbrains.compose.resources.painterResource

// Same canvas colour as the Android splash_background and the web splash.
private val SplashBackground = Color(0xFF0B1220)

fun main() {
    // `gradlew run` starts a plain JVM, whose Dock icon is Java's; show the MK badge instead.
    if (Taskbar.isTaskbarSupported() && Taskbar.getTaskbar().isSupported(Taskbar.Feature.ICON_IMAGE)) {
        Thread.currentThread().contextClassLoader.getResource("mk_icon.png")?.let { Taskbar.getTaskbar().iconImage = ImageIO.read(it) }
    }
    runApp()
}

private fun runApp(): Unit = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "Mahmoud I. Khalil | CV",
        icon = painterResource(Res.drawable.mk_badge),
        state = WindowState(
            placement = WindowPlacement.Floating,
            size = DpSize(1200.dp, 820.dp)
        )
    ) {
        var showSplash by remember { mutableStateOf(true) }
        LaunchedEffect(Unit) {
            delay(700)
            showSplash = false
        }
        AnimatedContent(showSplash, transitionSpec = { fadeIn() togetherWith fadeOut() }) { splash ->
            if (splash) {
                // The MK badge on the dark canvas, as on the Android, iOS and web launch screens.
                Box(Modifier.fillMaxSize().background(SplashBackground), contentAlignment = Alignment.Center) {
                    Image(painterResource(Res.drawable.mk_badge), contentDescription = null, modifier = Modifier.size(96.dp))
                }
            } else {
                App()
            }
        }
    }
}
