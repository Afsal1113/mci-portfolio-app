package com.example.data

import androidx.annotation.DrawableRes

enum class PortfolioCategory(val label: String, val shortLabel: String) {
    ALL("All (20)", "All"),
    FESTIVE("Festive & Greetings", "Festive"),
    CONCEPT("Concept & Manipulation", "Manipulation"),
    PRODUCT("Product Ads & Mockups", "Product Ads"),
    AUTOMOTIVE("Automotive & Travel", "Automotive"),
    TYPOGRAPHY("Typography & Abstract", "Typography")
}

enum class AppDestination(val route: String, val label: String) {
    HOME("home", "Home"),
    WORK("work", "Work"),
    SERVICES("services", "Services"),
    CV("cv", "CV"),
    CONTACT("contact", "Contact")
}

data class PortfolioProject(
    val id: Int,
    val title: String,
    val subtitle: String,
    val category: PortfolioCategory,
    @DrawableRes val artworkRes: Int,
    val software: List<String>,
    val year: String,
    val format: String,
    val brief: String,
    val techniques: List<String>,
    val accentHexIndex: Int
)

data class DesignService(
    val number: String,
    val title: String,
    val description: String,
    val highlightBorder: Boolean = false
)

data class DesignerProfile(
    val name: String,
    val brandShort: String,
    val brandFull: String,
    val roleLine: String,
    val locationShort: String,
    val locationFull: String,
    val availability: String,
    val phone: String,
    val whatsappDigits: String,
    val email: String,
    val instagramHandle: String,
    val instagramUrl: String,
    val aboutHeadline: String,
    val aboutParagraph1: String,
    val aboutParagraph2: String,
    val honestScopeNote: String,
    val professionalSummary: String,
    val experienceTitle: String,
    val experienceDuration: String,
    val experienceSummary: String,
    val coreTools: List<String>,
    val specialties: List<String>
)
