package com.mif.mahmoudcv.presentation.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicText
import androidx.compose.foundation.text.TextAutoSize
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.times
import com.mif.mahmoudcv.data.CvDataProvider
import com.mif.mahmoudcv.data.Strings
import com.mif.mahmoudcv.domain.model.Skill
import com.mif.mahmoudcv.presentation.components.CardContainer
import com.mif.mahmoudcv.presentation.components.ChipSpacing
import com.mif.mahmoudcv.presentation.components.ScreenBottomPadding
import com.mif.mahmoudcv.presentation.components.ScreenHorizontalPadding
import com.mif.mahmoudcv.presentation.components.ScreenTitle
import com.mif.mahmoudcv.theme.AppColors
import org.jetbrains.compose.resources.painterResource

@Composable
fun SkillsScreen(modifier: Modifier = Modifier) {
    val groups = CvDataProvider.skillGroups()
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = ScreenHorizontalPadding, end = ScreenHorizontalPadding, bottom = ScreenBottomPadding),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item { ScreenTitle(Strings.sectionSkills(), Strings.sectionSkillsLede()) }
        // The most-used tools get their own labelled group of tiles, so the emphasis is in words and size, not only colour.
        item {
            CardContainer(borderColor = AppColors.signal) {
                CardHeading(Strings.skillMostUsed())
                Spacer(Modifier.height(12.dp))
                // Column count follows width and the user's font size, so labels stay on one line and every tile is the same height.
                BoxWithConstraints {
                    val minTile = 150.dp * LocalDensity.current.fontScale
                    val columns = ((maxWidth + 8.dp) / (minTile + 8.dp)).toInt().coerceIn(1, 3)
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        CvDataProvider.mostUsedSkills.chunked(columns).forEach { row ->
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                row.forEach { SkillTile(it, Modifier.weight(1f)) }
                                repeat(columns - row.size) { Spacer(Modifier.weight(1f)) }
                            }
                        }
                    }
                }
            }
        }
        items(groups, key = { it.name }) { group -> SkillGroupCard(group.name, group.body, group.skills) }
    }
}

@Composable
private fun CardHeading(text: String) {
    Text(
        text,
        style = MaterialTheme.typography.titleSmall,
        fontWeight = FontWeight.ExtraBold,
        color = MaterialTheme.colorScheme.onSurface,
        modifier = Modifier.semantics { heading() }
    )
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun SkillGroupCard(title: String, body: String, skills: List<Skill>) {
    CardContainer {
        CardHeading(title)
        Text(body, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.padding(top = 4.dp))
        Spacer(Modifier.height(10.dp))
        FlowRow(horizontalArrangement = ChipSpacing, verticalArrangement = ChipSpacing) {
            skills.forEach { SkillChip(it) }
        }
    }
}

@Composable
private fun SkillTile(skill: Skill, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(12.dp))
            .background(MaterialTheme.colorScheme.background)
            .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(12.dp))
            .padding(12.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        SkillIcon(skill, 26.dp)
        val style = MaterialTheme.typography.labelLarge
        // One line always: shrinks a little before it would wrap or clip.
        BasicText(
            skill.label,
            style = style.copy(fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSurface),
            maxLines = 1,
            softWrap = false,
            autoSize = TextAutoSize.StepBased(minFontSize = style.fontSize * 0.75f, maxFontSize = style.fontSize)
        )
    }
}

@Composable
private fun SkillChip(skill: Skill) {
    Row(
        modifier = Modifier
            .clip(RoundedCornerShape(8.dp))
            .background(MaterialTheme.colorScheme.background)
            .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(8.dp))
            .padding(horizontal = 10.dp, vertical = 7.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        SkillIcon(skill, 18.dp)
        Text(skill.label, style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}

/** Brand marks keep their own colours; line icons take the app's blue, like the website. */
@Composable
private fun SkillIcon(skill: Skill, size: Dp) {
    val painter = painterResource(skill.icon)
    if (skill.brand) {
        Image(painter, contentDescription = null, modifier = Modifier.size(size))
    } else {
        Icon(painter, contentDescription = null, tint = AppColors.signal, modifier = Modifier.size(size))
    }
}
