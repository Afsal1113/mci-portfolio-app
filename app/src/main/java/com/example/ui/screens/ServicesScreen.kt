package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.AutoAwesomeMosaic
import androidx.compose.material.icons.rounded.AutoFixHigh
import androidx.compose.material.icons.rounded.Campaign
import androidx.compose.material.icons.rounded.Checkroom
import androidx.compose.material.icons.rounded.Inventory2
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.DesignService
import com.example.data.PortfolioRepository
import com.example.ui.components.HonestScopeCard
import com.example.ui.components.MciFooter
import com.example.ui.components.SectionEyebrow
import com.example.ui.theme.BorderSubtle
import com.example.ui.theme.BorderViolet
import com.example.ui.theme.ChalkWhite
import com.example.ui.theme.ElectricViolet
import com.example.ui.theme.SilverBody
import com.example.ui.theme.SurfaceCard
import com.example.ui.theme.SurfaceElevated
import com.example.ui.theme.VioletTintContainer

@Composable
fun ServicesScreen(
    onInquireService: (DesignService) -> Unit,
    modifier: Modifier = Modifier
) {
    val services = PortfolioRepository.services

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 22.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 680.dp)
            ) {
                SectionEyebrow(text = "Core Capabilities")
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Design Services",
                    style = MaterialTheme.typography.displaySmall,
                    color = ChalkWhite
                )
                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = "Focused manual craftsmanship in Adobe Photoshop & Illustrator. Tap any service to open a pre-filled project inquiry form.",
                    style = MaterialTheme.typography.bodyLarge,
                    color = SilverBody
                )
                Spacer(modifier = Modifier.height(22.dp))
            }
        }

        items(services, key = { it.number }) { service ->
            ServiceCard(
                service = service,
                icon = serviceIcon(service.number),
                onClick = { onInquireService(service) },
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 680.dp)
                    .padding(bottom = 14.dp)
            )
        }

        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 680.dp)
            ) {
                Spacer(modifier = Modifier.height(10.dp))
                HonestScopeCard()
                MciFooter()
            }
        }
    }
}

private fun serviceIcon(number: String): ImageVector = when (number) {
    "01" -> Icons.Rounded.Campaign
    "02" -> Icons.Rounded.AutoAwesomeMosaic
    "03" -> Icons.Rounded.AutoFixHigh
    "04" -> Icons.Rounded.Inventory2
    "05" -> Icons.Rounded.Checkroom
    else -> Icons.Rounded.MenuBook
}

@Composable
private fun ServiceCard(
    service: DesignService,
    icon: ImageVector,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier
            .clickable(onClick = onClick)
            .testTag("service_card_${service.number}"),
        shape = RoundedCornerShape(22.dp),
        color = SurfaceCard,
        border = BorderStroke(
            width = 1.dp,
            color = if (service.highlightBorder) BorderViolet.copy(alpha = 0.85f) else BorderSubtle
        )
    ) {
        Column(modifier = Modifier.padding(22.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = service.number,
                    style = MaterialTheme.typography.labelMedium.copy(
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.0.sp
                    ),
                    color = ElectricViolet
                )
                Surface(
                    modifier = Modifier.size(38.dp),
                    shape = RoundedCornerShape(11.dp),
                    color = if (service.highlightBorder) VioletTintContainer else SurfaceElevated,
                    border = BorderStroke(
                        1.dp,
                        if (service.highlightBorder) BorderViolet else BorderSubtle
                    )
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = icon,
                            contentDescription = null,
                            tint = if (service.highlightBorder) ElectricViolet else ChalkWhite,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = service.title,
                style = MaterialTheme.typography.headlineMedium.copy(fontSize = 21.sp),
                color = ChalkWhite
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = service.description,
                style = MaterialTheme.typography.bodyLarge.copy(lineHeight = 23.sp),
                color = SilverBody
            )

            Spacer(modifier = Modifier.height(16.dp))
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Text(
                    text = "Request this service",
                    style = MaterialTheme.typography.labelLarge.copy(fontSize = 12.5.sp),
                    color = ElectricViolet
                )
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                    contentDescription = null,
                    tint = ElectricViolet,
                    modifier = Modifier.size(15.dp)
                )
            }
        }
    }
}
