package dev.tvsopen.ui.theme

import android.app.Activity
import android.content.Context
import android.content.ContextWrapper
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Typography
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.remember
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.view.WindowCompat

/**
 * Connected status dot. Fixed rather than taken from the palette, so "the
 * link is up" looks the same on every phone. A dot only, never behind text.
 */
val ConnectedGreen = Color(0xFF05B169)

private val DefaultLightScheme = buildExpressiveColorScheme(NtorqPalette.RASKIL_ORANGE, SurfaceStyle.LIGHT)
private val DefaultLightTiles = buildExpressiveTilePalette(DefaultLightScheme)

val LocalTilePalette = staticCompositionLocalOf { DefaultLightTiles }

private val ThumbIconSize = SwitchDefaults.IconSize

/**
 * The single switch used everywhere, styled with Material 3 Expressive tokens
 * so it adapts automatically to Light, Dark, Deep Black, and any selected
 * [NtorqPalette], with a check mark in the thumb when on so the state does
 * not rest on colour alone.
 *
 * Pass `onCheckedChange = null` when a parent row is the toggleable target
 * (see `SettingSwitchRow`); the switch is then display-only.
 */
@Composable
fun AppSwitch(
    checked: Boolean,
    onCheckedChange: ((Boolean) -> Unit)?,
    modifier: Modifier = Modifier,
) {
    val scheme = MaterialTheme.colorScheme
    Switch(
        checked = checked,
        onCheckedChange = onCheckedChange,
        // Material's Switch only reserves the 48 dp touch-target box when it
        // is itself clickable. A display-only switch (null callback, the row
        // owns the toggle) keeps the same box so its row does not shrink.
        modifier = if (onCheckedChange == null) {
            modifier.minimumInteractiveComponentSize()
        } else {
            modifier
        },
        colors = SwitchDefaults.colors(
            checkedTrackColor = scheme.primary,
            checkedThumbColor = scheme.onPrimary,
            checkedBorderColor = Color.Transparent,
            uncheckedTrackColor = scheme.surfaceContainerHighest,
            uncheckedThumbColor = scheme.outline,
            uncheckedBorderColor = scheme.outline,
        ),
        thumbContent = if (checked) {
            { Icon(Icons.Filled.Check, contentDescription = null, Modifier.size(ThumbIconSize)) }
        } else {
            null
        },
    )
}

/**
 * Material 3 Expressive typography in the bundled Figtree font: stronger
 * display and headline weight contrast paired with crisp tracked labels.
 */
private val AppTypography = Typography(
    displaySmall = TextStyle(
        fontSize = 36.sp,
        lineHeight = 42.sp,
        fontWeight = FontWeight.Bold,
        letterSpacing = (-0.5).sp,
    ),
    headlineLarge = TextStyle(
        fontSize = 32.sp,
        lineHeight = 38.sp,
        fontWeight = FontWeight.Bold,
        letterSpacing = (-0.4).sp,
    ),
    headlineMedium = TextStyle(
        fontSize = 24.sp,
        lineHeight = 30.sp,
        fontWeight = FontWeight.SemiBold,
        letterSpacing = (-0.2).sp,
    ),
    headlineSmall = TextStyle(
        fontSize = 24.sp,
        lineHeight = 32.sp,
        fontWeight = FontWeight.SemiBold,
    ),
    titleLarge = TextStyle(
        fontSize = 22.sp,
        lineHeight = 28.sp,
        fontWeight = FontWeight.SemiBold,
    ),
    titleMedium = TextStyle(
        fontSize = 16.sp,
        lineHeight = 22.sp,
        fontWeight = FontWeight.SemiBold,
        letterSpacing = 0.1.sp,
    ),
    titleSmall = TextStyle(
        fontSize = 14.sp,
        lineHeight = 20.sp,
        fontWeight = FontWeight.SemiBold,
        letterSpacing = 0.1.sp,
    ),
    labelLarge = TextStyle(
        fontSize = 15.sp,
        lineHeight = 20.sp,
        fontWeight = FontWeight.SemiBold,
    ),
    labelMedium = TextStyle(
        fontSize = 12.sp,
        lineHeight = 16.sp,
        fontWeight = FontWeight.Bold,
        letterSpacing = 0.8.sp,
    ),
    bodyMedium = TextStyle(
        fontSize = 14.sp,
        lineHeight = 20.sp,
    ),
    bodySmall = TextStyle(
        fontSize = 12.sp,
        lineHeight = 16.sp,
    ),
).inAppFont()

/**
 * Corner scale. Screens use these through `MaterialTheme.shapes`; none of
 * them declares a radius of its own.
 */
private val AppShapes = Shapes(
    extraSmall = RoundedCornerShape(12.dp),
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(28.dp),
)

/** Tabular numerals for telemetry readouts only, never prose. */
val NumberStyle = TextStyle(
    fontFamily = FontFamily.Monospace,
    fontWeight = FontWeight.SemiBold,
)

/**
 * Equal-width digits, so a live readout does not shuffle sideways as its
 * value changes. For telemetry figures, never for prose.
 */
fun TextStyle.tabular(): TextStyle = copy(fontFeatureSettings = "tnum")

private tailrec fun Context.findActivity(): Activity? = when (this) {
    is Activity -> this
    is ContextWrapper -> baseContext.findActivity()
    else -> null
}

/**
 * Applies the Material 3 Expressive palette for [mode] and [palette].
 *
 * Colour source, in order:
 *  - [NtorqPalette.WALLPAPER] is the Material You option: colours come from
 *    the rider's wallpaper on Android 12 and later, and from the generated
 *    fallback scheme below that. [dynamicColor] exists for the screenshot
 *    tests, which pin the fallback.
 *  - Every other palette is a TVS Ntorq colourway, generated by
 *    [buildExpressiveColorScheme]; choosing one is never overridden by the
 *    wallpaper.
 *
 * [ThemeMode.AUTO] follows the system setting via [darkTheme].
 * [ThemeMode.DEEP_BLACK] renders true `#000000` AMOLED surfaces and system
 * bars, whichever palette is selected.
 */
@Composable
fun TVSRideTheme(
    mode: ThemeMode = ThemeMode.AUTO,
    darkTheme: Boolean = isSystemInDarkTheme(),
    palette: NtorqPalette = ThemePrefs.palette,
    dynamicColor: Boolean = true,
    content: @Composable () -> Unit,
) {
    val surfaceStyle = resolveSurfaceStyle(mode, darkTheme)
    val wallpaperScheme = wallpaperScheme(palette, surfaceStyle, dynamicColor)
    val colorScheme = remember(palette, surfaceStyle, wallpaperScheme) {
        val base = wallpaperScheme ?: buildExpressiveColorScheme(palette, surfaceStyle)
        if (surfaceStyle == SurfaceStyle.DEEP_BLACK) {
            base.withDeepBlackCanvas()
        } else {
            base.withTonalCanvas()
        }
    }
    val tilePalette = remember(colorScheme) {
        buildExpressiveTilePalette(colorScheme)
    }
    val view = LocalView.current
    if (!view.isInEditMode) {
        val isLight = surfaceStyle == SurfaceStyle.LIGHT
        val statusBarColor = colorScheme.background.toArgb()
        val navBarColor = if (surfaceStyle == SurfaceStyle.DEEP_BLACK) {
            Color.Black.toArgb()
        } else {
            colorScheme.surfaceContainer.toArgb()
        }
        SideEffect {
            val window = view.context.findActivity()?.window ?: return@SideEffect
            @Suppress("DEPRECATION")
            window.statusBarColor = statusBarColor
            @Suppress("DEPRECATION")
            window.navigationBarColor = navBarColor
            val controller = WindowCompat.getInsetsController(window, view)
            controller.isAppearanceLightStatusBars = isLight
            controller.isAppearanceLightNavigationBars = isLight
        }
    }

    CompositionLocalProvider(
        LocalTilePalette provides tilePalette,
    ) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = AppTypography,
            shapes = AppShapes,
            content = content,
        )
    }
}

/**
 * The Material You scheme, or null when a Ntorq colourway is selected (the
 * expressive generator is the colour source then). Deep Black takes the
 * dark variant; its canvas is forced to true black by the caller.
 */
@Composable
private fun wallpaperScheme(
    palette: NtorqPalette,
    surfaceStyle: SurfaceStyle,
    dynamicColor: Boolean,
): ColorScheme? {
    if (palette != NtorqPalette.WALLPAPER) return null
    val dark = surfaceStyle != SurfaceStyle.LIGHT
    val ctx = LocalContext.current
    return when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S ->
            if (dark) dynamicDarkColorScheme(ctx) else dynamicLightColorScheme(ctx)
        dark -> FallbackDarkColors
        else -> FallbackLightColors
    }
}

/**
 * The window canvas is `surfaceContainer` and cards sit on it in
 * `surfaceBright`, the pairing the Android settings app uses. Separation is
 * tonal, so cards need neither borders nor shadows.
 */
private fun ColorScheme.withTonalCanvas(): ColorScheme = copy(background = surfaceContainer)

private val DeepBlackContainerLow = Color(0xFF07080B)
private val DeepBlackContainer = Color(0xFF0D0F14)

/** True `#000000` canvas and lowest surfaces; accents keep their colour. */
private fun ColorScheme.withDeepBlackCanvas(): ColorScheme = copy(
    background = Color.Black,
    surface = Color.Black,
    surfaceDim = Color.Black,
    surfaceContainerLowest = Color.Black,
    surfaceContainerLow = DeepBlackContainerLow,
    surfaceContainer = DeepBlackContainer,
)
