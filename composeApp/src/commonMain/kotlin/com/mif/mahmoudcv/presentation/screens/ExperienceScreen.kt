package com.mif.mahmoudcv.presentation.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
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
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDirection
import androidx.compose.ui.unit.dp
import com.mif.mahmoudcv.data.CvDataProvider
import com.mif.mahmoudcv.data.Strings
import com.mif.mahmoudcv.domain.model.Experience
import com.mif.mahmoudcv.domain.model.JobType
import com.mif.mahmoudcv.presentation.components.BulletPoint
import com.mif.mahmoudcv.presentation.components.CardContainer
import com.mif.mahmoudcv.presentation.components.CertificatesSection
import com.mif.mahmoudcv.presentation.components.EducationCard
import com.mif.mahmoudcv.presentation.components.ChipSpacing
import com.mif.mahmoudcv.presentation.components.ScreenBottomPadding
import com.mif.mahmoudcv.presentation.components.ScreenHorizontalPadding
import com.mif.mahmoudcv.presentation.components.ScreenTitle
import com.mif.mahmoudcv.presentation.components.SectionHeader
import com.mif.mahmoudcv.presentation.components.TagPill
import com.mif.mahmoudcv.theme.AppColors
import mahmoudibrahimcv.composeapp.generated.resources.Res
import mahmoudibrahimcv.composeapp.generated.resources.logo_ispace
import mahmoudibrahimcv.composeapp.generated.resources.logo_spirit
import mahmoudibrahimcv.composeapp.generated.resources.logo_telecom_egypt
import mahmoudibrahimcv.composeapp.generated.resources.logo_weightwatchers
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.painterResource

private const val BULLETS_SHOWN: Int = 2

/** Roles newest first, then education and certificates, so the whole record sits in one place. */
@Composable
fun ExperienceScreen(modifier: Modifier = Modifier) {
    val roles: List<Experience> = CvDataProvider.experiences()
    BoxWithConstraints(modifier = modifier.fillMaxSize()) {
        // Same breakpoint as the navigation rail: wide windows get a dialog, phones a bottom sheet.
        val wide = maxWidth >= 840.dp
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(start = ScreenHorizontalPadding, end = ScreenHorizontalPadding, bottom = ScreenBottomPadding),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item { ScreenTitle(Strings.sectionExperience()) }
            items(roles, key = { it.id }) { RoleCard(it) }
            item {
                SectionHeader(Strings.sectionEducation())
                EducationCard()
            }
            item {
                SectionHeader(Strings.sectionCertificates())
                CertificatesSection(wide = wide)
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun RoleCard(role: Experience) {
    var expanded by rememberSaveable(role.id) { mutableStateOf(false) }
    val hidden: Int = role.responsibilities.size - BULLETS_SHOWN
    CardContainer {
        Row(verticalAlignment = Alignment.Top) {
            companyLogo(role.company)?.let {
                Image(
                    painterResource(it), null,
                    contentScale = ContentScale.Fit,
                    modifier = Modifier.size(40.dp).clip(RoundedCornerShape(10.dp)).background(Color.White).padding(4.dp)
                )
                Spacer(Modifier.width(12.dp))
            }
            Column(Modifier.weight(1f).semantics(mergeDescendants = true) {}) {
                Text(
                    role.title,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.ExtraBold,
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.semantics { heading() }
                )
                Text(role.company, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Text(role.location, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
        Spacer(Modifier.height(10.dp))
        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = ChipSpacing, itemVerticalAlignment = Alignment.CenterVertically) {
            Text(
                "${role.startDate} – ${role.endDate}",
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.Bold,
                color = AppColors.signal
            )
            TagPill(role.platforms)
            TagPill(jobTypeLabel(role.jobType))
        }
        Spacer(Modifier.height(10.dp))
        val shown: List<String> = if (expanded) role.responsibilities else role.responsibilities.take(BULLETS_SHOWN)
        shown.forEach { BulletPoint(it) }
        if (hidden > 0) {
            TextButton(onClick = { expanded = !expanded }, modifier = Modifier.heightIn(min = 48.dp)) {
                Text(
                    if (expanded) Strings.showLess() else Strings.showMore(hidden),
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.Bold,
                    color = AppColors.signal
                )
            }
        }
    }
}

@Composable
private fun jobTypeLabel(type: JobType): String = when (type) {
    JobType.FULL_TIME -> Strings.jobFullTime()
    JobType.PART_TIME -> Strings.jobPartTime()
    JobType.CONTRACT -> Strings.jobContract()
    JobType.INTERN -> Strings.jobIntern()
}

private fun companyLogo(company: String): DrawableResource? = when (company) {
    "Telecom Egypt", "TE Data" -> Res.drawable.logo_telecom_egypt
    "WeightWatchers" -> Res.drawable.logo_weightwatchers
    "iSpace Technology" -> Res.drawable.logo_ispace
    "Spirit for Consultancy Services" -> Res.drawable.logo_spirit
    else -> null
}
