package com.xroymusic.android.playback.stream

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

enum class XroyAudioBitrateProfile {
    AUTO_ADAPTIVE,
    LOW_DATA_64K,
    STANDARD_128K,
    HIGH_256K
}

data class XroyPreloadTask(
    val trackId: String,
    val bitrateProfile: XroyAudioBitrateProfile,
    val progressPercent: Int = 0,
    val isReady: Boolean = false
)

data class XroyStreamQualityPreloadState(
    val selectedProfile: XroyAudioBitrateProfile = XroyAudioBitrateProfile.AUTO_ADAPTIVE,
    val activeBitrateKbps: Int? = null,
    val preloadNextEnabled: Boolean = true,
    val activePreloadTask: XroyPreloadTask? = null
)

/**
 * Draf pemilihan kualiti audio dan pramuatan strim lagu seterusnya untuk XROY MUSIC.
 * Kerangka logik draf di GitHub; belum disambungkan ke enjin main balik atau APK sebenar.
 */
class XroyStreamQualityPreloadDraft {

    private val _state = MutableStateFlow(XroyStreamQualityPreloadState())
    val state: StateFlow<XroyStreamQualityPreloadState> = _state.asStateFlow()

    fun setBitrateProfile(profile: XroyAudioBitrateProfile) {
        val estimatedKbps = when (profile) {
            XroyAudioBitrateProfile.AUTO_ADAPTIVE -> null
            XroyAudioBitrateProfile.LOW_DATA_64K -> 64
            XroyAudioBitrateProfile.STANDARD_128K -> 128
            XroyAudioBitrateProfile.HIGH_256K -> 256
        }
        _state.value = _state.value.copy(
            selectedProfile = profile,
            activeBitrateKbps = estimatedKbps
        )
    }

    fun setPreloadNextEnabled(enabled: Boolean) {
        _state.value = _state.value.copy(
            preloadNextEnabled = enabled,
            activePreloadTask = if (enabled) _state.value.activePreloadTask else null
        )
    }

    fun startPreloadTrack(trackId: String) {
        if (!_state.value.preloadNextEnabled) return
        _state.value = _state.value.copy(
            activePreloadTask = XroyPreloadTask(
                trackId = trackId,
                bitrateProfile = _state.value.selectedProfile,
                progressPercent = 0,
                isReady = false
            )
        )
    }

    fun updatePreloadProgress(progressPercent: Int) {
        val task = _state.value.activePreloadTask ?: return
        val clamped = progressPercent.coerceIn(0, 100)
        _state.value = _state.value.copy(
            activePreloadTask = task.copy(
                progressPercent = clamped,
                isReady = clamped >= 100
            )
        )
    }
}
