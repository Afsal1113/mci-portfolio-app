package com.example.util

import android.content.Context
import android.content.Intent
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.RectF
import android.graphics.Typeface
import android.graphics.pdf.PdfDocument
import android.os.Bundle
import android.os.CancellationSignal
import android.os.ParcelFileDescriptor
import android.print.PageRange
import android.print.PrintAttributes
import android.print.PrintDocumentAdapter
import android.print.PrintDocumentInfo
import android.print.PrintManager
import android.text.Layout
import android.text.StaticLayout
import android.text.TextPaint
import androidx.core.content.FileProvider
import com.example.data.PortfolioRepository
import java.io.File
import java.io.FileOutputStream

object ResumePdfExporter {

    private const val PAGE_WIDTH = 595 // A4 width in pt
    private const val PAGE_HEIGHT = 842 // A4 height in pt
    private const val MARGIN = 44f
    private const val FILE_NAME = "Afsal_MCI_Graphic_Designer_CV.pdf"

    private fun buildPdfDocument(): PdfDocument {
        val profile = PortfolioRepository.profile
        val document = PdfDocument()
        val pageInfo = PdfDocument.PageInfo.Builder(PAGE_WIDTH, PAGE_HEIGHT, 1).create()
        val page = document.startPage(pageInfo)
        val canvas = page.canvas

        // Clean bright printable A4 paper backdrop with dark editorial header
        canvas.drawColor(Color.WHITE)

        val headerPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = Color.parseColor("#0B0B0F") }
        canvas.drawRect(0f, 0f, PAGE_WIDTH.toFloat(), 178f, headerPaint)

        val accentBarPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = Color.parseColor("#A855F7") }
        canvas.drawRect(0f, 174f, PAGE_WIDTH.toFloat(), 178f, accentBarPaint)

        // Monogram box
        val badgePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.parseColor("#181822")
            style = Paint.Style.FILL
        }
        val badgeBorder = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.parseColor("#563E80")
            style = Paint.Style.STROKE
            strokeWidth = 1.5f
        }
        val badgeRect = RectF(PAGE_WIDTH - MARGIN - 68f, 38f, PAGE_WIDTH - MARGIN, 84f)
        canvas.drawRoundRect(badgeRect, 10f, 10f, badgePaint)
        canvas.drawRoundRect(badgeRect, 10f, 10f, badgeBorder)

        val badgeText = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.WHITE
            textSize = 20f
            typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.BOLD)
            textAlign = Paint.Align.CENTER
        }
        canvas.drawText("MCI", badgeRect.centerX(), badgeRect.centerY() + 7f, badgeText)

        // Header name & role
        val namePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.WHITE
            textSize = 34f
            typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.BOLD)
        }
        canvas.drawText(profile.name, MARGIN, 68f, namePaint)

        val rolePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.parseColor("#C084FC")
            textSize = 14f
            typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.BOLD)
        }
        canvas.drawText(profile.roleLine, MARGIN, 92f, rolePaint)

        val metaPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.parseColor("#C7C7D1")
            textSize = 11f
            typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.NORMAL)
        }
        canvas.drawText(profile.locationFull, MARGIN, 114f, metaPaint)
        canvas.drawText("Phone: ${profile.phone}   •   Email: ${profile.email}   •   Instagram: ${profile.instagramHandle}", MARGIN, 146f, metaPaint)

        var y = 216f
        val contentWidth = (PAGE_WIDTH - MARGIN * 2).toInt()

        val sectionPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.parseColor("#7E22CE")
            textSize = 10.5f
            letterSpacing = 0.14f
            typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.BOLD)
        }
        val bodyPaint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.parseColor("#27272A")
            textSize = 11.5f
            typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.NORMAL)
        }
        val titlePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.parseColor("#0B0B0F")
            textSize = 14f
            typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.BOLD)
        }
        val pillTextPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.parseColor("#6B21A8")
            textSize = 10.5f
            typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.BOLD)
        }
        val dividerPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.parseColor("#E4E4E7")
            strokeWidth = 1f
        }

        // Professional Summary
        canvas.drawText("PROFESSIONAL SUMMARY", MARGIN, y, sectionPaint)
        y += 14f
        y = drawWrappedText(canvas, profile.professionalSummary, bodyPaint, contentWidth, MARGIN, y) + 22f
        canvas.drawLine(MARGIN, y, PAGE_WIDTH - MARGIN, y, dividerPaint)
        y += 28f

        // Experience
        canvas.drawText("EXPERIENCE", MARGIN, y, sectionPaint)
        y += 22f
        canvas.drawText(profile.experienceTitle, MARGIN, y, titlePaint)
        pillTextPaint.textAlign = Paint.Align.RIGHT
        canvas.drawText(profile.experienceDuration, PAGE_WIDTH - MARGIN, y, pillTextPaint)
        pillTextPaint.textAlign = Paint.Align.LEFT
        y += 14f
        y = drawWrappedText(canvas, profile.experienceSummary, bodyPaint, contentWidth, MARGIN, y) + 22f
        canvas.drawLine(MARGIN, y, PAGE_WIDTH - MARGIN, y, dividerPaint)
        y += 28f

        // Two-column Core Tools & Specialties
        canvas.drawText("CORE TOOLS", MARGIN, y, sectionPaint)
        val col2X = MARGIN + contentWidth / 2f + 16f
        canvas.drawText("SPECIALTIES", col2X, y, sectionPaint)
        y += 20f

        var toolsY = y
        profile.coreTools.forEach { tool ->
            canvas.drawText("•  $tool", MARGIN, toolsY, bodyPaint)
            toolsY += 18f
        }
        var specY = y
        profile.specialties.forEach { specialty ->
            canvas.drawText("•  $specialty", col2X, specY, bodyPaint)
            specY += 18f
        }
        y = maxOf(toolsY, specY) + 20f
        canvas.drawLine(MARGIN, y, PAGE_WIDTH - MARGIN, y, dividerPaint)
        y += 28f

        // Honest Scope & Manual Craft Note
        canvas.drawText("DESIGN APPROACH & SCOPE NOTE", MARGIN, y, sectionPaint)
        y += 14f
        val noteBg = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = Color.parseColor("#F5F3FF") }
        val noteRect = RectF(MARGIN, y, PAGE_WIDTH - MARGIN, y + 72f)
        canvas.drawRoundRect(noteRect, 8f, 8f, noteBg)
        drawWrappedText(
            canvas,
            "100% Manual Craftsmanship (No AI Shortcuts). ${profile.honestScopeNote}",
            bodyPaint,
            contentWidth - 28,
            MARGIN + 14f,
            y + 14f
        )

        // Footer
        val footerPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.parseColor("#71717A")
            textSize = 9.5f
            textAlign = Paint.Align.CENTER
        }
        canvas.drawText(
            "© 2026 MCI — Creating Company  •  Afsal — 100% Manual Graphic Design (Ps & Ai)",
            PAGE_WIDTH / 2f,
            PAGE_HEIGHT - 32f,
            footerPaint
        )

        document.finishPage(page)
        return document
    }

    private fun drawWrappedText(
        canvas: Canvas,
        text: String,
        paint: TextPaint,
        width: Int,
        x: Float,
        y: Float
    ): Float {
        val layout = StaticLayout.Builder.obtain(text, 0, text.length, paint, width)
            .setAlignment(Layout.Alignment.ALIGN_NORMAL)
            .setLineSpacing(4f, 1f)
            .build()
        canvas.save()
        canvas.translate(x, y)
        layout.draw(canvas)
        canvas.restore()
        return y + layout.height
    }

    fun printOrSavePdf(context: Context) {
        val printManager = context.getSystemService(Context.PRINT_SERVICE) as? PrintManager ?: return
        val adapter = object : PrintDocumentAdapter() {
            override fun onLayout(
                oldAttributes: PrintAttributes?,
                newAttributes: PrintAttributes?,
                cancellationSignal: CancellationSignal?,
                callback: LayoutResultCallback,
                extras: Bundle?
            ) {
                if (cancellationSignal?.isCanceled == true) {
                    callback.onLayoutCancelled()
                    return
                }
                val info = PrintDocumentInfo.Builder(FILE_NAME)
                    .setContentType(PrintDocumentInfo.CONTENT_TYPE_DOCUMENT)
                    .setPageCount(1)
                    .build()
                callback.onLayoutFinished(info, true)
            }

            override fun onWrite(
                pages: Array<out PageRange>?,
                destination: ParcelFileDescriptor,
                cancellationSignal: CancellationSignal?,
                callback: WriteResultCallback
            ) {
                var doc: PdfDocument? = null
                try {
                    doc = buildPdfDocument()
                    FileOutputStream(destination.fileDescriptor).use { output ->
                        doc.writeTo(output)
                    }
                    callback.onWriteFinished(arrayOf(PageRange.ALL_PAGES))
                } catch (e: Exception) {
                    callback.onWriteFailed(e.message ?: "PDF generation failed")
                } finally {
                    doc?.close()
                }
            }
        }
        val attrs = PrintAttributes.Builder()
            .setMediaSize(PrintAttributes.MediaSize.ISO_A4)
            .setColorMode(PrintAttributes.COLOR_MODE_COLOR)
            .build()
        printManager.print("Afsal_MCI_CV", adapter, attrs)
    }

    fun sharePdf(context: Context): Boolean {
        return try {
            val cvDir = File(context.cacheDir, "cv").apply { mkdirs() }
            val pdfFile = File(cvDir, FILE_NAME)
            val doc = buildPdfDocument()
            FileOutputStream(pdfFile).use { output ->
                doc.writeTo(output)
            }
            doc.close()

            val uri = FileProvider.getUriForFile(
                context,
                "${context.packageName}.fileprovider",
                pdfFile
            )
            val shareIntent = Intent(Intent.ACTION_SEND).apply {
                type = "application/pdf"
                putExtra(Intent.EXTRA_STREAM, uri)
                putExtra(Intent.EXTRA_SUBJECT, "Afsal — Graphic Designer CV (MCI)")
                putExtra(Intent.EXTRA_TEXT, "Curriculum Vitae of Afsal — Graphic Designer | MCI (Creating Company)")
                addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
            }
            val chooser = Intent.createChooser(shareIntent, "Share CV PDF").apply {
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }
            context.startActivity(chooser)
            true
        } catch (_: Exception) {
            false
        }
    }
}
