package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.gestures.rememberTransformableState
import androidx.compose.foundation.gestures.transformable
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
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Chat
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.ZoomIn
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.R
import com.example.data.PortfolioProject
import com.example.ui.components.PortfolioArtworkImage
import com.example.ui.components.SectionEyebrow
import com.example.ui.components.categoryAccentColor
import com.example.ui.theme.BorderSubtle
import com.example.ui.theme.ChalkWhite
import com.example.ui.theme.ElectricViolet
import com.example.ui.theme.MutedLabel
import com.example.ui.theme.ObsidianBg
import com.example.ui.theme.SilverBody
import com.example.ui.theme.SurfaceCard
import com.example.ui.theme.SurfaceElevated
import com.example.ui.theme.WhatsAppDarkInk
import com.example.ui.theme.WhatsAppEmerald

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ProjectDetailDialog(
    project: PortfolioProject,
    isFavorite: Boolean,
    onToggleFavorite: () -> Unit,
    onRequestSimilar: (PortfolioProject) -> Unit,
    onDismiss: () -> Unit
) {
    val accent = categoryAccentColor(project.category)
    var scale by remember { mutableFloatStateOf(1f) }
    var offset by remember { mutableStateOf(Offset.Zero) }
    val transformState = rememberTransformableState { zoomChange, panChange, _ ->
        val next = (scale * zoomChange).coerceIn(1f, 3f)
        scale = next
        offset = if (next > 1f) {
            Offset(
                x = (offset.x + panChange.x).coerceIn(-300f, 300f),
                y = (offset.y + panChange.y).coerceIn(-360f, 360f)
            )
        } else {
            Offset.Zero
        }
    }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false, decorFitsSystemWindows = false)
    ) {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = ObsidianBg
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .statusBarsPadding()
                    .navigationBarsPadding()
            ) {
                // Top bar
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    IconButton(
                        onClick = onDismiss,
                        modifier = Modifier.testTag("detail_back_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                            contentDescription = stringResource(R.string.cd_back),
                            tint = ChalkWhite
                        )
                    }
                    Text(
                        text = "PROJECT #${project.id.toString().padStart(2, '0')} / 20",
                        style = MaterialTheme.typography.labelMedium,
                        color = SilverBody
                    )
                    IconButton(
                        onClick = onToggleFavorite,
                        modifier = Modifier.testTag("detail_favorite_button")
                    ) {
                        Icon(
                            imageVector = if (isFavorite) Icons.Rounded.Favorite else Icons.Outlined.FavoriteBorder,
                            contentDescription = stringResource(
                                if (isFavorite) R.string.cd_favorite_remove else R.string.cd_favorite_add
                            ),
                            tint = if (isFavorite) ElectricViolet else ChalkWhite
                        )
                    }
                }
                HorizontalDivider(color = BorderSubtle.copy(alpha = 0.7f))

                // Scrollable body
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .verticalScroll(rememberScrollState())
                        .padding(horizontal = 20.dp, vertical = 18.dp)
                ) {
                    // Pinch / double-tap zoomable artwork frame
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .aspectRatio(3f / 3.8f)
                            .clip(RoundedCornerShape(22.dp))
                            .background(SurfaceCard)
                            .pointerInput(Unit) {
                                detectTapGestures(
                                    onDoubleTap = {
                                        if (scale > 1f) {
                                            scale = 1f
                                            offset = Offset.Zero
                                        } else {
                                            scale = 2f
                                        }
                                    }
                                )
                            }
                            .transformable(state = transformState)
                    ) {
                        PortfolioArtworkImage(
                            artworkRes = project.artworkRes,
                            contentDescription = project.title,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .fillMaxSize()
                                .graphicsLayer {
                                    scaleX = scale
                                    scaleY = scale
                                    translationX = offset.x
                                    translationY = offset.y
                                }
                        )
                        Surface(
                            shape = RoundedCornerShape(999.dp),
                            color = ObsidianBg.copy(alpha = 0.78f),
                            border = BorderStroke(1.dp, BorderSubtle),
                            modifier = Modifier
                                .align(Alignment.BottomEnd)
                                .padding(12.dp)
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.ZoomIn,
                                    contentDescription = null,
                                    tint = ChalkWhite,
                                    modifier = Modifier.size(14.dp)
                                )
                                Spacer(modifier = Modifier.width(5.dp))
                                Text(
                                    text = if (scale > 1.05f) "Double-tap to reset" else "Pinch or double-tap",
                                    style = MaterialTheme.typography.labelSmall.copy(fontSize = 9.5.sp),
                                    color = ChalkWhite
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(22.dp))
                    SectionEyebrow(text = project.category.label, color = accent)
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = project.title,
                        style = MaterialTheme.typography.headlineLarge,
                        color = ChalkWhite
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = project.subtitle,
                        style = MaterialTheme.typography.bodyLarge,
                        color = SilverBody
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    // Meta pills
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        MetaChip(label = "Year", value = project.year)
                        MetaChip(label = "Format", value = project.format)
                        MetaChip(
                            label = "Tools",
                            value = project.software.joinToString(" + ") {
                                if (it == "Ps") "Photoshop" else "Illustrator"
                            }
                        )
                    }

                    Spacer(modifier = Modifier.height(22.dp))

                    // Brief card
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(18.dp),
                        color = SurfaceCard,
                        border = BorderStroke(1.dp, BorderSubtle)
                    ) {
                        Column(modifier = Modifier.padding(18.dp)) {
                            Text(
                                text = "PROJECT BRIEF",
                                style = MaterialTheme.typography.labelMedium,
                                color = MutedLabel
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = project.brief,
                                style = MaterialTheme.typography.bodyLarge,
                                color = SilverBody
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    // Manual Techniques card
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(18.dp),
                        color = SurfaceCard,
                        border = BorderStroke(1.dp, BorderSubtle)
                    ) {
                        Column(modifier = Modifier.padding(18.dp)) {
                            Text(
                                text = "100% MANUAL TECHNIQUES",
                                style = MaterialTheme.typography.labelMedium,
                                color = ElectricViolet
                            )
                            Spacer(modifier = Modifier.height(12.dp))
                            project.techniques.forEach { technique ->
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier.padding(vertical = 4.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.CheckCircle,
                                        contentDescription = null,
                                        tint = ElectricViolet,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Spacer(modifier = Modifier.width(10.dp))
                                    Text(
                                        text = technique,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = ChalkWhite
                                    )
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(18.dp))
                }

                // Bottom sticky CTA bar
                HorizontalDivider(color = BorderSubtle.copy(alpha = 0.7f))
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(ObsidianBg)
                        .padding(horizontal = 20.dp, vertical = 14.dp)
                ) {
                    Button(
                        onClick = { onRequestSimilar(project) },
                        shape = RoundedCornerShape(999.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = WhatsAppEmerald,
                            contentColor = WhatsAppDarkInk
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp)
                            .testTag("detail_request_similar_button")
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Chat,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Request Similar Design on WhatsApp",
                            style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold)
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun MetaChip(label: String, value: String) {
    Surface(
        shape = RoundedCornerShape(10.dp),
        color = SurfaceElevated,
        border = BorderStroke(1.dp, BorderSubtle)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 11.dp, vertical = 7.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(5.dp)
                    .background(ElectricViolet, CircleShape)
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                text = "$label: ",
                style = MaterialTheme.typography.labelSmall,
                color = MutedLabel
            )
            Text(
                text = value,
                style = MaterialTheme.typography.bodyMedium.copy(
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold
                ),
                color = ChalkWhite
            )
        }
    }
}
