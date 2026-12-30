package com.example.data

import com.example.R

object PortfolioRepository {

    val profile = DesignerProfile(
        name = "Afsal",
        brandShort = "MCI",
        brandFull = "CREATING COMPANY",
        roleLine = "Graphic Designer • MCI (Creating Company)",
        locationShort = "Palakkad, Kerala",
        locationFull = "Malampuzha, Palakkad, Kerala, India",
        availability = "Available for Freelance & Studio Roles • Palakkad, Kerala",
        phone = "+918075212005",
        whatsappDigits = "918075212005",
        email = "afsalmci35@gmail.com",
        instagramHandle = "@AFSAL_MCI",
        instagramUrl = "https://www.instagram.com/afsal_mci/",
        aboutHeadline = "Visual precision built by hand.",
        aboutParagraph1 = "I am Afsal, the creative mind behind MCI (Creating Company), based in Malampuzha, Palakkad, Kerala. With 3 years of hands-on experience in graphic design, I focus on building bold, clean, and emotionally resonant visuals strictly through manual craftsmanship in Adobe Photoshop and Adobe Illustrator.",
        aboutParagraph2 = "Every layer, mask, shadow, and typographic detail is deliberately composed—without relying on automated AI shortcuts. My focus is delivering practical, high-impact visual communication tailored for brands, campaigns, and social media.",
        honestScopeNote = "My core expertise lies in poster design, photo manipulation, product ads, and mockups. Custom logo design is not my primary focus—so you get my sharpest, most reliable craft where I excel most.",
        professionalSummary = "Dedicated Graphic Designer with 3 years of practical experience specializing in manual visual composition, photo manipulation, promotional posters, and product ad creatives. Founder of MCI (Creating Company), delivering clean, high-impact designs built strictly in Adobe Photoshop and Adobe Illustrator with zero AI shortcuts.",
        experienceTitle = "Graphic Designer — MCI (Creating Company)",
        experienceDuration = "3 Years",
        experienceSummary = "Designed 20+ portfolio-grade promotional posters, festive greetings, photo manipulations, product ads, T-shirt mockups, wedding album layouts, and business cards for local and digital clients.",
        coreTools = listOf("Adobe Photoshop", "Adobe Illustrator"),
        specialties = listOf(
            "Photo Manipulation",
            "Promotional Posters",
            "Product Ads & Mockups",
            "Social Media Creatives",
            "Wedding Albums & Cards"
        )
    )

    val services: List<DesignService> = listOf(
        DesignService(
            number = "01",
            title = "Promotional Posters",
            description = "Event, movie-concept, automotive, and brand campaign posters built for strong visual punch."
        ),
        DesignService(
            number = "02",
            title = "Social Media Creatives",
            description = "Festive greetings, awareness posts, and high-engagement visual content tailored for feeds.",
            highlightBorder = true
        ),
        DesignService(
            number = "03",
            title = "Photo Manipulation",
            description = "Seamless compositing, color grading, lighting matches, and fantasy/sci-fi visual storytelling."
        ),
        DesignService(
            number = "04",
            title = "Product Ads",
            description = "Clean podium displays, commercial lighting, and sharp ad creatives that elevate products."
        ),
        DesignService(
            number = "05",
            title = "T-Shirt Mockups",
            description = "Realistic apparel and merchandise presentations ready for e-commerce and streetwear drops."
        ),
        DesignService(
            number = "06",
            title = "Wedding Albums & Business Cards",
            description = "Thoughtfully laid-out print designs with balanced typography and clean print-ready finishing.",
            highlightBorder = true
        )
    )

    val projects: List<PortfolioProject> = listOf(
        // Festive & Greetings (4)
        PortfolioProject(
            id = 1,
            title = "Onam Heritage Poster",
            subtitle = "Festive Campaign Visual",
            category = PortfolioCategory.FESTIVE,
            artworkRes = R.drawable.img_festive_poster_1798579764816,
            software = listOf("Ps", "Ai"),
            year = "2026",
            format = "4:5 Social Poster",
            brief = "Celebratory Onam greeting crafted with rich emerald tones, gold geometric framing, and balanced traditional motif symmetry for brand feeds.",
            techniques = listOf("Custom vector ornamentation", "Warm gold highlight grading", "Layered depth masking"),
            accentHexIndex = 0
        ),
        PortfolioProject(
            id = 2,
            title = "Eid Crescent Greeting",
            subtitle = "Luxury Festive Series",
            category = PortfolioCategory.FESTIVE,
            artworkRes = R.drawable.img_festive_poster_1798579764816,
            software = listOf("Ps", "Ai"),
            year = "2026",
            format = "1:1 Feed Creative",
            brief = "Midnight-emerald Eid Mubarak social creative featuring delicate lantern glow and clean print-ready contrast.",
            techniques = listOf("Precision lighting halos", "Balanced grid typography", "Color harmony pass"),
            accentHexIndex = 0
        ),
        PortfolioProject(
            id = 3,
            title = "Vishu Golden Dawn",
            subtitle = "Cultural Event Poster",
            category = PortfolioCategory.FESTIVE,
            artworkRes = R.drawable.img_festive_poster_1798579764816,
            software = listOf("Ps"),
            year = "2025",
            format = "A3 Print & Story",
            brief = "Seasonal greeting campaign built for local businesses across Palakkad with ornate borders and luminous golden tones.",
            techniques = listOf("Manual brush glow layers", "Layered floral vectors", "CMYK print calibration"),
            accentHexIndex = 0
        ),
        PortfolioProject(
            id = 4,
            title = "Community Awareness Post",
            subtitle = "Festive Public Campaign",
            category = PortfolioCategory.FESTIVE,
            artworkRes = R.drawable.img_festive_poster_1798579764816,
            software = listOf("Ai", "Ps"),
            year = "2025",
            format = "4:5 Carousel Cover",
            brief = "High-engagement social awareness greeting marrying celebratory aesthetics with crisp visual storytelling.",
            techniques = listOf("Grid-locked hierarchy", "Ornamental framing", "High-legibility contrast"),
            accentHexIndex = 0
        ),

        // Concept & Manipulation (4)
        PortfolioProject(
            id = 5,
            title = "Horizon Ringed World",
            subtitle = "Sci-Fi Photo Manipulation",
            category = PortfolioCategory.CONCEPT,
            artworkRes = R.drawable.img_photo_manipulation_1798579765837,
            software = listOf("Ps"),
            year = "2026",
            format = "Key Art Composite",
            brief = "Atmospheric composite blending rocky ridge photography, volumetric storm clouds, and a colossal illuminated planet horizon.",
            techniques = listOf("Hand-painted rim lighting", "Multi-exposure sky masking", "Cinematic teal-violet grading"),
            accentHexIndex = 1
        ),
        PortfolioProject(
            id = 6,
            title = "Edge of Silence",
            subtitle = "Movie-Concept Poster",
            category = PortfolioCategory.CONCEPT,
            artworkRes = R.drawable.img_photo_manipulation_1798579765837,
            software = listOf("Ps"),
            year = "2026",
            format = "2:3 Theatrical Poster",
            brief = "Moody indie thriller concept poster emphasizing scale, silhouette separation, and mist-drenched perspective.",
            techniques = listOf("Frequency-tuned mist", "Dodging & burning depth", "Atmospheric haze match"),
            accentHexIndex = 1
        ),
        PortfolioProject(
            id = 7,
            title = "Solstice Drift",
            subtitle = "Surreal Double Exposure",
            category = PortfolioCategory.CONCEPT,
            artworkRes = R.drawable.img_photo_manipulation_1798579765837,
            software = listOf("Ps"),
            year = "2025",
            format = "4:5 Editorial Art",
            brief = "Visual storytelling study combining rugged natural terrain with deep-space color contrast and manual grain.",
            techniques = listOf("Blend-if cloud integration", "35mm subtle grain overlay", "Selective hue shifting"),
            accentHexIndex = 1
        ),
        PortfolioProject(
            id = 8,
            title = "Astral Outpost",
            subtitle = "Fantasy Key Visual",
            category = PortfolioCategory.CONCEPT,
            artworkRes = R.drawable.img_photo_manipulation_1798579765837,
            software = listOf("Ps"),
            year = "2024",
            format = "Digital Poster",
            brief = "Personal showcase piece built purely with manual Photoshop masking, shadow direction checks, and light wrapping.",
            techniques = listOf("Edge light-wrap compositing", "Custom fog brushes", "Split-tone color grading"),
            accentHexIndex = 1
        ),

        // Product Ads & Mockups (4)
        PortfolioProject(
            id = 9,
            title = "Noir Oud Fragrance Ad",
            subtitle = "Luxury Commercial Display",
            category = PortfolioCategory.PRODUCT,
            artworkRes = R.drawable.img_product_ad_1798579765920,
            software = listOf("Ps"),
            year = "2026",
            format = "4:5 Paid Ad Creative",
            brief = "Matte black perfume showcase anchored on dark basalt stone with suspended droplets and studio rim lighting.",
            techniques = listOf("Clean specular retouching", "Water splash compositing", "Contact shadow painting"),
            accentHexIndex = 2
        ),
        PortfolioProject(
            id = 10,
            title = "Basalt Podium Series",
            subtitle = "E-Commerce Hero Visual",
            category = PortfolioCategory.PRODUCT,
            artworkRes = R.drawable.img_product_ad_1798579765920,
            software = listOf("Ps", "Ai"),
            year = "2026",
            format = "1:1 Store Banner",
            brief = "Elevated studio product layout engineered for high click-through on digital storefronts and Instagram ads.",
            techniques = listOf("Object silhouette masking", "Violet edge-light grading", "Balanced negative space"),
            accentHexIndex = 2
        ),
        PortfolioProject(
            id = 11,
            title = "Streetwear Drop Mockup",
            subtitle = "Apparel T-Shirt Presentation",
            category = PortfolioCategory.PRODUCT,
            artworkRes = R.drawable.img_product_ad_1798579765920,
            software = listOf("Ps", "Ai"),
            year = "2025",
            format = "Lookbook Set",
            brief = "Realistic merchandise staging with sharp fabric highlights, natural folds, and crisp dark studio backdrop.",
            techniques = listOf("Displacement map fitting", "Color-matched shadows", "Commercial sharpness pass"),
            accentHexIndex = 2
        ),
        PortfolioProject(
            id = 12,
            title = "Obsidian Studio Edition",
            subtitle = "Packaging & Card Ad",
            category = PortfolioCategory.PRODUCT,
            artworkRes = R.drawable.img_product_ad_1798579765920,
            software = listOf("Ps", "Ai"),
            year = "2024",
            format = "Brand Launch Kit",
            brief = "Cohesive commercial campaign pairing dark product photography with refined print collateral styling.",
            techniques = listOf("Glass reflection cleanup", "Micro-contrast sharpening", "Tonal vignette balance"),
            accentHexIndex = 2
        ),

        // Automotive & Travel (4)
        PortfolioProject(
            id = 13,
            title = "Midnight Mountain Run",
            subtitle = "Automotive Concept Poster",
            category = PortfolioCategory.AUTOMOTIVE,
            artworkRes = R.drawable.img_automotive_poster_1798579766113,
            software = listOf("Ps"),
            year = "2026",
            format = "4:5 Enthusiast Poster",
            brief = "High-contrast twilight coupe poster featuring electric violet and crimson tail-light trails across wet alpine asphalt.",
            techniques = listOf("Motion trail painting", "Wet-road reflection blend", "High-contrast twilight LUT"),
            accentHexIndex = 3
        ),
        PortfolioProject(
            id = 14,
            title = "Ghat Roads After Rain",
            subtitle = "Travel Campaign Visual",
            category = PortfolioCategory.AUTOMOTIVE,
            artworkRes = R.drawable.img_automotive_poster_1798579766113,
            software = listOf("Ps"),
            year = "2025",
            format = "Social Reel Cover",
            brief = "Atmospheric Western Ghats driving poster celebrating misty hairpins and dramatic monsoon road reflections.",
            techniques = listOf("Headlight beam glow", "Selective mist sculpting", "Deep shadow recovery"),
            accentHexIndex = 3
        ),
        PortfolioProject(
            id = 15,
            title = "Apex Violet Edition",
            subtitle = "Showroom Launch Poster",
            category = PortfolioCategory.AUTOMOTIVE,
            artworkRes = R.drawable.img_automotive_poster_1798579766113,
            software = listOf("Ps", "Ai"),
            year = "2025",
            format = "Print Poster (18×24)",
            brief = "Dynamic coupe showcase built with editorial color separation, speed cues, and bold visual flow.",
            techniques = listOf("Radial wheel motion blur", "Neon spill color matching", "Paint gloss retouching"),
            accentHexIndex = 3
        ),
        PortfolioProject(
            id = 16,
            title = "Palakkad Dusk Drive",
            subtitle = "Local Travel Feature",
            category = PortfolioCategory.AUTOMOTIVE,
            artworkRes = R.drawable.img_automotive_poster_1798579766113,
            software = listOf("Ps"),
            year = "2024",
            format = "Landscape & Vertical",
            brief = "Touring visual created for automotive enthusiasts highlighting sharp silhouettes against brooding evening skies.",
            techniques = listOf("Sky replacement blend", "Curvature color toning", "Crisp asphalt texture"),
            accentHexIndex = 3
        ),

        // Typography & Abstract (4)
        PortfolioProject(
            id = 17,
            title = "Kinetic Glass Grid",
            subtitle = "Abstract Vector Study",
            category = PortfolioCategory.TYPOGRAPHY,
            artworkRes = R.drawable.img_typography_abstract_1798579765959,
            software = listOf("Ai", "Ps"),
            year = "2026",
            format = "Exhibition Poster",
            brief = "Swiss-inspired modular composition layering frosted violet ribbons over matte charcoal architecture on a dark grid.",
            techniques = listOf("Precise Bézier geometry", "Frosted opacity shading", "Architectural grid system"),
            accentHexIndex = 4
        ),
        PortfolioProject(
            id = 18,
            title = "Monolith Form 04",
            subtitle = "Experimental Print Layout",
            category = PortfolioCategory.TYPOGRAPHY,
            artworkRes = R.drawable.img_typography_abstract_1798579765959,
            software = listOf("Ai"),
            year = "2026",
            format = "A2 Art Print",
            brief = "Brutalist structural artwork exploring tension between sharp industrial planes and translucent color curves.",
            techniques = listOf("Isometric construction", "Hard directional shadow", "Fine paper grain finish"),
            accentHexIndex = 4
        ),
        PortfolioProject(
            id = 19,
            title = "Wedding Album Cover Grid",
            subtitle = "Print Layout Design",
            category = PortfolioCategory.TYPOGRAPHY,
            artworkRes = R.drawable.img_typography_abstract_1798579765959,
            software = listOf("Ai", "Ps"),
            year = "2025",
            format = "12×36 Album Spread",
            brief = "Minimalist editorial layout pairing structured whitespace with tactile contrast for modern wedding photography albums.",
            techniques = listOf("Balanced column pacing", "Custom kerning polish", "Print-safe bleed margins"),
            accentHexIndex = 4
        ),
        PortfolioProject(
            id = 20,
            title = "Executive Business Card",
            subtitle = "Print Collateral System",
            category = PortfolioCategory.TYPOGRAPHY,
            artworkRes = R.drawable.img_typography_abstract_1798579765959,
            software = listOf("Ai"),
            year = "2024",
            format = "3.5×2 in Print Ready",
            brief = "Clean matte-black business card layout featuring subtle UV-ready geometry and razor-sharp contact alignment.",
            techniques = listOf("Hairline vector rules", "Optical margin alignment", "Spot-finish layer setup"),
            accentHexIndex = 4
        )
    )
}
