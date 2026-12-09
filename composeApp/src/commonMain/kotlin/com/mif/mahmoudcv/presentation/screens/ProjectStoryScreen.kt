package com.mif.mahmoudcv.presentation.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mif.mahmoudcv.data.CvDataProvider
import com.mif.mahmoudcv.data.LocalSettingsManager
import com.mif.mahmoudcv.data.Strings
import com.mif.mahmoudcv.domain.model.Product
import com.mif.mahmoudcv.domain.model.ProjectStory
import com.mif.mahmoudcv.presentation.components.CardContainer
import com.mif.mahmoudcv.presentation.components.Chip
import com.mif.mahmoudcv.presentation.components.ChipSpacing
import com.mif.mahmoudcv.presentation.components.PrimaryButton
import com.mif.mahmoudcv.presentation.components.productPoster
import com.mif.mahmoudcv.presentation.components.projectIcon
import com.mif.mahmoudcv.util.openEmailClient
import mahmoudibrahimcv.composeapp.generated.resources.Res
import mahmoudibrahimcv.composeapp.generated.resources.ic_back
import mahmoudibrahimcv.composeapp.generated.resources.ic_mail
import mahmoudibrahimcv.composeapp.generated.resources.ic_open_external
import org.jetbrains.compose.resources.painterResource

/**
 * One of his own apps at length: what it does, what he did, the video, the one engineering
 * decision worth defending, the stack, and a way to get in touch. The tab bar is hidden here.
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ProjectStoryScreen(productId: Int, onBack: () -> Unit, modifier: Modifier = Modifier) {
    val product: Product? = CvDataProvider.products().firstOrNull { it.id == productId }
    if (product == null) {
        LaunchedEffect(Unit) { onBack() }
        return
    }
    val story: ProjectStory = product.story
    val uriHandler = LocalUriHandler.current
    val arabic: Boolean = LocalSettingsManager.current.isArabic()

    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        Column(
            modifier = Modifier
                .widthIn(max = 640.dp)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp)
                .padding(top = 4.dp, bottom = 40.dp)
        ) {
            IconButton(onClick = onBack, modifier = Modifier.size(48.dp)) {
                Icon(painterResource(Res.drawable.ic_back), contentDescription = Strings.back(), tint = MaterialTheme.colorScheme.onBackground)
            }

            Spacer(Modifier.height(12.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                projectIcon(product.id)?.let {
                    Image(painterResource(it), null, Modifier.size(52.dp).clip(RoundedCornerShape(14.dp)))
                    Spacer(Modifier.width(14.dp))
                }
                Column(Modifier.weight(1f)) {
                    Text(
                        product.name,
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.ExtraBold,
                        color = MaterialTheme.colorScheme.onBackground,
                        modifier = Modifier.semantics { heading() }
                    )
                    Text(story.platforms, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }

            Spacer(Modifier.height(16.dp))
            Text(story.tagline, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold, color = MaterialTheme.colorScheme.onBackground, lineHeight = 26.sp)
            Spacer(Modifier.height(10.dp))
            Body(story.contribution)

            Spacer(Modifier.height(24.dp))
            val watchLabel: String = Strings.storyWatchInBrowser(story.videoDuration)
            // Playback leaves the app: CMP has no video player, and a minute of footage is
            // not worth a dependency. The label says where the tap goes before it is taken.
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(16f / 9f)
                    .clip(RoundedCornerShape(12.dp))
                    .background(MaterialTheme.colorScheme.surfaceVariant)
                    .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(12.dp))
                    .clickable { uriHandler.openUri(story.videoUrl) }
                    .clearAndSetSemantics {
                        contentDescription = watchLabel
                        role = Role.Button
                    },
                contentAlignment = Alignment.Center
            ) {
                Image(painterResource(productPoster(product.id, arabic)), null, contentScale = ContentScale.Crop, modifier = Modifier.fillMaxSize())
                WatchPill(watchLabel)
            }
            story.videoCaption?.let {
                Spacer(Modifier.height(10.dp))
                Text(it, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant, lineHeight = 20.sp)
            }

            Block(Strings.storyEnablesHeading()) { Body(story.enables) }
            Block(Strings.storyHowBuiltHeading()) { Body(story.howBuilt) }
            Block(Strings.storyStackHeading()) {
                FlowRow(horizontalArrangement = ChipSpacing, verticalArrangement = ChipSpacing) {
                    story.stack.forEach { Chip(it) }
                }
            }

            Spacer(Modifier.height(28.dp))
            val storeUrl: String? = story.storeUrl
            if (storeUrl != null) {
                PrimaryButton(Strings.storyViewOnPlay(), { uriHandler.openUri(storeUrl) }, Modifier.fillMaxWidth(), icon = Res.drawable.ic_open_external)
            } else {
                Text(Strings.storyComingSoon(), style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            story.availabilityNote?.let {
                Spacer(Modifier.height(10.dp))
                Text(it, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }

            Spacer(Modifier.height(32.dp))
            CardContainer {
                Text(
                    Strings.storyContactTitle(),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.ExtraBold,
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.semantics { heading() }
                )
                Spacer(Modifier.height(12.dp))
                PrimaryButton(Strings.ctaEmail(), { openEmailClient(CvDataProvider.EMAIL) }, Modifier.fillMaxWidth(), icon = Res.drawable.ic_mail)
            }
        }
    }
}

@Composable
private fun Block(title: String, content: @Composable () -> Unit) {
    Column(Modifier.fillMaxWidth().padding(top = 28.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
        // Grey, not blue: a blue heading reads as a link.
        Text(
            title,
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.ExtraBold,
            color = MaterialTheme.colorScheme.onBackground,
            modifier = Modifier.semantics { heading() }
        )
        content()
    }
}

@Composable
private fun Body(text: String) {
    Text(text, style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.onSurfaceVariant, lineHeight = 25.sp)
}
