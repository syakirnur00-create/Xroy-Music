package com.xroymusic.android.playback.effects

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

enum class XroyEqPreset(val label: String) {
    FLAT("Flat"),
    BASS_BOOST("Bass Boost"),
    VOCAL("Vocal Clarity"),
    ACOUSTIC("Acoustic")
}

data class XroyAudioEffectsState(
    val equalizerEnabled: Boolean = false,
    val activePreset: XroyEqPreset = XroyEqPreset.FLAT,
    val bandGainsDb: List<Float> = listOf(0f, 0f, 0f, 0f, 0f),
    val loudnessNormalizationEnabled: Boolean = true,
    val targetGainDb: Float = 0f
)

/**
 * Draf keadaan equalizer dan normalisasi tahap bunyi untuk XROY MUSIC.
 * Rujukan seni bina asal: EqualizerAudioProcessor.kt & NormalizationAudioProcessor.kt (Metrolist, GPL-3.0)[span_1](start_span)[span_1](end_span).
 */
class XroyAudioEffectsDraft {

    private val _state = MutableStateFlow(XroyAudioEffectsState())
    val state: StateFlow<XroyAudioEffectsState> = _state.asStateFlow()

    fun setEqualizerEnabled(enabled: Boolean) {
        _state.value = _state.value.copy(equalizerEnabled = enabled)
    }

    fun selectPreset(preset: XroyEqPreset) {
        val gains = when (preset) {
            XroyEqPreset.FLAT -> listOf(0f, 0f, 0f, 0f, 0f)
            XroyEqPreset.BASS_BOOST -> listOf(4.5f, 3.0f, 0f, -0.5f, 0f)
            XroyEqPreset.VOCAL -> listOf(-1.5f, 1.0f, 3.5f, 2.5f, 1.0f)
            XroyEqPreset.ACOUSTIC -> listOf(2.0f, 1.5f, 0.5f, 2.0f, 2.5f)
        }
        _state.value = _state.value.copy(
            activePreset = preset,
            bandGainsDb = gains,
            equalizerEnabled = true
        )
    }

    fun updateBandGain(bandIndex: Int, gainDb: Float) {
        val current = _state.value.bandGainsDb.toMutableList()
        if (bandIndex !in current.indices) return
        current[bandIndex] = gainDb.coerceIn(-12f, 12f)
        _state.value = _state.value.copy(bandGainsDb = current)
    }

    fun setLoudnessNormalizationEnabled(enabled: Boolean) {
        _state.value = _state.value.copy(
            loudnessNormalizationEnabled = enabled,
            targetGainDb = if (enabled) 0f else _state.value.targetGainDb
        )
    }
}
