package com.mif.mahmoudcv.presentation.screens

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mif.mahmoudcv.data.CvDataProvider
import com.mif.mahmoudcv.data.Strings
import com.mif.mahmoudcv.presentation.components.CardContainer
import com.mif.mahmoudcv.presentation.components.PrimaryButton
import com.mif.mahmoudcv.presentation.components.ScreenBottomPadding
import com.mif.mahmoudcv.presentation.components.ScreenHorizontalPadding
import com.mif.mahmoudcv.presentation.components.ScreenTitle
import com.mif.mahmoudcv.presentation.components.SecondaryButton
import com.mif.mahmoudcv.presentation.components.SectionHeader
import com.mif.mahmoudcv.theme.AppColors
import com.mif.mahmoudcv.util.openEmailClient
import kotlinx.coroutines.delay
import mahmoudibrahimcv.composeapp.generated.resources.Res
import mahmoudibrahimcv.composeapp.generated.resources.ic_copy
import mahmoudibrahimcv.composeapp.generated.resources.ic_github
import mahmoudibrahimcv.composeapp.generated.resources.ic_linkedin
import mahmoudibrahimcv.composeapp.generated.resources.ic_mail
import org.jetbrains.compose.resources.painterResource

/** How he works, the contact card first (the reason most people open this tab), then the process. */
@Composable
fun AboutScreen(modifier: Modifier = Modifier) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = ScreenHorizontalPadding, end = ScreenHorizontalPadding, bottom = ScreenBottomPadding)
    ) {
        item {
            ScreenTitle(Strings.aboutHeading())
            Text(
                Strings.aboutBody(),
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                lineHeight = 25.sp,
                modifier = Modifier.padding(top = 8.dp)
            )
        }
        item { ContactCard(Modifier.padding(top = 24.dp)) }
        item { Process() }
        item { Languages() }
    }
}

@Composable
private fun ContactCard(modifier: Modifier = Modifier) {
    val uriHandler = LocalUriHandler.current
    @Suppress("DEPRECATION")
    val clipboard = LocalClipboardManager.current
    var copied by remember { mutableStateOf(false) }
    LaunchedEffect(copied) {
        if (copied) {
            delay(2500)
            copied = false
        }
    }
    CardContainer(modifier) {
        Text(
            Strings.contactTitle(),
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.ExtraBold,
            color = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.semantics { heading() }
        )
        Spacer(Modifier.height(8.dp))
        Text(Strings.contactBody(), style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant, lineHeight = 21.sp)
        Spacer(Modifier.height(16.dp))
        PrimaryButton(Strings.ctaEmail(), { openEmailClient(CvDataProvider.EMAIL) }, Modifier.fillMaxWidth(), icon = Res.drawable.ic_mail)
        Spacer(Modifier.height(8.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            SecondaryButton("LinkedIn", { uriHandler.openUri(CvDataProvider.LINKEDIN_URL) }, Modifier.weight(1f), icon = Res.drawable.ic_linkedin)
            SecondaryButton("GitHub", { uriHandler.openUri(CvDataProvider.GITHUB_URL) }, Modifier.weight(1f), icon = Res.drawable.ic_github)
        }
        Spacer(Modifier.height(8.dp))
        SecondaryButton(Strings.ctaViewCv(), { uriHandler.openUri(CvDataProvider.CV_URL) }, Modifier.fillMaxWidth())
        TextButton(
            onClick = {
                clipboard.setText(AnnotatedString(CvDataProvider.EMAIL))
                copied = true
            },
            modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp).semantics { liveRegion = LiveRegionMode.Polite }
        ) {
            Icon(painterResource(Res.drawable.ic_copy), null, tint = AppColors.signal, modifier = Modifier.size(16.dp))
            Spacer(Modifier.width(8.dp))
            Text(
                if (copied) Strings.emailCopied() else Strings.ctaCopyEmail(),
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.Bold,
                color = AppColors.signal
            )
        }
    }
}

@Composable
private fun Process() {
    SectionHeader(Strings.processHeading(), Strings.processLede())
    val steps: List<Pair<String, String>> = listOf(
        Strings.processStep1Title() to Strings.processStep1Body(),
        Strings.processStep2Title() to Strings.processStep2Body(),
        Strings.processStep3Title() to Strings.processStep3Body()
    )
    Column {
        steps.forEachIndexed { index, (title, body) ->
            if (index > 0) HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
            Row(Modifier.fillMaxWidth().padding(vertical = 14.dp).semantics(mergeDescendants = true) {}) {
                Box(
                    Modifier.size(32.dp).border(1.dp, AppColors.signal, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Text("${index + 1}", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.ExtraBold, color = AppColors.signal)
                }
                Spacer(Modifier.width(14.dp))
                Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
                    Text(title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.ExtraBold, color = MaterialTheme.colorScheme.onBackground)
                    Text(body, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant, lineHeight = 21.sp)
                }
            }
        }
    }
}

@Composable
private fun Languages() {
    SectionHeader(Strings.sectionLanguages())
    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
        LanguageCell(Strings.langArabic(), Strings.levelNative(), Modifier.weight(1f))
        LanguageCell(Strings.langEnglish(), Strings.levelProfessional(), Modifier.weight(1f))
    }
}

@Composable
private fun LanguageCell(name: String, level: String, modifier: Modifier) {
    Column(
        modifier
            .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(12.dp))
            .padding(14.dp)
            .semantics(mergeDescendants = true) {}
    ) {
        Text(name, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.ExtraBold, color = MaterialTheme.colorScheme.onBackground)
        Text(level, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}
