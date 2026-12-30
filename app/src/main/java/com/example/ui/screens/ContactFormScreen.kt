package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Chat
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.ContentCopy
import androidx.compose.material.icons.rounded.Email
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.Phone
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.PortfolioRepository
import com.example.ui.InquiryFormState
import com.example.ui.InquiryTimeline
import com.example.ui.components.MciFooter
import com.example.ui.components.SectionEyebrow
import com.example.ui.components.StudioDotGridBackdrop
import com.example.ui.theme.BorderSubtle
import com.example.ui.theme.BorderViolet
import com.example.ui.theme.ChalkWhite
import com.example.ui.theme.ElectricViolet
import com.example.ui.theme.LiveMint
import com.example.ui.theme.MutedLabel
import com.example.ui.theme.ObsidianBg
import com.example.ui.theme.SilverBody
import com.example.ui.theme.SurfaceCard
import com.example.ui.theme.SurfaceElevated
import com.example.ui.theme.VioletPrimary
import com.example.ui.theme.WhatsAppDarkInk
import com.example.ui.theme.WhatsAppEmerald

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ContactFormScreen(
    form: InquiryFormState,
    onNameChange: (String) -> Unit,
    onContactChange: (String) -> Unit,
    onServiceSelect: (String) -> Unit,
    onTimelineSelect: (InquiryTimeline) -> Unit,
    onMessageChange: (String) -> Unit,
    onSendViaWhatsApp: () -> Unit,
    onSendViaEmail: () -> Unit,
    onCopyMessage: (String) -> Unit,
    onResetForm: () -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler(onBack = onBack)

    val services = PortfolioRepository.services
    val errorColor = MaterialTheme.colorScheme.error

    Surface(
        modifier = modifier.fillMaxSize(),
        color = ObsidianBg
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            StudioDotGridBackdrop(showVioletGlow = true)

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .statusBarsPadding()
                    .navigationBarsPadding()
                    .imePadding()
            ) {
                // Dedicated sub-page top bar
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(ObsidianBg.copy(alpha = 0.94f))
                        .padding(horizontal = 10.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        IconButton(
                            onClick = onBack,
                            modifier = Modifier.testTag("inquiry_back_button")
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                                contentDescription = stringResource(R.string.cd_back),
                                tint = ChalkWhite
                            )
                        }
                        Spacer(modifier = Modifier.width(6.dp))
                        Column {
                            Text(
                                text = "Send a Message",
                                style = MaterialTheme.typography.titleMedium,
                                color = ChalkWhite
                            )
                            Text(
                                text = "PROJECT INQUIRY • MCI",
                                style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 1.4.sp),
                                color = MutedLabel
                            )
                        }
                    }

                    IconButton(
                        onClick = onResetForm,
                        modifier = Modifier.testTag("inquiry_reset_button")
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Refresh,
                            contentDescription = "Clear form",
                            tint = SilverBody,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
                HorizontalDivider(color = BorderSubtle.copy(alpha = 0.7f))

                // Scrollable form body
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .verticalScroll(rememberScrollState())
                        .padding(horizontal = 20.dp, vertical = 22.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 640.dp)
                    ) {
                        SectionEyebrow(text = "Project Brief Form")
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "Tell Afsal about\nyour project.",
                            style = MaterialTheme.typography.displaySmall.copy(
                                fontSize = 32.sp,
                                lineHeight = 38.sp
                            ),
                            color = ChalkWhite
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        Text(
                            text = "Fill in your details below and launch your formatted project brief directly in WhatsApp or Email.",
                            style = MaterialTheme.typography.bodyLarge,
                            color = SilverBody
                        )

                        Spacer(modifier = Modifier.height(20.dp))

                        // Sent confirmation banner when user dispatches a message
                        AnimatedVisibility(visible = form.lastSentSummary != null) {
                            val summary = form.lastSentSummary.orEmpty()
                            Surface(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(bottom = 18.dp),
                                shape = RoundedCornerShape(20.dp),
                                color = LiveMint.copy(alpha = 0.1f),
                                border = BorderStroke(1.dp, LiveMint.copy(alpha = 0.55f))
                            ) {
                                Column(modifier = Modifier.padding(18.dp)) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Icon(
                                            imageVector = Icons.Rounded.CheckCircle,
                                            contentDescription = null,
                                            tint = LiveMint,
                                            modifier = Modifier.size(20.dp)
                                        )
                                        Spacer(modifier = Modifier.width(8.dp))
                                        Text(
                                            text = "Inquiry ready via ${form.lastSentChannel ?: "app"}",
                                            style = MaterialTheme.typography.titleMedium.copy(fontSize = 15.sp),
                                            color = ChalkWhite
                                        )
                                    }
                                    Spacer(modifier = Modifier.height(8.dp))
                                    Text(
                                        text = summary,
                                        style = MaterialTheme.typography.bodyMedium.copy(
                                            fontSize = 12.5.sp,
                                            lineHeight = 19.sp
                                        ),
                                        color = SilverBody
                                    )
                                    Spacer(modifier = Modifier.height(12.dp))
                                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                                        OutlinedButton(
                                            onClick = { onCopyMessage(summary) },
                                            shape = RoundedCornerShape(999.dp),
                                            border = BorderStroke(1.dp, BorderSubtle),
                                            modifier = Modifier
                                                .height(48.dp)
                                                .testTag("inquiry_copy_summary_button")
                                        ) {
                                            Icon(
                                                imageVector = Icons.Rounded.ContentCopy,
                                                contentDescription = null,
                                                modifier = Modifier.size(16.dp),
                                                tint = ChalkWhite
                                            )
                                            Spacer(modifier = Modifier.width(6.dp))
                                            Text(
                                                text = "Copy Message",
                                                color = ChalkWhite,
                                                style = MaterialTheme.typography.labelLarge.copy(fontSize = 13.sp)
                                            )
                                        }
                                        OutlinedButton(
                                            onClick = onResetForm,
                                            shape = RoundedCornerShape(999.dp),
                                            border = BorderStroke(1.dp, LiveMint.copy(alpha = 0.5f)),
                                            modifier = Modifier
                                                .height(48.dp)
                                                .testTag("inquiry_new_message_button")
                                        ) {
                                            Text(
                                                text = "New Inquiry",
                                                color = LiveMint,
                                                style = MaterialTheme.typography.labelLarge.copy(fontSize = 13.sp)
                                            )
                                        }
                                    }
                                }
                            }
                        }

                        // Form card
                        Surface(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(24.dp),
                            color = SurfaceCard,
                            border = BorderStroke(1.dp, BorderSubtle)
                        ) {
                            Column(modifier = Modifier.padding(20.dp)) {
                                // Client Name
                                FieldLabel(text = "YOUR NAME *")
                                Spacer(modifier = Modifier.height(8.dp))
                                OutlinedTextField(
                                    value = form.clientName,
                                    onValueChange = onNameChange,
                                    placeholder = { Text("e.g. Rahul Menon", color = MutedLabel) },
                                    leadingIcon = {
                                        Icon(
                                            imageVector = Icons.Rounded.Person,
                                            contentDescription = null,
                                            tint = MutedLabel,
                                            modifier = Modifier.size(20.dp)
                                        )
                                    },
                                    isError = form.nameError != null,
                                    supportingText = form.nameError?.let { err ->
                                        { Text(err, color = errorColor) }
                                    },
                                    singleLine = true,
                                    keyboardOptions = KeyboardOptions(
                                        capitalization = KeyboardCapitalization.Words,
                                        imeAction = ImeAction.Next
                                    ),
                                    shape = RoundedCornerShape(16.dp),
                                    colors = inquiryTextFieldColors(),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .testTag("inquiry_name_input")
                                )

                                Spacer(modifier = Modifier.height(14.dp))

                                // Phone or Email
                                FieldLabel(text = "PHONE / WHATSAPP OR EMAIL *")
                                Spacer(modifier = Modifier.height(8.dp))
                                OutlinedTextField(
                                    value = form.clientContact,
                                    onValueChange = onContactChange,
                                    placeholder = { Text("+91 98765 43210 or email", color = MutedLabel) },
                                    leadingIcon = {
                                        Icon(
                                            imageVector = Icons.Rounded.Phone,
                                            contentDescription = null,
                                            tint = MutedLabel,
                                            modifier = Modifier.size(20.dp)
                                        )
                                    },
                                    isError = form.contactError != null,
                                    supportingText = form.contactError?.let { err ->
                                        { Text(err, color = errorColor) }
                                    },
                                    singleLine = true,
                                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
                                    shape = RoundedCornerShape(16.dp),
                                    colors = inquiryTextFieldColors(),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .testTag("inquiry_contact_input")
                                )

                                Spacer(modifier = Modifier.height(18.dp))

                                // Service selector
                                FieldLabel(text = "SERVICE NEEDED")
                                Spacer(modifier = Modifier.height(10.dp))
                                FlowRow(
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    verticalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    services.forEach { service ->
                                        val isSelected = form.selectedService == service.title
                                        val chipBg by animateColorAsState(
                                            targetValue = if (isSelected) VioletPrimary else SurfaceElevated,
                                            label = "service_chip_bg"
                                        )
                                        val chipFg by animateColorAsState(
                                            targetValue = if (isSelected) ObsidianBg else SilverBody,
                                            label = "service_chip_fg"
                                        )
                                        Surface(
                                            shape = RoundedCornerShape(999.dp),
                                            color = chipBg,
                                            border = BorderStroke(
                                                1.dp,
                                                if (isSelected) VioletPrimary else BorderSubtle
                                            ),
                                            onClick = { onServiceSelect(service.title) },
                                            modifier = Modifier.testTag("inquiry_service_${service.number}")
                                        ) {
                                            Text(
                                                text = service.title,
                                                style = MaterialTheme.typography.labelLarge.copy(
                                                    fontSize = 12.5.sp,
                                                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
                                                ),
                                                color = chipFg,
                                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp)
                                            )
                                        }
                                    }
                                }

                                Spacer(modifier = Modifier.height(20.dp))

                                // Timeline selector
                                FieldLabel(text = "PREFERRED TIMELINE")
                                Spacer(modifier = Modifier.height(10.dp))
                                FlowRow(
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    verticalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    InquiryTimeline.entries.forEach { timeline ->
                                        val isSelected = form.timeline == timeline
                                        Surface(
                                            shape = RoundedCornerShape(999.dp),
                                            color = if (isSelected) ChalkWhite else SurfaceElevated,
                                            border = BorderStroke(
                                                1.dp,
                                                if (isSelected) ChalkWhite else BorderSubtle
                                            ),
                                            onClick = { onTimelineSelect(timeline) },
                                            modifier = Modifier.testTag("inquiry_timeline_${timeline.name.lowercase()}")
                                        ) {
                                            Text(
                                                text = timeline.label,
                                                style = MaterialTheme.typography.labelLarge.copy(
                                                    fontSize = 12.sp,
                                                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
                                                ),
                                                color = if (isSelected) ObsidianBg else SilverBody,
                                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp)
                                            )
                                        }
                                    }
                                }

                                Spacer(modifier = Modifier.height(20.dp))

                                // Project brief message
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    FieldLabel(text = "PROJECT DETAILS / MESSAGE *")
                                    Text(
                                        text = "${form.message.length}/600",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MutedLabel
                                    )
                                }
                                Spacer(modifier = Modifier.height(8.dp))
                                OutlinedTextField(
                                    value = form.message,
                                    onValueChange = onMessageChange,
                                    placeholder = {
                                        Text(
                                            text = "Describe your poster, size, references, event date, or creative goal...",
                                            color = MutedLabel
                                        )
                                    },
                                    isError = form.messageError != null,
                                    supportingText = form.messageError?.let { err ->
                                        { Text(err, color = errorColor) }
                                    },
                                    minLines = 4,
                                    maxLines = 7,
                                    shape = RoundedCornerShape(16.dp),
                                    colors = inquiryTextFieldColors(),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .testTag("inquiry_message_input")
                                )

                                Spacer(modifier = Modifier.height(10.dp))

                                // Scope reminder pill
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier.padding(vertical = 4.dp)
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .size(6.dp)
                                            .clip(CircleShape)
                                            .background(ElectricViolet)
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(
                                        text = "100% manual Photoshop & Illustrator design • Replies directly from Afsal",
                                        style = MaterialTheme.typography.bodyMedium.copy(fontSize = 12.sp),
                                        color = MutedLabel
                                    )
                                }

                                Spacer(modifier = Modifier.height(20.dp))

                                // Primary WhatsApp Submit
                                Button(
                                    onClick = onSendViaWhatsApp,
                                    shape = RoundedCornerShape(999.dp),
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = WhatsAppEmerald,
                                        contentColor = WhatsAppDarkInk
                                    ),
                                    contentPadding = PaddingValues(horizontal = 24.dp, vertical = 14.dp),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(54.dp)
                                        .testTag("inquiry_send_whatsapp_button")
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.Chat,
                                        contentDescription = null,
                                        modifier = Modifier.size(19.dp)
                                    )
                                    Spacer(modifier = Modifier.width(10.dp))
                                    Text(
                                        text = stringResource(R.string.btn_send_inquiry_whatsapp),
                                        style = MaterialTheme.typography.labelLarge.copy(
                                            fontSize = 15.sp,
                                            fontWeight = FontWeight.Bold
                                        )
                                    )
                                }

                                Spacer(modifier = Modifier.height(12.dp))

                                // Secondary Email Submit
                                OutlinedButton(
                                    onClick = onSendViaEmail,
                                    shape = RoundedCornerShape(999.dp),
                                    border = BorderStroke(1.dp, BorderViolet.copy(alpha = 0.8f)),
                                    colors = ButtonDefaults.outlinedButtonColors(
                                        containerColor = SurfaceElevated,
                                        contentColor = ChalkWhite
                                    ),
                                    contentPadding = PaddingValues(horizontal = 24.dp, vertical = 14.dp),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(52.dp)
                                        .testTag("inquiry_send_email_button")
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.Email,
                                        contentDescription = null,
                                        tint = ElectricViolet,
                                        modifier = Modifier.size(18.dp)
                                    )
                                    Spacer(modifier = Modifier.width(10.dp))
                                    Text(
                                        text = stringResource(R.string.btn_send_inquiry_email),
                                        style = MaterialTheme.typography.labelLarge.copy(fontSize = 15.sp)
                                    )
                                }
                            }
                        }

                        MciFooter()
                    }
                }
            }
        }
    }
}

@Composable
private fun FieldLabel(text: String) {
    Text(
        text = text,
        style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 1.5.sp),
        color = MutedLabel
    )
}

@Composable
private fun inquiryTextFieldColors() = OutlinedTextFieldDefaults.colors(
    focusedContainerColor = ObsidianBg.copy(alpha = 0.8f),
    unfocusedContainerColor = ObsidianBg.copy(alpha = 0.65f),
    errorContainerColor = ObsidianBg.copy(alpha = 0.75f),
    focusedBorderColor = BorderViolet,
    unfocusedBorderColor = BorderSubtle,
    focusedTextColor = ChalkWhite,
    unfocusedTextColor = ChalkWhite,
    cursorColor = ElectricViolet
)
