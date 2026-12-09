package com.mif.mahmoudcv.presentation.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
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
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mif.mahmoudcv.data.CvDataProvider
import com.mif.mahmoudcv.data.LocalSettingsManager
import com.mif.mahmoudcv.data.Strings
import com.mif.mahmoudcv.domain.model.Product
import com.mif.mahmoudcv.domain.model.TeamProject
import com.mif.mahmoudcv.presentation.components.PrimaryButton
import com.mif.mahmoudcv.presentation.components.ScreenBottomPadding
import com.mif.mahmoudcv.presentation.components.ScreenHorizontalPadding
import com.mif.mahmoudcv.presentation.components.SecondaryButton
import com.mif.mahmoudcv.presentation.components.SectionHeader
import com.mif.mahmoudcv.presentation.components.SettingsBottomSheet
import com.mif.mahmoudcv.presentation.components.SettingsButton
import com.mif.mahmoudcv.presentation.components.productPoster
import com.mif.mahmoudcv.presentation.components.projectIcon
import com.mif.mahmoudcv.theme.AppColors
import com.mif.mahmoudcv.util.openEmailClient
import mahmoudibrahimcv.composeapp.generated.resources.Res
import mahmoudibrahimcv.composeapp.generated.resources.ic_chevron_forward
import mahmoudibrahimcv.composeapp.generated.resources.ic_document_cv
import mahmoudibrahimcv.composeapp.generated.resources.ic_mail
import mahmoudibrahimcv.composeapp.generated.resources.ic_open_external
import mahmoudibrahimcv.composeapp.generated.resources.ic_play
import mahmoudibrahimcv.composeapp.generated.resources.profile
import org.jetbrains.compose.resources.painterResource

/** Start screen: who he is, two figures, his own apps, then the team work. */
@Composable
fun WorkScreen(onOpenProduct: (Int) -> Unit, modifier: Modifier = Modifier) {
    var showSettings by rememberSaveable { mutableStateOf(false) }
    val uriHandler = LocalUriHandler.current
    val products: List<Product> = CvDataProvider.products()
    val teamProjects: List<TeamProject> = CvDataProvider.teamProjects()

    LazyColumn(
        state = rememberLazyListState(),
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = ScreenHorizontalPadding, end = ScreenHorizontalPadding, bottom = ScreenBottomPadding)
    ) {
        item { IdentityBar(onOpenSettings = { showSettings = true }) }
        item {
            Intro(
                onEmail = { openEmailClient(CvDataProvider.EMAIL) },
                onViewCv = { uriHandler.openUri(CvDataProvider.CV_URL) }
            )
        }
        item { ProofRow() }
        item { SectionHeader(Strings.sectionMyProducts(), Strings.sectionMyProductsLede()) }
        items(products, key = { it.id }) { product ->
            ProductCard(product, onOpen = { onOpenProduct(product.id) }, modifier = Modifier.padding(bottom = 16.dp))
        }
        item { SectionHeader(Strings.sectionTeamWork(), Strings.sectionTeamWorkLede()) }
        items(teamProjects, key = { it.id }) { project ->
            TeamProjectRow(project, onOpen = { url -> uriHandler.openUri(url) })
            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
        }
    }

    if (showSettings) SettingsBottomSheet(onDismiss = { showSettings = false })
}

@Composable
private fun IdentityBar(onOpenSettings: () -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(top = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(
            painter = painterResource(Res.drawable.profile),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.size(44.dp).clip(CircleShape).border(2.dp, AppColors.signal, CircleShape)
        )
        Spacer(Modifier.width(12.dp))
        Column(Modifier.weight(1f)) {
            Text(
                CvDataProvider.DISPLAY_NAME,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground
            )
            Text(Strings.location(), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        SettingsButton(onClick = onOpenSettings)
    }
}

@Composable
private fun Intro(onEmail: () -> Unit, onViewCv: () -> Unit) {
    Column(Modifier.fillMaxWidth().padding(top = 24.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
        Text(Strings.roleLine(), style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold, color = AppColors.signal)
        Text(
            Strings.headline(),
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.ExtraBold,
            color = MaterialTheme.colorScheme.onBackground,
            modifier = Modifier.semantics { heading() }
        )
        Text(Strings.promise(), style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.padding(top = 4.dp)) {
            PrimaryButton(Strings.ctaEmail(), onEmail, Modifier.weight(1f), icon = Res.drawable.ic_mail)
            SecondaryButton(Strings.ctaViewCv(), onViewCv, Modifier.weight(1f), icon = Res.drawable.ic_document_cv)
        }
    }
}

@Composable
private fun ProofRow() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 24.dp)
            .clip(RoundedCornerShape(14.dp))
            .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(14.dp))
    ) {
        ProofCell("${CvDataProvider.yearsOfExperience()}+", Strings.proofYearsLabel(), Modifier.weight(1f))
        Box(Modifier.width(1.dp).height(84.dp).background(MaterialTheme.colorScheme.outlineVariant))
        ProofCell(CvDataProvider.APPS_SHIPPED, Strings.proofAppsLabel(), Modifier.weight(1f))
    }
}

@Composable
private fun ProofCell(figure: String, label: String, modifier: Modifier) {
    Column(
        modifier = modifier.padding(16.dp).semantics(mergeDescendants = true) {},
        verticalArrangement = Arrangement.spacedBy(2.dp)
    ) {
        Text(
            figure,
            style = MaterialTheme.typography.headlineSmall.copy(textDirection = TextDirection.Ltr),
            fontWeight = FontWeight.ExtraBold,
            color = MaterialTheme.colorScheme.onBackground
        )
        Text(label, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}

@Composable
private fun ProductCard(product: Product, onOpen: () -> Unit, modifier: Modifier = Modifier) {
    val arabic: Boolean = LocalSettingsManager.current.isArabic()
    val watch: String = Strings.watch(product.story.videoDuration)
    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(MaterialTheme.colorScheme.surface)
            .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(16.dp))
            .clickable(onClick = onOpen)
            // One stop for a screen reader: name and tagline, announced as a button.
            .clearAndSetSemantics {
                contentDescription = "${product.name}. ${product.story.tagline}"
                role = Role.Button
            }
    ) {
        Box(Modifier.fillMaxWidth().aspectRatio(16f / 9f).background(MaterialTheme.colorScheme.surfaceVariant)) {
            Image(
                painter = painterResource(productPoster(product.id, arabic)),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
            WatchPill(watch, Modifier.align(Alignment.BottomStart).padding(12.dp))
        }
        Column(Modifier.padding(start = 14.dp, end = 14.dp, top = 14.dp, bottom = 16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                projectIcon(product.id)?.let {
                    Image(painterResource(it), null, Modifier.size(40.dp).clip(RoundedCornerShape(11.dp)))
                    Spacer(Modifier.width(12.dp))
                }
                Column(Modifier.weight(1f)) {
                    Text(product.name, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSurface)
                    Text(product.story.platforms, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                Icon(painterResource(Res.drawable.ic_chevron_forward), null, tint = AppColors.signal, modifier = Modifier.size(20.dp))
            }
            Spacer(Modifier.height(10.dp))
            Text(product.story.tagline, style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

@Composable
fun WatchPill(text: String, modifier: Modifier = Modifier) {
    // An opaque pill keeps the label legible on any frame, and readable if the poster fails.
    Row(
        modifier = modifier
            .clip(RoundedCornerShape(99.dp))
            .background(Color(0xFF101828))
            .padding(horizontal = 14.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(painterResource(Res.drawable.ic_play), null, tint = Color.White, modifier = Modifier.size(14.dp))
        Spacer(Modifier.width(6.dp))
        Text(text, color = Color.White, style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
    }
}

@Composable
private fun TeamProjectRow(project: TeamProject, onOpen: (String) -> Unit) {
    val url: String? = project.url
    val label: String = if (url != null) Strings.labelGooglePlay() else Strings.labelInternal()
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 72.dp)
            .then(if (url != null) Modifier.clickable(role = Role.Button) { onOpen(url) } else Modifier)
            .semantics(mergeDescendants = true) {}
            .padding(vertical = 14.dp),
        verticalAlignment = Alignment.Top
    ) {
        projectIcon(project.id)?.let {
            Image(painterResource(it), null, Modifier.size(40.dp).clip(RoundedCornerShape(10.dp)))
        } ?: Box(Modifier.size(40.dp).clip(RoundedCornerShape(10.dp)).background(MaterialTheme.colorScheme.surfaceVariant))
        Spacer(Modifier.width(12.dp))
        Column(Modifier.weight(1f)) {
            Text(project.name, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onBackground)
            Spacer(Modifier.height(2.dp))
            Text(project.description, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant, lineHeight = 20.sp)
        }
        Spacer(Modifier.width(10.dp))
        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(top = 2.dp)) {
            Text(
                label,
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.SemiBold,
                color = if (url != null) AppColors.signal else MaterialTheme.colorScheme.onSurfaceVariant
            )
            if (url != null) {
                Spacer(Modifier.width(4.dp))
                Icon(painterResource(Res.drawable.ic_open_external), null, tint = AppColors.signal, modifier = Modifier.size(14.dp))
            }
        }
    }
}
