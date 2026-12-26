package com.xroymusic.android.playback.stream

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

enum class XroyStreamRecoveryAction {
    NONE,
    RETRY_STREAM,
    REFRESH_URL,
    WAIT_NETWORK,
    FALLBACK_TRACK
}

data class XroyStreamRecoveryState(
    val trackId: String? = null,
    val attemptsUsed: Int = 0,
    val maxAttempts: Int = 3,
    val isNetworkAvailable: Boolean = true,
    val recommendedAction: XroyStreamRecoveryAction = XroyStreamRecoveryAction.NONE,
    val lastErrorMessage: String? = null
)

/**
 * Draf polisi cubaan semula dan pemulihan strim audio untuk XROY MUSIC.
 * Kerangka logik draf di GitHub; belum disambungkan ke enjin main balik atau APK sebenar.
 */
class XroyStreamRecoveryPolicyDraft {

    private val _state = MutableStateFlow(XroyStreamRecoveryState())
    val state: StateFlow<XroyStreamRecoveryState> = _state.asStateFlow()

    fun setNetworkAvailable(available: Boolean) {
        val current = _state.value
        val nextAction = if (!available) {
            XroyStreamRecoveryAction.WAIT_NETWORK
        } else if (current.recommendedAction == XroyStreamRecoveryAction.WAIT_NETWORK) {
            XroyStreamRecoveryAction.RETRY_STREAM
        } else {
            current.recommendedAction
        }
        _state.value = current.copy(
            isNetworkAvailable = available,
            recommendedAction = nextAction
        )
    }

    fun onStreamFailure(trackId: String, errorMessage: String) {
        val current = _state.value
        val nextAttempts = current.attemptsUsed + 1
        val nextAction = when {
            !current.isNetworkAvailable -> XroyStreamRecoveryAction.WAIT_NETWORK
            nextAttempts == 1 -> XroyStreamRecoveryAction.RETRY_STREAM
            nextAttempts < current.maxAttempts -> XroyStreamRecoveryAction.REFRESH_URL
            else -> XroyStreamRecoveryAction.FALLBACK_TRACK
        }
        _state.value = current.copy(
            trackId = trackId,
            attemptsUsed = nextAttempts,
            recommendedAction = nextAction,
            lastErrorMessage = errorMessage
        )
    }

    fun onStreamRecovered(trackId: String) {
        _state.value = XroyStreamRecoveryState(
            trackId = trackId,
            attemptsUsed = 0,
            maxAttempts = _state.value.maxAttempts,
            isNetworkAvailable = _state.value.isNetworkAvailable,
            recommendedAction = XroyStreamRecoveryAction.NONE,
            lastErrorMessage = null
        )
    }

    fun resetPolicy() {
        _state.value = XroyStreamRecoveryState()
    }
}
