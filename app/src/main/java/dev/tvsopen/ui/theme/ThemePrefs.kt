package dev.tvsopen.ui.theme

import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

/** How the app picks its surface brightness mode. */
enum class ThemeMode(val label: String) {
    AUTO("Auto"),
    LIGHT("Light"),
    DARK("Dark"),
    DEEP_BLACK("Deep Black"),
}

/**
 * Persisted appearance preferences (surface brightness [mode] and Ntorq
 * colourway [palette]).
 *
 * Defaults to [ThemeMode.DARK] with [NtorqPalette.RASKIL_ORANGE].
 *
 * A process-scoped singleton rather than a ViewModel for the same reason as
 * `Session`: the activity is the only writer, but Compose needs observable
 * state above it.
 */
object ThemePrefs {

    private const val KEY_MODE = "theme_mode"
    private const val KEY_PALETTE = "theme_palette"

    /** Observable so the appearance card and app root recompose on change. */
    var mode by mutableStateOf(ThemeMode.DARK)
        private set

    /** Observable Ntorq colourway accent palette. */
    var palette by mutableStateOf(NtorqPalette.RASKIL_ORANGE)
        private set

    @Volatile
    private var loaded = false

    /** Idempotent. Safe to call on every activity creation. */
    fun load(ctx: Context) {
        if (loaded) return
        synchronized(this) {
            if (loaded) return
            val prefs = ctx.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            val rawMode = prefs.getString(KEY_MODE, null)
            val rawPalette = prefs.getString(KEY_PALETTE, null)
            mode = ThemeMode.entries.firstOrNull { it.name == rawMode } ?: ThemeMode.DARK
            palette = NtorqPalette.entries.firstOrNull { it.name == rawPalette }
                ?: NtorqPalette.RASKIL_ORANGE
            loaded = true
        }
    }

    fun set(ctx: Context, next: ThemeMode) {
        mode = next
        ctx.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .edit().putString(KEY_MODE, next.name).apply()
    }

    fun setPalette(ctx: Context, next: NtorqPalette) {
        palette = next
        ctx.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .edit().putString(KEY_PALETTE, next.name).apply()
    }

    private const val PREFS = "tvsride"
}