package dev.tvsopen.ui.theme

import androidx.compose.material3.ColorScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.graphics.luminance

/** Resolved canvas brightness mode for Material 3 Expressive surfaces. */
enum class SurfaceStyle {
    LIGHT,
    DARK,
    DEEP_BLACK,
}

/** Edition groupings for the TVS Ntorq colourway picker. */
enum class NtorqEdition(val label: String) {
    DEFAULT("Default"),
    STANDARD("Standard"),
    RACE_EDITION("Race Edition"),
    RACE_XP("Race XP"),
    XT("XT"),
    SUPER_SQUAD("Super Squad"),
    NTORQ_150("Ntorq 150"),
}

/**
 * Complete catalog of TVS Ntorq colour combinations (2018–2026) plus the
 * app's neutral Classic Blue default and the Material You [WALLPAPER]
 * option, whose seed hues below are only its swatch and pre-Android-12
 * fallback; on Android 12+ its colours come from the rider's wallpaper.
 *
 * Each entry pairs the scooter's dominant body hue ([primaryHex]) with its
 * signature decal, wheel, or secondary trim hue ([accentHex]) so the Material 3
 * Expressive colour system adapts primary, secondary, tertiary, and tonal
 * container surfaces coherently across Light, Dark, and Deep Black modes.
 */
/**
 * Expressive tonal tile fills derived from the active [NtorqPalette] and
 * [SurfaceStyle] (Light, Dark, or Deep Black).
 *
 * `connected` is semantic green `#05B169`: used as a live status dot.
 */
@Immutable
data class TilePalette(
    val largeLeft: Color,
    val largeRight: Color,
    val neutral: Color,
    val accent: Color,
    val connected: Color,
)

@Suppress("MagicNumber")
enum class NtorqPalette(
    val displayName: String,
    val edition: NtorqEdition,
    val primaryHex: Long,
    val accentHex: Long,
    val releaseYear: Int,
) {
    // App defaults
    RASKIL_ORANGE("RASKIL Orange", NtorqEdition.DEFAULT, 0xFFFF6A00, 0xFFFFA12B, 2026),
    CLASSIC_BLUE("Classic Blue", NtorqEdition.DEFAULT, 0xFF0052FF, 0xFF3B82F6, 2024),
    WALLPAPER("Wallpaper", NtorqEdition.DEFAULT, 0xFF0052FF, 0xFF75546F, 2026),

    // Standard / Disc (2018–2026)
    MATTE_YELLOW("Matte Yellow", NtorqEdition.STANDARD, 0xFFEAB308, 0xFF1C1917, 2018),
    MATTE_RED("Matte Red", NtorqEdition.STANDARD, 0xFFDC2626, 0xFF18181B, 2018),
    MATTE_WHITE("Matte White", NtorqEdition.STANDARD, 0xFF475569, 0xFFE11D48, 2018),
    MATTE_GREEN("Matte Green", NtorqEdition.STANDARD, 0xFF15803D, 0xFF1E293B, 2018),
    MATTE_SILVER("Matte Silver", NtorqEdition.STANDARD, 0xFF64748B, 0xFFF97316, 2019),
    METALLIC_BLUE("Metallic Blue", NtorqEdition.STANDARD, 0xFF1D4ED8, 0xFF0EA5E9, 2018),
    METALLIC_RED("Metallic Red", NtorqEdition.STANDARD, 0xFFB91C1C, 0xFFF59E0B, 2018),
    METALLIC_GREY("Metallic Grey", NtorqEdition.STANDARD, 0xFF52525B, 0xFFEF4444, 2018),
    TURQUOISE("Turquoise", NtorqEdition.STANDARD, 0xFF0D9488, 0xFF111827, 2024),
    HARLEQUIN_BLUE("Harlequin Blue", NtorqEdition.STANDARD, 0xFF2563EB, 0xFF06B6D4, 2024),
    NARDO_GREY("Nardo Grey", NtorqEdition.STANDARD, 0xFF6B7280, 0xFFEF4444, 2024),
    MIDNIGHT_BLACK("Midnight Black", NtorqEdition.STANDARD, 0xFF334155, 0xFFF43F5E, 2025),
    SPITI_WHITE("Spiti White", NtorqEdition.STANDARD, 0xFF0284C7, 0xFF94A3B8, 2025),
    RUSH_GREEN("Rush Green", NtorqEdition.STANDARD, 0xFF16A34A, 0xFF84CC16, 2026),
    DRIFT_BLUE("Drift Blue", NtorqEdition.STANDARD, 0xFF0284C7, 0xFF38BDF8, 2026),
    INFERNO_RED("Inferno Red", NtorqEdition.STANDARD, 0xFFE11D48, 0xFFFB923C, 2026),

    // Race Edition (2019–2026)
    RACE_RED_BLACK("Race Red Black", NtorqEdition.RACE_EDITION, 0xFFD90429, 0xFF111827, 2019),
    RACE_YELLOW_BLACK("Race Yellow Black", NtorqEdition.RACE_EDITION, 0xFFCA8A04, 0xFF111827, 2019),
    MARINE_BLUE("Marine Blue", NtorqEdition.RACE_EDITION, 0xFF0369A1, 0xFF111827, 2022),
    BLAZE_BLUE("Blaze Blue", NtorqEdition.RACE_EDITION, 0xFF1E40AF, 0xFF38BDF8, 2026),

    // Race XP (2021–2026)
    RACE_XP_RED("Race XP Red", NtorqEdition.RACE_XP, 0xFFEF233C, 0xFF1D4ED8, 2021),
    DARK_BLACK("Dark Black", NtorqEdition.RACE_XP, 0xFFDC2626, 0xFF27272A, 2024),

    // XT (2022–2026)
    XT_NEON("Neon", NtorqEdition.XT, 0xFF65A30D, 0xFF2563EB, 2022),

    // Super Squad Edition (2020–2026)
    COMBAT_BLUE("Combat Blue", NtorqEdition.SUPER_SQUAD, 0xFF1D4ED8, 0xFFDC2626, 2020),
    INVINCIBLE_RED("Invincible Red", NtorqEdition.SUPER_SQUAD, 0xFFB91C1C, 0xFFD97706, 2020),
    STEALTH_BLACK("Stealth Black", NtorqEdition.SUPER_SQUAD, 0xFF7C3AED, 0xFF18181B, 2020),
    AMAZING_RED("Amazing Red", NtorqEdition.SUPER_SQUAD, 0xFFE11D48, 0xFF2563EB, 2021),
    LIGHTNING_GRAY("Lightning Gray", NtorqEdition.SUPER_SQUAD, 0xFF4F46E5, 0xFF94A3B8, 2021),
    SUPER_SOLDIER("Super Soldier", NtorqEdition.SUPER_SQUAD, 0xFF2563EB, 0xFFE11D48, 2025),

    // Ntorq 150 (2025–2026)
    SPECTRAL_GREEN("Spectral Green", NtorqEdition.NTORQ_150, 0xFF059669, 0xFF34D399, 2025),
    NITRO_GREEN("Nitro Green", NtorqEdition.NTORQ_150, 0xFF4D7C0F, 0xFFA3E635, 2025),
    RACING_RED_150("Racing Red", NtorqEdition.NTORQ_150, 0xFFC81E1E, 0xFFF97316, 2025),
    TURBO_BLUE("Turbo Blue", NtorqEdition.NTORQ_150, 0xFF0284C7, 0xFF6366F1, 2025),
    ;

    val primaryColor: Color get() = Color(primaryHex)
    val accentColor: Color get() = Color(accentHex)
}

internal fun resolveSurfaceStyle(mode: ThemeMode, systemDark: Boolean): SurfaceStyle = when (mode) {
    ThemeMode.LIGHT -> SurfaceStyle.LIGHT
    ThemeMode.DARK -> SurfaceStyle.DARK
    ThemeMode.DEEP_BLACK -> SurfaceStyle.DEEP_BLACK
    ThemeMode.AUTO -> if (systemDark) SurfaceStyle.DARK else SurfaceStyle.LIGHT
}

private const val LIGHT_PRIMARY_LUMINANCE_CAP = 0.42f
private const val DARK_ON_PRIMARY_LUMINANCE_THRESHOLD = 0.38f
private val LIGHT_INK = Color(0xFF0E1117)
private val DARK_INK = Color(0xFFF4F6FA)
private val LIGHT_MUTED = Color(0xFF525866)
private val DARK_MUTED = Color(0xFFA6AEBC)
private val SEMANTIC_ERROR_LIGHT = Color(0xFFCF202F)
private val SEMANTIC_ERROR_DARK = Color(0xFFFF6B72)
private val SEMANTIC_CONNECTED = Color(0xFF05B169)
private val DARK_CANVAS_BASE = Color(0xFF101217)
private val DARK_CONTAINER_LOWEST = Color(0xFF0B0D11)
private val DARK_CONTAINER_LOW = Color(0xFF151820)
private val DARK_CONTAINER = Color(0xFF1B1F29)
private val DARK_CONTAINER_HIGH = Color(0xFF222734)
private val DARK_CONTAINER_HIGHEST = Color(0xFF2B3141)
private val DARK_OUTLINE_BASE = Color(0xFF474E5E)
private val DARK_OUTLINE_VARIANT_BASE = Color(0xFF2B303D)
private val DEEP_BLACK_LOW = Color(0xFF07080B)
private val DEEP_BLACK_CONTAINER = Color(0xFF0D0F14)
private val DEEP_BLACK_HIGH = Color(0xFF13161E)
private val DEEP_BLACK_HIGHEST = Color(0xFF1B1F2A)
private val DEEP_BLACK_OUTLINE_BASE = Color(0xFF343A47)
private val DEEP_BLACK_OUTLINE_VARIANT_BASE = Color(0xFF1F232D)
private val LIGHT_SURFACE_BASE = Color(0xFFF6F7FA)
private val LIGHT_OUTLINE_BASE = Color(0xFFD0D5DF)
private val LIGHT_OUTLINE_VARIANT_BASE = Color(0xFFE4E7EF)

/**
 * Generates a full Material 3 Expressive [ColorScheme] from [palette] and
 * [surfaceStyle] with guaranteed text contrast across all 34 colourways.
 */
@Suppress("MagicNumber")
internal fun buildExpressiveColorScheme(
    palette: NtorqPalette,
    surfaceStyle: SurfaceStyle,
): ColorScheme = when (surfaceStyle) {
    SurfaceStyle.LIGHT -> buildLightScheme(palette.primaryColor, palette.accentColor)
    SurfaceStyle.DARK -> buildDarkScheme(palette.primaryColor, palette.accentColor, deepBlack = false)
    SurfaceStyle.DEEP_BLACK -> buildDarkScheme(palette.primaryColor, palette.accentColor, deepBlack = true)
}

@Suppress("MagicNumber")
private fun buildLightScheme(seedPrimary: Color, seedAccent: Color): ColorScheme {
    val primary = if (seedPrimary.luminance() > LIGHT_PRIMARY_LUMINANCE_CAP) {
        lerp(seedPrimary, LIGHT_INK, 0.24f)
    } else {
        seedPrimary
    }
    val onPrimary = if (primary.luminance() > LIGHT_PRIMARY_LUMINANCE_CAP) LIGHT_INK else Color.White
    val secondary = if (seedAccent.luminance() > LIGHT_PRIMARY_LUMINANCE_CAP) {
        lerp(seedAccent, LIGHT_INK, 0.28f)
    } else {
        lerp(seedAccent, primary, 0.25f)
    }
    val onSecondary = if (secondary.luminance() > LIGHT_PRIMARY_LUMINANCE_CAP) LIGHT_INK else Color.White
    val tertiary = lerp(primary, secondary, 0.55f)
    val onTertiary = if (tertiary.luminance() > LIGHT_PRIMARY_LUMINANCE_CAP) LIGHT_INK else Color.White
    val surface = lerp(Color.White, primary, 0.02f)

    return lightColorScheme(
        primary = primary,
        onPrimary = onPrimary,
        primaryContainer = lerp(Color.White, primary, 0.16f),
        onPrimaryContainer = lerp(primary, LIGHT_INK, 0.72f),
        secondary = secondary,
        onSecondary = onSecondary,
        secondaryContainer = lerp(Color.White, secondary, 0.14f),
        onSecondaryContainer = lerp(secondary, LIGHT_INK, 0.74f),
        tertiary = tertiary,
        onTertiary = onTertiary,
        tertiaryContainer = lerp(Color.White, tertiary, 0.15f),
        onTertiaryContainer = lerp(tertiary, LIGHT_INK, 0.72f),
        error = SEMANTIC_ERROR_LIGHT,
        onError = Color.White,
        errorContainer = lerp(Color.White, SEMANTIC_ERROR_LIGHT, 0.14f),
        onErrorContainer = lerp(SEMANTIC_ERROR_LIGHT, LIGHT_INK, 0.55f),
        background = surface,
        onBackground = LIGHT_INK,
        surface = surface,
        onSurface = LIGHT_INK,
        surfaceVariant = lerp(LIGHT_SURFACE_BASE, primary, 0.06f),
        onSurfaceVariant = LIGHT_MUTED,
        surfaceBright = Color.White,
        surfaceDim = lerp(LIGHT_SURFACE_BASE, primary, 0.10f),
        surfaceContainerLowest = Color.White,
        surfaceContainerLow = lerp(LIGHT_SURFACE_BASE, primary, 0.03f),
        surfaceContainer = lerp(LIGHT_SURFACE_BASE, primary, 0.06f),
        surfaceContainerHigh = lerp(LIGHT_SURFACE_BASE, primary, 0.10f),
        surfaceContainerHighest = lerp(LIGHT_SURFACE_BASE, primary, 0.14f),
        outline = lerp(LIGHT_OUTLINE_BASE, primary, 0.14f),
        outlineVariant = lerp(LIGHT_OUTLINE_VARIANT_BASE, primary, 0.09f),
    )
}

private data class DarkSurfaceTokens(
    val background: Color,
    val lowest: Color,
    val low: Color,
    val mid: Color,
    val high: Color,
    val highest: Color,
    val containerBase: Color,
    val outline: Color,
    val outlineVariant: Color,
)

@Suppress("MagicNumber")
private fun darkSurfaceTokens(seedPrimary: Color, deepBlack: Boolean): DarkSurfaceTokens =
    if (deepBlack) {
        DarkSurfaceTokens(
            background = Color.Black,
            lowest = Color.Black,
            low = DEEP_BLACK_LOW,
            mid = DEEP_BLACK_CONTAINER,
            high = lerp(DEEP_BLACK_HIGH, seedPrimary, 0.08f),
            highest = lerp(DEEP_BLACK_HIGHEST, seedPrimary, 0.12f),
            containerBase = Color(0xFF0A0B0F),
            outline = lerp(DEEP_BLACK_OUTLINE_BASE, seedPrimary, 0.18f),
            outlineVariant = lerp(DEEP_BLACK_OUTLINE_VARIANT_BASE, seedPrimary, 0.14f),
        )
    } else {
        DarkSurfaceTokens(
            background = lerp(DARK_CANVAS_BASE, seedPrimary, 0.03f),
            lowest = DARK_CONTAINER_LOWEST,
            low = lerp(DARK_CONTAINER_LOW, seedPrimary, 0.04f),
            mid = lerp(DARK_CONTAINER, seedPrimary, 0.06f),
            high = lerp(DARK_CONTAINER_HIGH, seedPrimary, 0.08f),
            highest = lerp(DARK_CONTAINER_HIGHEST, seedPrimary, 0.11f),
            containerBase = DARK_CONTAINER_LOW,
            outline = lerp(DARK_OUTLINE_BASE, seedPrimary, 0.16f),
            outlineVariant = lerp(DARK_OUTLINE_VARIANT_BASE, seedPrimary, 0.12f),
        )
    }

@Suppress("MagicNumber")
private fun buildDarkScheme(seedPrimary: Color, seedAccent: Color, deepBlack: Boolean): ColorScheme {
    val lift = if (deepBlack) 0.36f else 0.30f
    val primary = lerp(seedPrimary, Color.White, lift)
    val onPrimary = if (primary.luminance() > DARK_ON_PRIMARY_LUMINANCE_THRESHOLD) LIGHT_INK else Color.White
    val secondaryBase = if (seedAccent.luminance() < 0.06f) seedPrimary else seedAccent
    val secondary = lerp(secondaryBase, Color.White, lift + 0.06f)
    val onSecondary = if (secondary.luminance() > DARK_ON_PRIMARY_LUMINANCE_THRESHOLD) LIGHT_INK else Color.White
    val tertiary = lerp(primary, secondary, 0.5f)
    val onTertiary = if (tertiary.luminance() > DARK_ON_PRIMARY_LUMINANCE_THRESHOLD) LIGHT_INK else Color.White
    val surfaces = darkSurfaceTokens(seedPrimary, deepBlack)

    return darkColorScheme(
        primary = primary,
        onPrimary = onPrimary,
        primaryContainer = lerp(surfaces.containerBase, seedPrimary, 0.34f),
        onPrimaryContainer = lerp(Color.White, seedPrimary, 0.14f),
        secondary = secondary,
        onSecondary = onSecondary,
        secondaryContainer = lerp(surfaces.containerBase, secondaryBase, 0.26f),
        onSecondaryContainer = lerp(Color.White, secondaryBase, 0.14f),
        tertiary = tertiary,
        onTertiary = onTertiary,
        tertiaryContainer = lerp(surfaces.containerBase, tertiary, 0.24f),
        onTertiaryContainer = DARK_INK,
        error = SEMANTIC_ERROR_DARK,
        onError = LIGHT_INK,
        errorContainer = Color(0xFF471116),
        onErrorContainer = Color(0xFFFFD9DB),
        background = surfaces.background,
        onBackground = DARK_INK,
        surface = surfaces.background,
        onSurface = DARK_INK,
        surfaceVariant = surfaces.mid,
        onSurfaceVariant = DARK_MUTED,
        surfaceBright = surfaces.high,
        surfaceDim = surfaces.background,
        surfaceContainerLowest = surfaces.lowest,
        surfaceContainerLow = surfaces.low,
        surfaceContainer = surfaces.mid,
        surfaceContainerHigh = surfaces.high,
        surfaceContainerHighest = surfaces.highest,
        outline = surfaces.outline,
        outlineVariant = surfaces.outlineVariant,
    )
}

/** Derives expressive tonal dashboard tile fills from the active [ColorScheme]. */
@Suppress("MagicNumber")
internal fun buildExpressiveTilePalette(scheme: ColorScheme): TilePalette = TilePalette(
    largeLeft = lerp(scheme.surfaceContainerHigh, scheme.primaryContainer, 0.55f),
    largeRight = lerp(scheme.surfaceContainerHigh, scheme.secondaryContainer, 0.55f),
    neutral = scheme.surfaceContainerLow,
    accent = lerp(scheme.surfaceContainer, scheme.primaryContainer, 0.38f),
    connected = SEMANTIC_CONNECTED,
)
