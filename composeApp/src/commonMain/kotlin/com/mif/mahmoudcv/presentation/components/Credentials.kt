package com.mif.mahmoudcv.presentation.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.rememberTransformableState
import androidx.compose.foundation.gestures.transformable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.mif.mahmoudcv.data.CvDataProvider
import com.mif.mahmoudcv.data.Strings
import com.mif.mahmoudcv.domain.model.Certificate
import com.mif.mahmoudcv.domain.model.CertificateTrack
import com.mif.mahmoudcv.theme.AppColors
import com.mif.mahmoudcv.theme.Success
import mahmoudibrahimcv.composeapp.generated.resources.Res
import mahmoudibrahimcv.composeapp.generated.resources.ic_chevron_forward
import mahmoudibrahimcv.composeapp.generated.resources.ic_linkedin
import mahmoudibrahimcv.composeapp.generated.resources.ic_open_external
import mahmoudibrahimcv.composeapp.generated.resources.logo_must
import mahmoudibrahimcv.composeapp.generated.resources.logo_telecom_egypt
import mahmoudibrahimcv.composeapp.generated.resources.logo_iti
import mahmoudibrahimcv.composeapp.generated.resources.logo_udemy
import mahmoudibrahimcv.composeapp.generated.resources.logo_udacity
import org.jetbrains.compose.resources.painterResource

@Composable
fun EducationCard() {
    CardContainer {
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            // Same white tile as the company logos above, so the seal reads in light and dark themes.
            Image(
                painterResource(Res.drawable.logo_must), null,
                contentScale = ContentScale.Fit,
                modifier = Modifier.size(40.dp).clip(RoundedCornerShape(10.dp)).background(Color.White).padding(3.dp)
            )
            Column(Modifier.weight(1f)) {
                Text(Strings.eduDegree(), style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.ExtraBold, color = MaterialTheme.colorScheme.onSurface)
                Spacer(Modifier.height(2.dp))
                Text(Strings.eduUniversity(), style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Text(
                    "${CvDataProvider.EDU_YEARS} · ${Strings.eduLocation()}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(Modifier.height(8.dp))
                Text(
                    Strings.gpaLabel(CvDataProvider.EDU_GPA),
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold,
                    color = Success,
                    modifier = Modifier
                        .clip(RoundedCornerShape(6.dp))
                        .background(Success.copy(alpha = 0.12f))
                        .padding(horizontal = 8.dp, vertical = 3.dp)
                )
            }
        }
    }
}

private enum class CertFilter { ALL, IOS, ANDROID, OTHER }

/** Filter chips, then one row per certificate. Rows with a picture or link open a sheet (a dialog when wide). */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun CertificatesSection(wide: Boolean) {
    var filter by rememberSaveable { mutableStateOf(CertFilter.ALL) }
    var openName by rememberSaveable { mutableStateOf<String?>(null) }
    val all = CvDataProvider.certificates
    val shown = all.filter {
        when (filter) {
            CertFilter.ALL -> true
            CertFilter.IOS -> it.track == CertificateTrack.IOS
            CertFilter.ANDROID -> it.track == CertificateTrack.ANDROID
            CertFilter.OTHER -> it.track == CertificateTrack.OTHER
        }
    }
    Column {
        FlowRow(horizontalArrangement = ChipSpacing, verticalArrangement = ChipSpacing) {
            CertFilter.entries.forEach { f ->
                val label = when (f) {
                    CertFilter.ALL -> Strings.certFilterAll()
                    CertFilter.IOS -> "iOS"
                    CertFilter.ANDROID -> "Android"
                    CertFilter.OTHER -> Strings.certFilterOther()
                }
                FilterChip(
                    selected = filter == f,
                    onClick = { filter = f },
                    label = { Text(label) },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = AppColors.signal.copy(alpha = 0.14f),
                        selectedLabelColor = AppColors.signal
                    )
                )
            }
        }
        Spacer(Modifier.height(4.dp))
        shown.forEachIndexed { index, cert ->
            if (index > 0) HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
            CertificateRow(cert, onOpen = { openName = cert.name })
        }
    }
    all.firstOrNull { it.name == openName }?.let { cert ->
        CertificateDetails(cert, wide = wide, onDismiss = { openName = null })
    }
}

@Composable
private fun CertificateRow(cert: Certificate, onOpen: () -> Unit) {
    val rowModifier = if (cert.hasDetails) Modifier.clickable(role = Role.Button, onClick = onOpen) else Modifier
    Row(
        modifier = rowModifier.fillMaxWidth().heightIn(min = 56.dp).padding(vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        IssuerBadge(cert.issuer)
        Column(Modifier.weight(1f)) {
            // Titles stay in English in both languages, so they always read left to right.
            Text(
                cert.name,
                style = MaterialTheme.typography.bodyMedium.copy(textDirection = TextDirection.Content),
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                listOfNotNull(cert.issuer, cert.issued).joinToString(" · "),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        if (cert.hasDetails) {
            Icon(painterResource(Res.drawable.ic_chevron_forward), contentDescription = null, tint = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.size(20.dp))
        }
    }
}

/** The issuer's colour with its mark or initials; LinkedIn uses the glyph the app already ships. */
@Composable
private fun IssuerBadge(issuer: String) {
    // Issuers with a real logo show it on the same white tile as the company logos.
    val logo = when (issuer) {
        "Telecom Egypt" -> Res.drawable.logo_telecom_egypt
        "Udacity" -> Res.drawable.logo_udacity
        "Udemy" -> Res.drawable.logo_udemy
        "ITI" -> Res.drawable.logo_iti
        else -> null
    }
    if (logo != null) {
        Image(
            painterResource(logo), null,
            contentScale = ContentScale.Fit,
            modifier = Modifier.size(36.dp).clip(RoundedCornerShape(9.dp)).background(Color.White).padding(3.dp)
        )
        return
    }
    val (color, initials) = when (issuer) {
        "LinkedIn" -> Color(0xFF0A66C2) to null
        else -> Color(0xFF475467) to issuer.filter { it.isUpperCase() }.take(2)
    }
    Box(Modifier.size(36.dp).clip(RoundedCornerShape(9.dp)).background(color), contentAlignment = Alignment.Center) {
        if (initials == null) {
            Icon(painterResource(Res.drawable.ic_linkedin), contentDescription = null, tint = Color.White, modifier = Modifier.size(18.dp))
        } else {
            Text(initials, color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.ExtraBold)
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun CertificateDetails(cert: Certificate, wide: Boolean, onDismiss: () -> Unit) {
    if (wide) {
        Dialog(onDismissRequest = onDismiss) {
            Surface(shape = RoundedCornerShape(20.dp), color = MaterialTheme.colorScheme.surface, modifier = Modifier.widthIn(max = 560.dp)) {
                Column(Modifier.padding(24.dp)) {
                    CertificateDetailsContent(cert)
                    TextButton(onClick = onDismiss, modifier = Modifier.align(Alignment.End)) { Text(Strings.certClose()) }
                }
            }
        }
    } else {
        ModalBottomSheet(
            onDismissRequest = onDismiss,
            sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
            containerColor = MaterialTheme.colorScheme.surface,
            shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp)
        ) {
            Column(Modifier.padding(start = 20.dp, end = 20.dp, bottom = 28.dp)) { CertificateDetailsContent(cert) }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun CertificateDetailsContent(cert: Certificate) {
    val uriHandler = LocalUriHandler.current
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        cert.image?.let { image ->
            var scale by remember { mutableFloatStateOf(1f) }
            val zoom = rememberTransformableState { change, _, _ -> scale = (scale * change).coerceIn(1f, 4f) }
            Image(
                painterResource(image),
                contentDescription = cert.name,
                contentScale = ContentScale.Fit,
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(12.dp))
                    .transformable(zoom)
                    .graphicsLayer(scaleX = scale, scaleY = scale)
            )
        }
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            IssuerBadge(cert.issuer)
            Column {
                Text(cert.name, style = MaterialTheme.typography.titleMedium.copy(textDirection = TextDirection.Content), fontWeight = FontWeight.ExtraBold, color = MaterialTheme.colorScheme.onSurface)
                Text(
                    listOfNotNull(cert.issuer, cert.issued?.let { Strings.certIssued(it) }).joinToString(" · "),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
        if (cert.skills.isNotEmpty()) {
            FlowRow(horizontalArrangement = ChipSpacing, verticalArrangement = ChipSpacing) { cert.skills.forEach { Chip(it) } }
        }
        cert.url?.let { url ->
            PrimaryButton(Strings.certVerify(), { uriHandler.openUri(url) }, Modifier.fillMaxWidth(), icon = Res.drawable.ic_open_external)
        }
    }
}
