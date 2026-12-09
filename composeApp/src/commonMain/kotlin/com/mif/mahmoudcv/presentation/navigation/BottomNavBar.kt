package com.mif.mahmoudcv.presentation.navigation

import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.layout.heightIn
import androidx.compose.ui.semantics.Role
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState
import org.jetbrains.compose.resources.painterResource
import androidx.compose.ui.draw.clip
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.clickable
import mahmoudibrahimcv.composeapp.generated.resources.mk_badge
import mahmoudibrahimcv.composeapp.generated.resources.Res
import androidx.compose.foundation.Image
import com.mif.mahmoudcv.theme.AppColors
import com.mif.mahmoudcv.util.AppPlatform
import com.mif.mahmoudcv.util.currentPlatform

@Composable
fun BottomNavBar(
    navController: NavController,
    modifier: Modifier = Modifier
) {
    if (currentPlatform() == AppPlatform.IOS) {
        IosTabBar(navController = navController, modifier = modifier)
    } else {
        MaterialBottomBar(navController = navController, modifier = modifier)
    }
}

@Composable
private fun MaterialBottomBar(
    navController: NavController,
    modifier: Modifier = Modifier
) {
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    NavigationBar(
        modifier = modifier,
        containerColor = MaterialTheme.colorScheme.surface,
        contentColor = MaterialTheme.colorScheme.onSurface,
        windowInsets = WindowInsets.navigationBars
    ) {
        Screen.entries.forEach { screen ->
            val selected = currentRoute == screen.route
            val localizedTitle = screen.title()

            NavigationBarItem(
                selected = selected,
                onClick = { navController.select(screen, selected) },
                icon = {
                    Icon(
                        painter = painterResource(if (selected) screen.selectedIcon else screen.icon),
                        contentDescription = null
                    )
                },
                label = {
                    Text(
                        text = localizedTitle,
                        style = MaterialTheme.typography.labelSmall,
                        maxLines = 1
                    )
                },
                alwaysShowLabel = true,
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = AppColors.signal,
                    selectedTextColor = AppColors.signal,
                    indicatorColor = MaterialTheme.colorScheme.primaryContainer,
                    unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                    unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                )
            )
        }
    }
}

@Composable
private fun IosTabBar(
    navController: NavController,
    modifier: Modifier = Modifier
) {
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    Surface(
        modifier = modifier.fillMaxWidth(),
        color = MaterialTheme.colorScheme.surface
    ) {
        Column(modifier = Modifier.navigationBarsPadding()) {
            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
            Row(modifier = Modifier.fillMaxWidth()) {
                Screen.entries.forEach { screen ->
                    val selected = currentRoute == screen.route
                    val localizedTitle = screen.title()
                    val color = if (selected) AppColors.signal
                    else MaterialTheme.colorScheme.onSurfaceVariant

                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .selectable(selected = selected, role = Role.Tab) { navController.select(screen, selected) }
                            .heightIn(min = 56.dp)
                            .padding(vertical = 8.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(
                            painter = painterResource(if (selected) screen.selectedIcon else screen.icon),
                            contentDescription = null,
                            tint = color,
                            modifier = Modifier.size(21.dp)
                        )
                        Spacer(modifier = Modifier.size(3.dp))
                        Text(
                            text = localizedTitle,
                            color = color,
                            style = MaterialTheme.typography.labelSmall,
                            maxLines = 1
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun AppNavigationRail(
    navController: NavController,
    modifier: Modifier = Modifier
) {
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    NavigationRail(
        modifier = modifier,
        containerColor = MaterialTheme.colorScheme.surface,
        header = {
            // Same MK badge as the launch screens.
            Image(
                painter = painterResource(Res.drawable.mk_badge),
                contentDescription = "Mahmoud I. Khalil, home",
                modifier = Modifier
                    .padding(vertical = 20.dp)
                    .size(40.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .clickable(role = Role.Button) { navController.goHome() }
            )
        }
    ) {
        Screen.entries.forEach { screen ->
            val selected = currentRoute == screen.route
            val localizedTitle = screen.title()
            NavigationRailItem(
                selected = selected,
                onClick = { navController.select(screen, selected) },
                icon = {
                    Icon(
                        painter = painterResource(if (selected) screen.selectedIcon else screen.icon),
                        contentDescription = null
                    )
                },
                label = { Text(localizedTitle, maxLines = 1) }
            )
        }
    }
}

/** Like the website's logo: back to Work at the top, with other tabs reset. */
private fun NavController.goHome() {
    navigate(Screen.Work.route) {
        popUpTo(graph.id) { inclusive = true }
    }
}

private fun NavController.select(screen: Screen, alreadySelected: Boolean) {
    if (!alreadySelected) {
        navigate(screen.route) {
            popUpTo(graph.startDestinationId) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }
}
