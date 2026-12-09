package com.mif.mahmoudcv.presentation.navigation

import androidx.compose.runtime.Composable
import com.mif.mahmoudcv.data.Strings
import mahmoudibrahimcv.composeapp.generated.resources.Res
import mahmoudibrahimcv.composeapp.generated.resources.ic_nav_about
import mahmoudibrahimcv.composeapp.generated.resources.ic_nav_about_selected
import mahmoudibrahimcv.composeapp.generated.resources.ic_nav_experience
import mahmoudibrahimcv.composeapp.generated.resources.ic_nav_experience_selected
import mahmoudibrahimcv.composeapp.generated.resources.ic_nav_skills
import mahmoudibrahimcv.composeapp.generated.resources.ic_nav_skills_selected
import mahmoudibrahimcv.composeapp.generated.resources.ic_nav_work
import mahmoudibrahimcv.composeapp.generated.resources.ic_nav_work_selected
import org.jetbrains.compose.resources.DrawableResource

/** The four top-level tabs. Each answers one hiring question. */
enum class Screen(
    val route: String,
    val icon: DrawableResource,
    val selectedIcon: DrawableResource
) {
    Work("work", Res.drawable.ic_nav_work, Res.drawable.ic_nav_work_selected),
    Experience("experience", Res.drawable.ic_nav_experience, Res.drawable.ic_nav_experience_selected),
    Skills("skills", Res.drawable.ic_nav_skills, Res.drawable.ic_nav_skills_selected),
    About("about", Res.drawable.ic_nav_about, Res.drawable.ic_nav_about_selected);

    @Composable
    fun title(): String = when (this) {
        Work -> Strings.navWork()
        Experience -> Strings.navExperience()
        Skills -> Strings.navSkills()
        About -> Strings.navAbout()
    }
}

/** A product story sits one level below Work and hides the tab bar. */
object StoryRoute {
    const val ARG: String = "productId"
    const val PATTERN: String = "story/{$ARG}"
    fun of(productId: Int): String = "story/$productId"
}
