package com.xroymusic.android.playback.stream

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

enum class XroyAudioOutputRoute {
    SPEAKER,
    WIRED_HEADSET,
    BLUETOOTH_A2DP,
    EXTERNAL_CAST
}

data class XroyAudioRouteState(
    val activeRoute: XroyAudioOutputRoute = XroyAudioOutputRoute.SPEAKER,
    val deviceName: String = "Internal Speaker",
    val pauseOnRouteDisconnect: Boolean = true,
    val pauseOnMute: Boolean = false
)

/**
 * Draf pemantauan laluan output audio dan polisi jeda untuk XROY MUSIC.
 * Kerangka logik draf di GitHub; belum disambungkan ke enjin main balik atau APK sebenar.
 */
class XroyStreamOutputRouteDraft {

    private val _state = MutableStateFlow(XroyAudioRouteState())
    val state: StateFlow<XroyAudioRouteState> = _state.asStateFlow()

    fun updateOutputRoute(route: XroyAudioOutputRoute, deviceName: String) {
        _state.value = _state.value.copy(
            activeRoute = route,
            deviceName = deviceName.ifBlank { route.name }
        )
    }

    fun setPauseOnRouteDisconnect(enabled: Boolean) {
        _state.value = _state.value.copy(pauseOnRouteDisconnect = enabled)
    }

    fun setPauseOnMute(enabled: Boolean) {
        _state.value = _state.value.copy(pauseOnMute = enabled)
    }
}
