package com.mif.mahmoudcv.presentation.navigation

import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.mif.mahmoudcv.presentation.screens.AboutScreen
import com.mif.mahmoudcv.presentation.screens.ExperienceScreen
import com.mif.mahmoudcv.presentation.screens.ProjectStoryScreen
import com.mif.mahmoudcv.presentation.screens.SkillsScreen
import com.mif.mahmoudcv.presentation.screens.WorkScreen

@Composable
fun NavGraph(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Work.route,
        modifier = modifier,
        // A plain cross-fade: tabs are peers, so nothing slides in from a side.
        enterTransition = { fadeIn(tween(200)) },
        exitTransition = { fadeOut(tween(200)) },
        popEnterTransition = { fadeIn(tween(200)) },
        popExitTransition = { fadeOut(tween(200)) }
    ) {
        composable(Screen.Work.route) {
            WorkScreen(onOpenProduct = { id -> navController.navigate(StoryRoute.of(id)) })
        }
        composable(Screen.Experience.route) { ExperienceScreen() }
        composable(Screen.Skills.route) { SkillsScreen() }
        composable(Screen.About.route) { AboutScreen() }
        composable(
            route = StoryRoute.PATTERN,
            arguments = listOf(navArgument(StoryRoute.ARG) { type = NavType.IntType })
        ) { entry ->
            ProjectStoryScreen(
                productId = entry.savedStateHandle.get<Int>(StoryRoute.ARG) ?: -1,
                onBack = { navController.popBackStack() }
            )
        }
    }
}
