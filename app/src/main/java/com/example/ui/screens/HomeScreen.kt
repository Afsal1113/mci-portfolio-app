package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.Draw
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.PortfolioCategory
import com.example.data.PortfolioProject
import com.example.data.PortfolioRepository
import com.example.ui.components.HonestScopeCard
import com.example.ui.components.MciFooter
import com.example.ui.components.PortfolioArtworkImage
import com.example.ui.components.SectionEyebrow
import com.example.ui.components.StudioDotGridBackdrop
import com.example.ui.components.categoryAccentColor
import com.example.ui.theme.BorderSubtle
import com.example.ui.theme.BorderViolet
import com.example.ui.theme.ChalkWhite
import com.example.ui.theme.ElectricViolet
import com.example.ui.theme.LiveMint
import com.example.ui.theme.MutedLabel
import com.example.ui.theme.ObsidianBg
import com.example.ui.theme.SilverBody
import com.example.ui.theme.SpaceGroteskFontFamily
import com.example.ui.theme.SurfaceCard
import com.example.ui.theme.SurfaceElevated
import com.example.ui.theme.VioletTintContainer

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun HomeScreen(
    featuredHighlights: List<PortfolioProject>,
    onViewPortfolio: () -> Unit,
    onOpenCv: () -> Unit,
    onOpenProject: (PortfolioProject) -> Unit,
    onSelectCategory: (PortfolioCategory) -> Unit,
    modifier: Modifier = Modifier
) {
    val profile = PortfolioRepository.profile

    Box(modifier = modifier.fillMaxSize()) {
        StudioDotGridBackdrop(showVioletGlow = true)

        LazyColumn(
            modifier = Modifier
                .fillMaxSize(),
            contentPadding = PaddingValues(bottom = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 680.dp)
                        .padding(horizontal = 20.dp)
                ) {
                    Spacer(modifier = Modifier.height(22.dp))

                    // Availability pill
                    Surface(
                        shape = RoundedCornerShape(999.dp),
                        color = SurfaceCard.copy(alpha = 0.85f),
                        border = BorderStroke(1.dp, BorderSubtle)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 9.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(8.dp)
                                    .clip(CircleShape)
                                    .background(LiveMint)
                            )
                            Spacer(modifier = Modifier.width(10.dp))
                            Text(
                                text = profile.availability,
                                style = MaterialTheme.typography.bodyMedium.copy(fontSize = 12.5.sp),
                                color = SilverBody
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(24.dp))

                    // Hero Title
                    Text(
                        text = buildAnnotatedString {
                            withStyle(SpanStyle(color = ChalkWhite)) {
                                append("Afsal — Graphic\nDesigner ")
                            }
                            withStyle(SpanStyle(color = BorderSubtle, fontWeight = FontWeight.Normal)) {
                                append("| ")
                            }
                            withStyle(SpanStyle(color = ElectricViolet)) {
                                append("MCI")
                            }
                        },
                        style = MaterialTheme.typography.displayLarge.copy(
                            fontSize = 38.sp,
                            lineHeight = 44.sp
                        )
                    )

                    Spacer(modifier = Modifier.height(18.dp))

                    Text(
                        text = buildAnnotatedString {
                            withStyle(SpanStyle(color = SilverBody)) {
                                append("Crafting high-impact visuals manually with ")
                            }
                            withStyle(SpanStyle(color = ChalkWhite, fontWeight = FontWeight.SemiBold)) {
                                append("Adobe Photoshop & Illustrator")
                            }
                            withStyle(SpanStyle(color = SilverBody)) {
                                append(". 3 years of experience turning ideas into striking designs. Based in Palakkad.")
                            }
                        },
                        style = MaterialTheme.typography.bodyLarge.copy(
                            fontSize = 16.sp,
                            lineHeight = 25.sp
                        )
                    )

                    Spacer(modifier = Modifier.height(28.dp))

                    // Hero CTAs
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Button(
                            onClick = onViewPortfolio,
                            shape = RoundedCornerShape(999.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = ChalkWhite,
                                contentColor = ObsidianBg
                            ),
                            contentPadding = PaddingValues(horizontal = 24.dp, vertical = 14.dp),
                            modifier = Modifier
                                .height(50.dp)
                                .testTag("hero_view_portfolio_button")
                        ) {
                            Text(
                                text = "View Portfolio",
                                style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                        }

                        OutlinedButton(
                            onClick = onOpenCv,
                            shape = RoundedCornerShape(999.dp),
                            border = BorderStroke(1.dp, BorderSubtle),
                            colors = ButtonDefaults.outlinedButtonColors(
                                containerColor = SurfaceCard.copy(alpha = 0.7f),
                                contentColor = ChalkWhite
                            ),
                            contentPadding = PaddingValues(horizontal = 22.dp, vertical = 14.dp),
                            modifier = Modifier
                                .height(50.dp)
                                .testTag("hero_download_cv_button")
                        ) {
                            Text(
                                text = "Download CV / Contact",
                                style = MaterialTheme.typography.labelLarge
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(34.dp))
                    HorizontalDivider(color = BorderSubtle.copy(alpha = 0.8f), thickness = 1.dp)
                    Spacer(modifier = Modifier.height(24.dp))

                    // 2x2 Stats Grid
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        StatMetric(value = "3+", label = "YEARS EXPERIENCE", modifier = Modifier.weight(1f))
                        StatMetric(value = "20", label = "FEATURED WORKS", modifier = Modifier.weight(1f))
                    }
                    Spacer(modifier = Modifier.height(24.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        StatMetric(value = "100%", label = "MANUAL CRAFT", modifier = Modifier.weight(1f))
                        StatMetric(value = "Ps / Ai", label = "CORE SOFTWARE", modifier = Modifier.weight(1f))
                    }

                    Spacer(modifier = Modifier.height(30.dp))

                    // 100% Manual Craftsmanship Card
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(22.dp),
                        color = SurfaceCard,
                        border = BorderStroke(1.dp, BorderViolet.copy(alpha = 0.65f))
                    ) {
                        Column(modifier = Modifier.padding(20.dp)) {
                            Row(verticalAlignment = Alignment.Top) {
                                Surface(
                                    modifier = Modifier.size(48.dp),
                                    shape = RoundedCornerShape(14.dp),
                                    color = VioletTintContainer,
                                    border = BorderStroke(1.dp, BorderViolet)
                                ) {
                                    Box(contentAlignment = Alignment.Center) {
                                        Icon(
                                            imageVector = Icons.Rounded.Draw,
                                            contentDescription = null,
                                            tint = ElectricViolet,
                                            modifier = Modifier.size(22.dp)
                                        )
                                    }
                                }
                                Spacer(modifier = Modifier.width(14.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = "100% MANUAL CRAFTSMANSHIP",
                                        style = MaterialTheme.typography.titleMedium.copy(
                                            fontSize = 14.5.sp,
                                            letterSpacing = 0.5.sp
                                        ),
                                        color = ChalkWhite
                                    )
                                    Spacer(modifier = Modifier.height(6.dp))
                                    Text(
                                        text = buildAnnotatedString {
                                            withStyle(SpanStyle(color = SilverBody)) {
                                                append("Precision editing, photo manipulation, and custom compositions built in Photoshop & Illustrator. ")
                                            }
                                            withStyle(SpanStyle(color = ChalkWhite, fontWeight = FontWeight.SemiBold)) {
                                                append("No AI Shortcuts.")
                                            }
                                        },
                                        style = MaterialTheme.typography.bodyMedium.copy(lineHeight = 21.sp)
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.height(16.dp))
                            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                                SoftwarePill(label = "Adobe Photoshop")
                                SoftwarePill(label = "Adobe Illustrator")
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(34.dp))

                    // Showcase preview header
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.Bottom
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            SectionEyebrow(text = "Selected Archive")
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = "Featured Highlights",
                                style = MaterialTheme.typography.headlineMedium,
                                color = ChalkWhite
                            )
                        }
                        Surface(
                            shape = RoundedCornerShape(999.dp),
                            color = SurfaceElevated,
                            border = BorderStroke(1.dp, BorderSubtle),
                            onClick = onViewPortfolio,
                            modifier = Modifier.testTag("home_see_all_works")
                        ) {
                            Text(
                                text = "All 20 →",
                                style = MaterialTheme.typography.labelLarge.copy(fontSize = 12.5.sp),
                                color = ElectricViolet,
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp)
                            )
                        }
                    }
                }
            }

            // Horizontal showcase strip
            item {
                Spacer(modifier = Modifier.height(16.dp))
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 20.dp),
                    horizontalArrangement = Arrangement.spacedBy(14.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    items(featuredHighlights, key = { it.id }) { project ->
                        ShowcaseHighlightCard(
                            project = project,
                            onClick = { onOpenProject(project) },
                            onCategoryClick = { onSelectCategory(project.category) }
                        )
                    }
                }
            }

            // About the Designer section
            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 680.dp)
                        .padding(horizontal = 20.dp)
                ) {
                    Spacer(modifier = Modifier.height(40.dp))
                    HorizontalDivider(color = BorderSubtle.copy(alpha = 0.7f))
                    Spacer(modifier = Modifier.height(34.dp))

                    SectionEyebrow(text = "About the Designer")
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = profile.aboutHeadline,
                        style = MaterialTheme.typography.displaySmall,
                        color = ChalkWhite
                    )
                    Spacer(modifier = Modifier.height(18.dp))
                    Text(
                        text = buildAnnotatedString {
                            withStyle(SpanStyle(color = SilverBody)) { append("I am ") }
                            withStyle(SpanStyle(color = ChalkWhite, fontWeight = FontWeight.SemiBold)) { append("Afsal") }
                            withStyle(SpanStyle(color = SilverBody)) { append(", the creative mind behind ") }
                            withStyle(SpanStyle(color = ChalkWhite, fontWeight = FontWeight.SemiBold)) { append("MCI (Creating Company)") }
                            withStyle(SpanStyle(color = SilverBody)) {
                                append(", based in Malampuzha, Palakkad, Kerala. With 3 years of hands-on experience in graphic design, I focus on building bold, clean, and emotionally resonant visuals strictly through manual craftsmanship in Adobe Photoshop and Adobe Illustrator.")
                            }
                        },
                        style = MaterialTheme.typography.bodyLarge.copy(lineHeight = 25.sp)
                    )
                    Spacer(modifier = Modifier.height(14.dp))
                    Text(
                        text = profile.aboutParagraph2,
                        style = MaterialTheme.typography.bodyLarge.copy(lineHeight = 25.sp),
                        color = SilverBody
                    )

                    Spacer(modifier = Modifier.height(22.dp))
                    HonestScopeCard()

                    MciFooter()
                }
            }
        }
    }
}

@Composable
private fun StatMetric(
    value: String,
    label: String,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {
        Text(
            text = value,
            fontFamily = SpaceGroteskFontFamily,
            fontWeight = FontWeight.Bold,
            fontSize = 30.sp,
            letterSpacing = (-0.8).sp,
            color = ChalkWhite
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 1.6.sp),
            color = MutedLabel
        )
    }
}

@Composable
private fun SoftwarePill(label: String) {
    Surface(
        shape = RoundedCornerShape(10.dp),
        color = SurfaceElevated,
        border = BorderStroke(1.dp, BorderSubtle)
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyMedium.copy(
                fontSize = 12.5.sp,
                fontWeight = FontWeight.Medium
            ),
            color = ChalkWhite,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp)
        )
    }
}

@Composable
private fun ShowcaseHighlightCard(
    project: PortfolioProject,
    onClick: () -> Unit,
    onCategoryClick: () -> Unit
) {
    val accent = categoryAccentColor(project.category)
    Surface(
        modifier = Modifier
            .width(216.dp)
            .clickable(onClick = onClick)
            .testTag("highlight_card_${project.id}"),
        shape = RoundedCornerShape(20.dp),
        color = SurfaceCard,
        border = BorderStroke(1.dp, BorderSubtle)
    ) {
        Box {
            PortfolioArtworkImage(
                artworkRes = project.artworkRes,
                contentDescription = project.title,
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(3f / 4f)
            )
            Box(
                modifier = Modifier
                    .matchParentSize()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                Color.Transparent,
                                Color.Transparent,
                                ObsidianBg.copy(alpha = 0.88f),
                                ObsidianBg
                            )
                        )
                    )
            )
            Column(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(14.dp)
            ) {
                Surface(
                    shape = RoundedCornerShape(6.dp),
                    color = accent.copy(alpha = 0.18f),
                    border = BorderStroke(1.dp, accent.copy(alpha = 0.55f)),
                    onClick = onCategoryClick
                ) {
                    Text(
                        text = project.category.shortLabel.uppercase(),
                        style = MaterialTheme.typography.labelSmall.copy(fontSize = 9.5.sp),
                        color = accent,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = project.title,
                    style = MaterialTheme.typography.titleMedium,
                    color = ChalkWhite,
                    maxLines = 1
                )
                Text(
                    text = project.subtitle,
                    style = MaterialTheme.typography.bodyMedium.copy(fontSize = 12.sp),
                    color = SilverBody,
                    maxLines = 1
                )
            }
        }
    }
}
