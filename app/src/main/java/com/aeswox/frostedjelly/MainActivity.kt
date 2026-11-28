package com.aeswox.frostedjelly

import android.content.SharedPreferences
import android.os.Bundle
import android.view.Window
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.zIndex
import androidx.core.view.WindowCompat
import com.aeswox.frostedjelly.core.components.FrostedBottomNavigation
import com.aeswox.frostedjelly.core.theme.FrostedJellyTheme
import com.aeswox.frostedjelly.core.theme.FrostedSpacing
import dev.chrisbanes.haze.HazeState
import dev.chrisbanes.haze.hazeSource

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val preferences = getSharedPreferences("frosted_jelly_settings", MODE_PRIVATE)

        setContent {
            FrostedJellyApp(window, preferences)
        }
    }
}

@Composable
private fun FrostedJellyApp(window: Window, preferences: SharedPreferences) {
    val systemDarkTheme = isSystemInDarkTheme()
    var darkTheme by rememberSaveable {
        mutableStateOf(preferences.getBoolean("dark_mode", systemDarkTheme))
    }
    var showSettings by rememberSaveable { mutableStateOf(false) }
    var currentTab by rememberSaveable { mutableIntStateOf(0) }
    var libraryDetailsVisible by remember { mutableStateOf(false) }
    val hazeState = remember { HazeState() }

    LaunchedEffect(darkTheme) {
        WindowCompat.getInsetsController(window, window.decorView).apply {
            isAppearanceLightStatusBars = !darkTheme
            isAppearanceLightNavigationBars = !darkTheme
        }
    }

    BackHandler(enabled = !libraryDetailsVisible && (showSettings || currentTab != 0)) {
        if (showSettings) {
            showSettings = false
        } else {
            currentTab = 0
        }
    }

    FrostedJellyTheme(darkTheme = darkTheme) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background),
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .zIndex(if (libraryDetailsVisible) 2f else 0f)
                    .hazeSource(state = hazeState),
            ) {
                if (showSettings) {
                    SettingsScreen(
                        darkTheme = darkTheme,
                        onDarkModeChange = { enabled ->
                            darkTheme = enabled
                            preferences.edit().putBoolean("dark_mode", enabled).apply()
                        },
                    )
                } else {
                    AnimatedContent(
                        targetState = currentTab,
                        transitionSpec = {
                            val direction = if (targetState > initialState) 1 else -1
                            val slideSpec = spring<IntOffset>(
                                dampingRatio = Spring.DampingRatioNoBouncy,
                                stiffness = Spring.StiffnessMediumLow,
                            )
                            (
                                fadeIn(tween(200)) +
                                    slideInHorizontally(
                                        animationSpec = slideSpec,
                                    ) { width -> direction * width }
                                ) togetherWith (
                                fadeOut(tween(180)) +
                                    slideOutHorizontally(
                                        animationSpec = slideSpec,
                                    ) { width -> -direction * width }
                                )
                        },
                        label = "mainTabTransition",
                    ) { tab ->
                        when (tab) {
                            0 -> HomeScreen(onOpenSettings = { showSettings = true })
                            1 -> LibraryScreen(
                                onDetailsVisibilityChanged = { libraryDetailsVisible = it },
                            )
                            else -> IconsScreen()
                        }
                    }
                }
            }

            AnimatedVisibility(
                visible = !showSettings && !libraryDetailsVisible,
                modifier = Modifier.align(Alignment.BottomCenter),
                enter = slideInVertically(
                    initialOffsetY = { height -> height / 2 },
                    animationSpec = spring(
                        dampingRatio = Spring.DampingRatioMediumBouncy,
                        stiffness = Spring.StiffnessLow,
                    ),
                ) + fadeIn(
                    animationSpec = spring(
                        dampingRatio = Spring.DampingRatioMediumBouncy,
                        stiffness = Spring.StiffnessLow,
                    ),
                ),
                exit = slideOutVertically(
                    targetOffsetY = { height -> height },
                    animationSpec = spring(
                        dampingRatio = Spring.DampingRatioNoBouncy,
                        stiffness = Spring.StiffnessLow,
                    ),
                ) + fadeOut(
                    animationSpec = spring(
                        dampingRatio = Spring.DampingRatioNoBouncy,
                        stiffness = Spring.StiffnessLow,
                    ),
                ),
            ) {
                FrostedBottomNavigation(
                    currentTab = currentTab,
                    onTabSelected = { currentTab = it },
                    hazeState = hazeState,
                    modifier = Modifier
                        .windowInsetsPadding(WindowInsets.navigationBars)
                        .padding(
                            start = FrostedSpacing.pageGutter,
                            end = FrostedSpacing.pageGutter,
                            bottom = FrostedSpacing.sm,
                        ),
                )
            }
        }
    }
}
