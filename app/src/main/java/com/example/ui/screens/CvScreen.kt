package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Download
import androidx.compose.material.icons.rounded.Share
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
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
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
import com.example.ui.theme.VioletPrimary

@Composable
fun CvScreen(
    onPrintSavePdf: () -> Unit,
    onSharePdf: () -> Unit,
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
                SectionEyebrow(text = "Curriculum Vitae")
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "CV / Resume Preview",
                    style = MaterialTheme.typography.displaySmall,
                    color = ChalkWhite
                )

                Spacer(modifier = Modifier.height(20.dp))

                // Primary electric violet Print / Save PDF CTA matching screenshot
                Button(
                    onClick = onPrintSavePdf,
                    shape = RoundedCornerShape(999.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = VioletPrimary,
                        contentColor = ObsidianBg
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(54.dp)
                        .testTag("cv_print_pdf_button")
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Download,
                        contentDescription = null,
                        modifier = Modifier.size(19.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = stringResource(R.string.btn_print_save_cv),
                        style = MaterialTheme.typography.labelLarge.copy(
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold
                        )
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))

                OutlinedButton(
                    onClick = onSharePdf,
                    shape = RoundedCornerShape(999.dp),
                    border = BorderStroke(1.dp, BorderSubtle),
                    colors = ButtonDefaults.outlinedButtonColors(
                        containerColor = SurfaceCard,
                        contentColor = ChalkWhite
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .testTag("cv_share_pdf_button")
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Share,
                        contentDescription = stringResource(R.string.cd_share_cv),
                        modifier = Modifier.size(17.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = stringResource(R.string.btn_share_cv),
                        style = MaterialTheme.typography.labelLarge
                    )
                }

                Spacer(modifier = Modifier.height(24.dp))

                // Full dark resume preview card
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(24.dp),
                    color = SurfaceCard,
                    border = BorderStroke(1.dp, BorderSubtle)
                ) {
                    Column(modifier = Modifier.padding(24.dp)) {
                        Text(
                            text = profile.name,
                            style = MaterialTheme.typography.displaySmall.copy(fontSize = 36.sp),
                            color = ChalkWhite
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = profile.roleLine,
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold),
                            color = ElectricViolet
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = profile.locationFull,
                            style = MaterialTheme.typography.bodyMedium,
                            color = SilverBody
                        )

                        Spacer(modifier = Modifier.height(18.dp))

                        CvMetaRow(label = "Phone:", value = profile.phone)
                        Spacer(modifier = Modifier.height(6.dp))
                        CvMetaRow(label = "Email:", value = profile.email)
                        Spacer(modifier = Modifier.height(6.dp))
                        CvMetaRow(label = "Instagram:", value = profile.instagramHandle)

                        Spacer(modifier = Modifier.height(24.dp))
                        HorizontalDivider(color = BorderSubtle)
                        Spacer(modifier = Modifier.height(22.dp))

                        Text(
                            text = "PROFESSIONAL SUMMARY",
                            style = MaterialTheme.typography.labelMedium.copy(letterSpacing = 1.8.sp),
                            color = MutedLabel
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            text = profile.professionalSummary,
                            style = MaterialTheme.typography.bodyLarge.copy(lineHeight = 25.sp),
                            color = SilverBody
                        )

                        Spacer(modifier = Modifier.height(28.dp))

                        Text(
                            text = "EXPERIENCE",
                            style = MaterialTheme.typography.labelMedium.copy(letterSpacing = 1.8.sp),
                            color = MutedLabel
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.Top
                        ) {
                            Text(
                                text = profile.experienceTitle,
                                style = MaterialTheme.typography.titleMedium.copy(
                                    fontSize = 16.5.sp,
                                    fontWeight = FontWeight.Bold
                                ),
                                color = ChalkWhite,
                                modifier = Modifier
                                    .weight(1f)
                                    .padding(end = 12.dp)
                            )
                            Text(
                                text = "3\nYears",
                                style = MaterialTheme.typography.bodyMedium.copy(
                                    lineHeight = 18.sp,
                                    fontWeight = FontWeight.Medium
                                ),
                                color = SilverBody
                            )
                        }
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            text = profile.experienceSummary,
                            style = MaterialTheme.typography.bodyLarge.copy(lineHeight = 24.sp),
                            color = SilverBody
                        )

                        Spacer(modifier = Modifier.height(28.dp))

                        Text(
                            text = "CORE TOOLS",
                            style = MaterialTheme.typography.labelMedium.copy(letterSpacing = 1.8.sp),
                            color = MutedLabel
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        profile.coreTools.forEach { tool ->
                            CvBulletItem(text = tool)
                        }

                        Spacer(modifier = Modifier.height(26.dp))

                        Text(
                            text = "SPECIALTIES",
                            style = MaterialTheme.typography.labelMedium.copy(letterSpacing = 1.8.sp),
                            color = MutedLabel
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        profile.specialties.forEach { specialty ->
                            CvBulletItem(text = specialty)
                        }
                    }
                }

                MciFooter()
            }
        }
    }
}

@Composable
private fun CvMetaRow(label: String, value: String) {
    Text(
        text = buildAnnotatedString {
            withStyle(SpanStyle(color = MutedLabel)) {
                append("$label ")
            }
            withStyle(SpanStyle(color = ChalkWhite, fontWeight = FontWeight.Medium)) {
                append(value)
            }
        },
        style = MaterialTheme.typography.bodyMedium.copy(fontSize = 14.5.sp)
    )
}

@Composable
private fun CvBulletItem(text: String) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.padding(vertical = 4.dp)
    ) {
        Box(
            modifier = Modifier
                .size(5.dp)
                .clip(CircleShape)
                .background(SilverBody)
        )
        Spacer(modifier = Modifier.width(12.dp))
        Text(
            text = text,
            style = MaterialTheme.typography.bodyLarge,
            color = SilverBody
        )
    }
}
