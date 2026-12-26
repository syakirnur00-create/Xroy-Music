package com.xroymusic.android.playback.stream

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

enum class XroyServiceLifecycleState {
    IDLE,
    STARTING,
    ACTIVE_FOREGROUND,
    STOPPING
}

data class XroyMediaSessionDraftState(
    val serviceState: XroyServiceLifecycleState = XroyServiceLifecycleState.IDLE,
    val isPlaying: Boolean = false,
    val currentTrackId: String? = null,
    val sessionTitle: String = "XROY MUSIC",
    val keepServiceAlive: Boolean = false
)

/**
 * Draf keadaan sesi media dan kitar hayat servis latar belakang untuk XROY MUSIC.
 * Kerangka logik draf di GitHub; belum disambungkan ke enjin main balik atau APK sebenar.
 */
class XroyStreamMediaSessionServiceDraft {

    private val _state = MutableStateFlow(XroyMediaSessionDraftState())
    val state: StateFlow<XroyMediaSessionDraftState> = _state.asStateFlow()

    fun bindActiveTrack(trackId: String, title: String, autoPlay: Boolean = true) {
        val current = _state.value
        _state.value = current.copy(
            serviceState = XroyServiceLifecycleState.ACTIVE_FOREGROUND,
            isPlaying = autoPlay,
            currentTrackId = trackId,
            sessionTitle = title.ifBlank { "XROY MUSIC" },
            keepServiceAlive = true
        )
    }

    fun setPlaying(playing: Boolean) {
        _state.value = _state.value.copy(
            isPlaying = playing,
            serviceState = if (_state.value.currentTrackId != null) {
                XroyServiceLifecycleState.ACTIVE_FOREGROUND
            } else {
                _state.value.serviceState
            }
        )
    }

    fun updateKeepServiceAlive(keepAlive: Boolean) {
        val current = _state.value
        _state.value = current.copy(
            keepServiceAlive = keepAlive,
            serviceState = if (!keepAlive && !current.isPlaying) {
                XroyServiceLifecycleState.STOPPING
            } else {
                current.serviceState
            }
        )
    }

    fun releaseSession() {
        _state.value = XroyMediaSessionDraftState()
    }
}
