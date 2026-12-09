package com.mif.mahmoudcv

import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.view.animation.PathInterpolator
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        val splashScreen = installSplashScreen()
        super.onCreate(savedInstanceState)
        ContextProvider.initialize(this)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(Color.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.dark(Color.TRANSPARENT)
        )
        // Opening: the badge lifts a little and fades while the canvas dissolves into the first screen.
        splashScreen.setOnExitAnimationListener { provider ->
            val easeOut = PathInterpolator(0.2f, 0f, 0f, 1f)
            val icon: View = provider.iconView
            icon.animate().scaleX(1.12f).scaleY(1.12f).alpha(0f)
                .setDuration(EXIT_MS).setInterpolator(easeOut).start()
            provider.view.animate().alpha(0f)
                .setStartDelay(EXIT_MS / 4).setDuration(EXIT_MS).setInterpolator(easeOut)
                .withEndAction { provider.remove() }.start()
        }
        setContent { App() }
    }

    private companion object {
        const val EXIT_MS = 280L
    }
}
