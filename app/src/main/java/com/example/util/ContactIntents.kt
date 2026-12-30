package com.example.util

import android.content.ActivityNotFoundException
import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import com.example.data.PortfolioRepository

object ContactIntents {

    fun openWhatsApp(context: Context, customMessage: String? = null) {
        val message = customMessage ?: "Hi Afsal, I saw your MCI portfolio app and would like to discuss a graphic design project."
        val encoded = Uri.encode(message)
        val uri = Uri.parse("https://wa.me/${PortfolioRepository.profile.whatsappDigits}?text=$encoded")
        launchIntent(context, Intent(Intent.ACTION_VIEW, uri), "Could not open WhatsApp")
    }

    fun openEmail(
        context: Context,
        subject: String = "Design Project Inquiry — MCI",
        body: String? = null
    ) {
        val mailtoBuilder = StringBuilder("mailto:${PortfolioRepository.profile.email}?subject=${Uri.encode(subject)}")
        if (!body.isNullOrBlank()) {
            mailtoBuilder.append("&body=").append(Uri.encode(body))
        }
        val uri = Uri.parse(mailtoBuilder.toString())
        val intent = Intent(Intent.ACTION_SENDTO, uri).apply {
            putExtra(Intent.EXTRA_SUBJECT, subject)
            if (!body.isNullOrBlank()) {
                putExtra(Intent.EXTRA_TEXT, body)
            }
        }
        launchIntent(context, intent, "No email app found")
    }

    fun openDialer(context: Context) {
        val uri = Uri.parse("tel:${PortfolioRepository.profile.phone}")
        launchIntent(context, Intent(Intent.ACTION_DIAL, uri), "Could not open phone dialer")
    }

    fun openInstagram(context: Context) {
        val uri = Uri.parse(PortfolioRepository.profile.instagramUrl)
        launchIntent(context, Intent(Intent.ACTION_VIEW, uri), "Could not open Instagram")
    }

    fun openLocation(context: Context) {
        val query = Uri.encode(PortfolioRepository.profile.locationFull)
        val uri = Uri.parse("geo:0,0?q=$query")
        launchIntent(context, Intent(Intent.ACTION_VIEW, uri), "Could not open maps")
    }

    fun copyToClipboard(context: Context, label: String, text: String): Boolean {
        val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as? ClipboardManager
        clipboard?.setPrimaryClip(ClipData.newPlainText(label, text))
        return clipboard != null
    }

    private fun launchIntent(context: Context, intent: Intent, fallbackMessage: String) {
        try {
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            context.startActivity(intent)
        } catch (_: ActivityNotFoundException) {
            Toast.makeText(context, fallbackMessage, Toast.LENGTH_SHORT).show()
        } catch (_: Exception) {
            Toast.makeText(context, fallbackMessage, Toast.LENGTH_SHORT).show()
        }
    }
}
