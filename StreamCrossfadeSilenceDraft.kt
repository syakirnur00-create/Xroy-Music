package com.xroymusic.android.playback.stream

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

data class XroyCrossfadeSilenceState(
    val crossfadeEnabled: Boolean = false,
    val crossfadeDurationMs: Long = 3_000L,
    val skipSilenceEnabled: Boolean = false,
    val skippedSegmentsCount: Int = 0
)

/**
 * Draf tetapan crossfade antara lagu dan langkau jeda senyap untuk XROY MUSIC.
 * Kerangka logik draf di GitHub; belum disambungkan ke enjin main balik atau APK sebenar.
 */
class XroyStreamCrossfadeSilenceDraft {

    private val _state = MutableStateFlow(XroyCrossfadeSilenceState())
    val state: StateFlow<XroyCrossfadeSilenceState> = _state.asStateFlow()

    fun setCrossfade(enabled: Boolean, durationMs: Long = _state.value.crossfadeDurationMs) {
        _state.value = _state.value.copy(
            crossfadeEnabled = enabled,
            crossfadeDurationMs = durationMs.coerceIn(500L, 12_000L)
        )
    }

    fun setSkipSilence(enabled: Boolean) {
        _state.value = _state.value.copy(skipSilenceEnabled = enabled)
    }

    fun recordSkippedSilence() {
        val current = _state.value
        if (!current.skipSilenceEnabled) return
        _state.value = current.copy(
            skippedSegmentsCount = current.skippedSegmentsCount + 1
        )
    }

    fun resetSkippedCount() {
        _state.value = _state.value.copy(skippedSegmentsCount = 0)
    }
}
