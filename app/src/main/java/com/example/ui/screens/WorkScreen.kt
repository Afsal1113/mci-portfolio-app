package com.example.ui.screens

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.PortfolioCategory
import com.example.data.PortfolioProject
import com.example.ui.components.MciFooter
import com.example.ui.components.PortfolioArtworkImage
import com.example.ui.components.SectionEyebrow
import com.example.ui.components.categoryAccentColor
import com.example.ui.theme.BorderSubtle
import com.example.ui.theme.BorderViolet
import com.example.ui.theme.ChalkWhite
import com.example.ui.theme.ElectricViolet
import com.example.ui.theme.MutedLabel
import com.example.ui.theme.ObsidianBg
import com.example.ui.theme.SilverBody
import com.example.ui.theme.SurfaceCard
import com.example.ui.theme.SurfaceElevated

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun WorkScreen(
    projects: List<PortfolioProject>,
    selectedCategory: PortfolioCategory,
    searchQuery: String,
    favoritesOnly: Boolean,
    favoriteIds: Set<Int>,
    onSelectCategory: (PortfolioCategory) -> Unit,
    onSearchChange: (String) -> Unit,
    onToggleFavoritesOnly: () -> Unit,
    onToggleFavorite: (Int) -> Unit,
    onOpenProject: (PortfolioProject) -> Unit,
    modifier: Modifier = Modifier
) {
    BoxWithConstraints(modifier = modifier.fillMaxSize()) {
        val columns = if (maxWidth >= 680.dp) 3 else 2

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(horizontal = 20.dp, vertical = 20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Column(modifier = Modifier.fillMaxWidth()) {
                    SectionEyebrow(text = "Selected Archive")
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Featured Portfolio",
                        style = MaterialTheme.typography.displaySmall,
                        color = ChalkWhite
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = "20 handcrafted graphic design projects spanning festive creatives, photo manipulation, product ads, automotive posters, and typography.",
                        style = MaterialTheme.typography.bodyLarge,
                        color = SilverBody
                    )

                    Spacer(modifier = Modifier.height(18.dp))

                    // Search + Shortlist row
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        OutlinedTextField(
                            value = searchQuery,
                            onValueChange = onSearchChange,
                            placeholder = {
                                Text(
                                    text = "Search posters, Ps, Ai...",
                                    color = MutedLabel,
                                    style = MaterialTheme.typography.bodyMedium
                                )
                            },
                            leadingIcon = {
                                Icon(
                                    imageVector = Icons.Rounded.Search,
                                    contentDescription = null,
                                    tint = MutedLabel,
                                    modifier = Modifier.size(20.dp)
                                )
                            },
                            trailingIcon = {
                                if (searchQuery.isNotEmpty()) {
                                    IconButton(
                                        onClick = { onSearchChange("") },
                                        modifier = Modifier.testTag("work_search_clear")
                                    ) {
                                        Icon(
                                            imageVector = Icons.Rounded.Close,
                                            contentDescription = "Clear search",
                                            tint = SilverBody,
                                            modifier = Modifier.size(18.dp)
                                        )
                                    }
                                }
                            },
                            singleLine = true,
                            shape = RoundedCornerShape(16.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedContainerColor = SurfaceCard,
                                unfocusedContainerColor = SurfaceCard,
                                focusedBorderColor = BorderViolet,
                                unfocusedBorderColor = BorderSubtle,
                                focusedTextColor = ChalkWhite,
                                unfocusedTextColor = ChalkWhite,
                                cursorColor = ElectricViolet
                            ),
                            modifier = Modifier
                                .weight(1f)
                                .testTag("work_search_input")
                        )

                        Surface(
                            shape = RoundedCornerShape(16.dp),
                            color = if (favoritesOnly) ElectricViolet.copy(alpha = 0.18f) else SurfaceCard,
                            border = BorderStroke(
                                1.dp,
                                if (favoritesOnly) BorderViolet else BorderSubtle
                            )
                        ) {
                            IconButton(
                                onClick = onToggleFavoritesOnly,
                                modifier = Modifier
                                    .size(52.dp)
                                    .testTag("work_favorites_filter")
                            ) {
                                Icon(
                                    imageVector = if (favoritesOnly) Icons.Rounded.Favorite else Icons.Outlined.FavoriteBorder,
                                    contentDescription = "Show shortlisted works",
                                    tint = if (favoritesOnly) ElectricViolet else SilverBody,
                                    modifier = Modifier.size(22.dp)
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    // Category Filter Pills (matching exact screenshot flow!)
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        PortfolioCategory.entries.forEach { category ->
                            val isSelected = category == selectedCategory
                            val bg by animateColorAsState(
                                targetValue = if (isSelected) ChalkWhite else SurfaceCard,
                                label = "chip_bg"
                            )
                            val fg by animateColorAsState(
                                targetValue = if (isSelected) ObsidianBg else SilverBody,
                                label = "chip_fg"
                            )
                            Surface(
                                shape = RoundedCornerShape(999.dp),
                                color = bg,
                                border = BorderStroke(
                                    1.dp,
                                    if (isSelected) ChalkWhite else BorderSubtle
                                ),
                                onClick = { onSelectCategory(category) },
                                modifier = Modifier.testTag("filter_chip_${category.name.lowercase()}")
                            ) {
                                Text(
                                    text = category.label,
                                    style = MaterialTheme.typography.labelLarge.copy(
                                        fontSize = 12.5.sp,
                                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
                                    ),
                                    color = fg,
                                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 13.dp)
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))
                    Text(
                        text = if (favoritesOnly) {
                            "Showing ${projects.size} shortlisted project${if (projects.size == 1) "" else "s"}"
                        } else {
                            "Showing ${projects.size} work${if (projects.size == 1) "" else "s"}"
                        },
                        style = MaterialTheme.typography.labelSmall,
                        color = MutedLabel
                    )
                }
            }

            if (projects.isEmpty()) {
                item {
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 24.dp),
                        shape = RoundedCornerShape(22.dp),
                        color = SurfaceCard,
                        border = BorderStroke(1.dp, BorderSubtle)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 24.dp, vertical = 36.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Icon(
                                imageVector = if (favoritesOnly) Icons.Outlined.FavoriteBorder else Icons.Rounded.Search,
                                contentDescription = null,
                                tint = ElectricViolet,
                                modifier = Modifier.size(34.dp)
                            )
                            Spacer(modifier = Modifier.height(12.dp))
                            Text(
                                text = if (favoritesOnly) "No shortlisted works yet" else "No matching projects",
                                style = MaterialTheme.typography.titleMedium,
                                color = ChalkWhite
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = if (favoritesOnly) {
                                    "Tap the heart icon on any design to save your favorites for quick reference."
                                } else {
                                    "Try clearing the search or picking a different category pill."
                                },
                                style = MaterialTheme.typography.bodyMedium,
                                color = SilverBody,
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                }
            } else {
                val rows = projects.chunked(columns)
                items(rows.size) { rowIndex ->
                    val rowItems = rows[rowIndex]
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        rowItems.forEach { project ->
                            PortfolioGridCard(
                                project = project,
                                isFavorite = favoriteIds.contains(project.id),
                                onToggleFavorite = { onToggleFavorite(project.id) },
                                onClick = { onOpenProject(project) },
                                modifier = Modifier.weight(1f)
                            )
                        }
                        repeat(columns - rowItems.size) {
                            Spacer(modifier = Modifier.weight(1f))
                        }
                    }
                }
            }

            item { MciFooter() }
        }
    }
}

@Composable
private fun PortfolioGridCard(
    project: PortfolioProject,
    isFavorite: Boolean,
    onToggleFavorite: () -> Unit,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val accent = categoryAccentColor(project.category)
    Surface(
        modifier = modifier
            .clickable(onClick = onClick)
            .testTag("project_card_${project.id}"),
        shape = RoundedCornerShape(18.dp),
        color = SurfaceCard,
        border = BorderStroke(1.dp, BorderSubtle)
    ) {
        Column {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(3f / 3.7f)
            ) {
                PortfolioArtworkImage(
                    artworkRes = project.artworkRes,
                    contentDescription = project.title,
                    modifier = Modifier.fillMaxSize()
                )
                Box(
                    modifier = Modifier
                        .matchParentSize()
                        .background(
                            Brush.verticalGradient(
                                listOf(
                                    ObsidianBg.copy(alpha = 0.45f),
                                    Color.Transparent,
                                    ObsidianBg.copy(alpha = 0.7f)
                                )
                            )
                        )
                )

                // Index badge top-left
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = ObsidianBg.copy(alpha = 0.75f),
                    border = BorderStroke(1.dp, BorderSubtle),
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(10.dp)
                ) {
                    Text(
                        text = "#${project.id.toString().padStart(2, '0')}",
                        style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp),
                        color = ChalkWhite,
                        modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp)
                    )
                }

                // Shortlist heart top-right (48dp touch target)
                Box(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(2.dp)
                ) {
                    IconButton(
                        onClick = onToggleFavorite,
                        modifier = Modifier.testTag("favorite_button_${project.id}")
                    ) {
                        Box(
                            modifier = Modifier
                                .size(32.dp)
                                .background(ObsidianBg.copy(alpha = 0.65f), CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = if (isFavorite) Icons.Rounded.Favorite else Icons.Outlined.FavoriteBorder,
                                contentDescription = stringResource(
                                    if (isFavorite) R.string.cd_favorite_remove else R.string.cd_favorite_add
                                ),
                                tint = if (isFavorite) ElectricViolet else ChalkWhite,
                                modifier = Modifier.size(16.dp)
                            )
                        }
                    }
                }

                // Software tags bottom-left
                Row(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(10.dp),
                    horizontalArrangement = Arrangement.spacedBy(5.dp)
                ) {
                    project.software.forEach { tool ->
                        Surface(
                            shape = RoundedCornerShape(6.dp),
                            color = SurfaceElevated.copy(alpha = 0.92f),
                            border = BorderStroke(1.dp, accent.copy(alpha = 0.6f))
                        ) {
                            Text(
                                text = tool,
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontSize = 9.5.sp,
                                    fontWeight = FontWeight.Bold
                                ),
                                color = accent,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                        }
                    }
                }
            }

            Column(modifier = Modifier.padding(12.dp)) {
                Text(
                    text = project.title,
                    style = MaterialTheme.typography.titleMedium.copy(fontSize = 14.5.sp),
                    color = ChalkWhite,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(3.dp))
                Text(
                    text = project.subtitle,
                    style = MaterialTheme.typography.bodyMedium.copy(fontSize = 12.sp),
                    color = MutedLabel,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}
