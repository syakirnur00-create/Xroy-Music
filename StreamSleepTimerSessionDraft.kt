package com.xroymusic.android.playback.stream

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

data class XroySleepTimerSessionState(
    val sleepTimerActive: Boolean = false,
    val remainingSeconds: Int = 0,
    val stopAfterCurrentTrack: Boolean = false,
    val isPlaybackPausedByTimer: Boolean = false
)

/**
 * Draf pemasa tidur dan kawalan henti sesi strim untuk XROY MUSIC.
 * Kerangka logik draf di GitHub; belum disambungkan ke enjin main balik atau APK sebenar.
 */
class XroyStreamSleepTimerSessionDraft {

    private val _state = MutableStateFlow(XroySleepTimerSessionState())
    val state: StateFlow<XroySleepTimerSessionState> = _state.asStateFlow()

    fun startCountdown(minutes: Int) {
        val safeSeconds = (minutes.coerceIn(1, 360)) * 60
        _state.value = XroySleepTimerSessionState(
            sleepTimerActive = true,
            remainingSeconds = safeSeconds,
            stopAfterCurrentTrack = false,
            isPlaybackPausedByTimer = false
        )
    }

    fun tickOneSecond() {
        val current = _state.value
        if (!current.sleepTimerActive || current.remainingSeconds <= 0) return
        val nextSec = (current.remainingSeconds - 1).coerceAtLeast(0)
        if (nextSec == 0) {
            _state.value = current.copy(
                sleepTimerActive = false,
                remainingSeconds = 0,
                isPlaybackPausedByTimer = true
            )
        } else {
            _state.value = current.copy(remainingSeconds = nextSec)
        }
    }

    fun setStopAfterCurrentTrack(enabled: Boolean) {
        _state.value = _state.value.copy(
            sleepTimerActive = enabled || _state.value.sleepTimerActive,
            stopAfterCurrentTrack = enabled
        )
    }

    fun cancelSleepTimer() {
        _state.value = XroySleepTimerSessionState()
    }
}
