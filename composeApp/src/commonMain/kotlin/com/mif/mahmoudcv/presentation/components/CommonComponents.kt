package com.mif.mahmoudcv.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mif.mahmoudcv.data.CvDataProvider
import com.mif.mahmoudcv.theme.AppColors
import mahmoudibrahimcv.composeapp.generated.resources.Res
import mahmoudibrahimcv.composeapp.generated.resources.poster_daftar_en
import mahmoudibrahimcv.composeapp.generated.resources.poster_nashra_ar
import mahmoudibrahimcv.composeapp.generated.resources.poster_nashra_en
import mahmoudibrahimcv.composeapp.generated.resources.poster_rifqa_en
import mahmoudibrahimcv.composeapp.generated.resources.project_daftar
import mahmoudibrahimcv.composeapp.generated.resources.project_mystery_shopper
import mahmoudibrahimcv.composeapp.generated.resources.project_nashra
import mahmoudibrahimcv.composeapp.generated.resources.project_rifqa
import mahmoudibrahimcv.composeapp.generated.resources.project_sgs_super_app
import mahmoudibrahimcv.composeapp.generated.resources.project_smart_mentor
import mahmoudibrahimcv.composeapp.generated.resources.project_we_attend
import mahmoudibrahimcv.composeapp.generated.resources.project_we_hr
import mahmoudibrahimcv.composeapp.generated.resources.project_weightwatchers
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.painterResource

/** Space under the last item so content clears the tab bar's shadow. */
val ScreenBottomPadding = 32.dp
val ScreenHorizontalPadding = 16.dp

// Tighter than Material's 24dp so two half-width buttons keep their labels on one line.
private val ButtonPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp)

@Composable
fun ScreenTitle(title: String, lede: String? = null, modifier: Modifier = Modifier) {
    Column(modifier = modifier.fillMaxWidth().padding(top = 28.dp, bottom = 4.dp)) {
        Text(
            text = title,
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.ExtraBold,
            color = MaterialTheme.colorScheme.onBackground,
            modifier = Modifier.semantics { heading() }
        )
        if (lede != null) {
            Spacer(Modifier.size(6.dp))
            Text(lede, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

@Composable
fun SectionHeader(title: String, lede: String? = null, modifier: Modifier = Modifier) {
    Column(modifier = modifier.fillMaxWidth().padding(top = 32.dp, bottom = 12.dp)) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.ExtraBold,
            color = MaterialTheme.colorScheme.onBackground,
            modifier = Modifier.semantics { heading() }
        )
        if (lede != null) {
            Spacer(Modifier.size(4.dp))
            Text(lede, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

@Composable
fun CardContainer(
    modifier: Modifier = Modifier,
    borderColor: androidx.compose.ui.graphics.Color = MaterialTheme.colorScheme.outlineVariant,
    content: @Composable ColumnScope.() -> Unit
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .background(MaterialTheme.colorScheme.surface)
            .border(1.dp, borderColor, RoundedCornerShape(14.dp))
            .padding(16.dp),
        content = content
    )
}

@Composable
fun Chip(text: String, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(8.dp))
            .background(MaterialTheme.colorScheme.background)
            .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(8.dp))
            .padding(horizontal = 11.dp, vertical = 7.dp)
    ) {
        Text(text, style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}

@Composable
fun PrimaryButton(text: String, onClick: () -> Unit, modifier: Modifier = Modifier, icon: DrawableResource? = null) {
    Button(
        onClick = onClick,
        modifier = modifier.heightIn(min = 48.dp),
        shape = RoundedCornerShape(12.dp),
        contentPadding = ButtonPadding,
        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
    ) {
        ButtonContent(text, icon)
    }
}

@Composable
fun SecondaryButton(text: String, onClick: () -> Unit, modifier: Modifier = Modifier, icon: DrawableResource? = null) {
    OutlinedButton(
        onClick = onClick,
        modifier = modifier.heightIn(min = 48.dp),
        shape = RoundedCornerShape(12.dp),
        contentPadding = ButtonPadding
    ) {
        ButtonContent(text, icon, tint = MaterialTheme.colorScheme.onBackground)
    }
}

@Composable
private fun ButtonContent(text: String, icon: DrawableResource?, tint: androidx.compose.ui.graphics.Color? = null) {
    if (icon != null) {
        Icon(painterResource(icon), contentDescription = null, modifier = Modifier.size(18.dp))
        Spacer(Modifier.width(8.dp))
    }
    Text(
        text = text,
        style = MaterialTheme.typography.labelLarge,
        fontWeight = FontWeight.Bold,
        textAlign = TextAlign.Center,
        maxLines = 1,
        color = tint ?: androidx.compose.ui.graphics.Color.Unspecified
    )
}

@Composable
fun BulletPoint(text: String, modifier: Modifier = Modifier) {
    Row(modifier = modifier.padding(vertical = 3.dp), verticalAlignment = Alignment.Top) {
        Box(
            modifier = Modifier
                .padding(top = 9.dp)
                .size(5.dp)
                .clip(CircleShape)
                .background(AppColors.signal)
        )
        Spacer(Modifier.width(12.dp))
        Text(
            text = text,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            lineHeight = 22.sp
        )
    }
}

@Composable
fun TagPill(text: String, modifier: Modifier = Modifier) {
    Text(
        text = text,
        style = MaterialTheme.typography.labelMedium,
        fontWeight = FontWeight.Bold,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        modifier = modifier
            .border(1.dp, MaterialTheme.colorScheme.outline, RoundedCornerShape(99.dp))
            .padding(horizontal = 8.dp, vertical = 3.dp)
    )
}

val ChipSpacing: Arrangement.HorizontalOrVertical = Arrangement.spacedBy(6.dp)

fun projectIcon(id: Int): DrawableResource? = when (id) {
    CvDataProvider.NASHRA_ID -> Res.drawable.project_nashra
    CvDataProvider.RIFQA_ID -> Res.drawable.project_rifqa
    CvDataProvider.DAFTAR_ID -> Res.drawable.project_daftar
    CvDataProvider.WEIGHTWATCHERS_ID -> Res.drawable.project_weightwatchers
    CvDataProvider.SGS_ID -> Res.drawable.project_sgs_super_app
    CvDataProvider.SMART_MENTOR_ID -> Res.drawable.project_smart_mentor
    CvDataProvider.WE_ATTEND_ID -> Res.drawable.project_we_attend
    CvDataProvider.WE_HR_ID -> Res.drawable.project_we_hr
    CvDataProvider.MYSTERY_SHOPPER_ID -> Res.drawable.project_mystery_shopper
    else -> null
}

/** Bundled posters, so the cards show artwork offline. Only Nashra has a separate Arabic poster. */
fun productPoster(id: Int, arabic: Boolean): DrawableResource = when (id) {
    CvDataProvider.RIFQA_ID -> Res.drawable.poster_rifqa_en
    CvDataProvider.DAFTAR_ID -> Res.drawable.poster_daftar_en
    else -> if (arabic) Res.drawable.poster_nashra_ar else Res.drawable.poster_nashra_en
}
