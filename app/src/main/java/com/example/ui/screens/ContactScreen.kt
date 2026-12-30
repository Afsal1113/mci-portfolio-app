package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.Chat
import androidx.compose.material.icons.rounded.ContentCopy
import androidx.compose.material.icons.rounded.EditNote
import androidx.compose.material.icons.rounded.Email
import androidx.compose.material.icons.rounded.LocationOn
import androidx.compose.material.icons.rounded.Phone
import androidx.compose.material.icons.rounded.PhotoCamera
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.PortfolioRepository
import com.example.ui.components.MciFooter
import com.example.ui.components.SectionEyebrow
import com.example.ui.theme.BorderSubtle
import com.example.ui.theme.ChalkWhite
import com.example.ui.theme.ElectricViolet
import com.example.ui.theme.MutedLabel
import com.example.ui.theme.ObsidianBg
import com.example.ui.theme.SilverBody
import com.example.ui.theme.SurfaceCard
import com.example.ui.theme.SurfaceElevated
import com.example.ui.theme.VioletPrimary
import com.example.ui.theme.WhatsAppDarkInk
import com.example.ui.theme.WhatsAppEmerald

@Composable
fun ContactScreen(
    onOpenContactForm: () -> Unit,
    onWhatsAppClick: () -> Unit,
    onEmailClick: () -> Unit,
    onPhoneClick: () -> Unit,
    onLocationClick: () -> Unit,
    onInstagramClick: () -> Unit,
    onCopyField: (label: String, value: String) -> Unit,
    modifier: Modifier = Modifier
) {
    val profile = PortfolioRepository.profile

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
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(26.dp),
                    color = SurfaceCard,
                    border = BorderStroke(1.dp, BorderSubtle)
                ) {
                    Column(modifier = Modifier.padding(24.dp)) {
                        SectionEyebrow(text = "Start a Project")
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            text = "Let’s create\nsomething bold\ntogether.",
                            style = MaterialTheme.typography.displayLarge.copy(
                                fontSize = 36.sp,
                                lineHeight = 42.sp
                            ),
                            color = ChalkWhite
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        Text(
                            text = "Looking for a dedicated graphic designer for posters, social media campaigns, product ads, or creative manipulations? Reach out directly via WhatsApp, phone, or email.",
                            style = MaterialTheme.typography.bodyLarge.copy(lineHeight = 25.sp),
                            color = SilverBody
                        )

                        Spacer(modifier = Modifier.height(24.dp))

                        // Dedicated Contact Form page CTA
                        Button(
                            onClick = onOpenContactForm,
                            shape = RoundedCornerShape(999.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = VioletPrimary,
                                contentColor = ObsidianBg
                            ),
                            contentPadding = PaddingValues(horizontal = 24.dp, vertical = 14.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(54.dp)
                                .testTag("contact_open_form_button")
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.EditNote,
                                contentDescription = null,
                                modifier = Modifier.size(20.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = stringResource(R.string.btn_open_contact_form),
                                style = MaterialTheme.typography.labelLarge.copy(
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        // WhatsApp emerald pill
                        Button(
                            onClick = onWhatsAppClick,
                            shape = RoundedCornerShape(999.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = WhatsAppEmerald,
                                contentColor = WhatsAppDarkInk
                            ),
                            contentPadding = PaddingValues(horizontal = 24.dp, vertical = 14.dp),
                            modifier = Modifier
                                .height(54.dp)
                                .testTag("contact_whatsapp_button")
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Chat,
                                contentDescription = null,
                                modifier = Modifier.size(19.dp)
                            )
                            Spacer(modifier = Modifier.width(10.dp))
                            Text(
                                text = stringResource(R.string.btn_whatsapp),
                                style = MaterialTheme.typography.labelLarge.copy(
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            )
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        // Email outlined pill
                        OutlinedButton(
                            onClick = onEmailClick,
                            shape = RoundedCornerShape(999.dp),
                            border = BorderStroke(1.dp, BorderSubtle),
                            colors = ButtonDefaults.outlinedButtonColors(
                                containerColor = SurfaceElevated,
                                contentColor = ChalkWhite
                            ),
                            contentPadding = PaddingValues(horizontal = 26.dp, vertical = 14.dp),
                            modifier = Modifier
                                .height(52.dp)
                                .testTag("contact_email_button")
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Email,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = stringResource(R.string.btn_email_afsal),
                                style = MaterialTheme.typography.labelLarge.copy(fontSize = 15.sp)
                            )
                        }

                        Spacer(modifier = Modifier.height(28.dp))

                        // Stacked contact info cards matching screenshot
                        ContactInfoCard(
                            label = "PHONE",
                            value = profile.phone,
                            icon = Icons.Rounded.Phone,
                            valueColor = ChalkWhite,
                            onClick = onPhoneClick,
                            onCopy = { onCopyField("Phone", profile.phone) },
                            testTag = "contact_card_phone"
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        ContactInfoCard(
                            label = "EMAIL",
                            value = profile.email,
                            icon = Icons.Rounded.Email,
                            valueColor = ChalkWhite,
                            onClick = onEmailClick,
                            onCopy = { onCopyField("Email", profile.email) },
                            testTag = "contact_card_email"
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        ContactInfoCard(
                            label = "LOCATION",
                            value = "Malampuzha, Palakkad, Kerala",
                            icon = Icons.Rounded.LocationOn,
                            valueColor = ChalkWhite,
                            onClick = onLocationClick,
                            onCopy = { onCopyField("Location", "Malampuzha, Palakkad, Kerala") },
                            testTag = "contact_card_location"
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        ContactInfoCard(
                            label = "INSTAGRAM",
                            value = profile.instagramHandle,
                            icon = Icons.Rounded.PhotoCamera,
                            valueColor = ElectricViolet,
                            onClick = onInstagramClick,
                            onCopy = { onCopyField("Instagram", profile.instagramHandle) },
                            testTag = "contact_card_instagram"
                        )
                    }
                }

                MciFooter()
            }
        }
    }
}

@Composable
private fun ContactInfoCard(
    label: String,
    value: String,
    icon: ImageVector,
    valueColor: Color,
    onClick: () -> Unit,
    onCopy: () -> Unit,
    testTag: String
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .testTag(testTag),
        shape = RoundedCornerShape(18.dp),
        color = ObsidianBg.copy(alpha = 0.72f),
        border = BorderStroke(1.dp, BorderSubtle)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 18.dp, end = 6.dp, top = 14.dp, bottom = 14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.weight(1f)
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = if (valueColor == ElectricViolet) ElectricViolet else MutedLabel,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Text(
                        text = label,
                        style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 1.6.sp),
                        color = MutedLabel
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = value,
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontSize = 15.5.sp,
                            fontWeight = FontWeight.SemiBold
                        ),
                        color = valueColor
                    )
                }
            }
            IconButton(
                onClick = onCopy,
                modifier = Modifier.testTag("${testTag}_copy")
            ) {
                Icon(
                    imageVector = Icons.Rounded.ContentCopy,
                    contentDescription = stringResource(R.string.cd_copy),
                    tint = MutedLabel,
                    modifier = Modifier.size(17.dp)
                )
            }
        }
    }
}
