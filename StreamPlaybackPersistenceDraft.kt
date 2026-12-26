package com.xroymusic.android.playback.stream

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

data class XroySavedPlaybackSnapshot(
    val lastTrackId: String? = null,
    val lastPositionMs: Long = 0L,
    val queueTrackIds: List<String> = emptyList(),
    val queueIndex: Int = -1,
    val shuffleEnabled: Boolean = false,
    val repeatModeIndex: Int = 0,
    val savedAtMs: Long = 0L
)

/**
 * Draf penyimpanan snapshot giliran dan posisi main balik untuk XROY MUSIC.
 * Kerangka logik draf di GitHub; belum disambungkan ke enjin main balik atau APK sebenar.
 */
class XroyStreamPlaybackPersistenceDraft {

    private val _snapshot = MutableStateFlow(XroySavedPlaybackSnapshot())
    val snapshot: StateFlow<XroySavedPlaybackSnapshot> = _snapshot.asStateFlow()

    fun saveSnapshot(
        trackId: String?,
        positionMs: Long,
        queueTrackIds: List<String>,
        queueIndex: Int,
        shuffleEnabled: Boolean,
        repeatModeIndex: Int,
        savedAtMs: Long
    ) {
        _snapshot.value = XroySavedPlaybackSnapshot(
            lastTrackId = trackId,
            lastPositionMs = positionMs.coerceAtLeast(0L),
            queueTrackIds = queueTrackIds,
            queueIndex = queueIndex,
            shuffleEnabled = shuffleEnabled,
            repeatModeIndex = repeatModeIndex,
            savedAtMs = savedAtMs.coerceAtLeast(0L)
        )
    }

    fun updatePosition(positionMs: Long) {
        _snapshot.value = _snapshot.value.copy(
            lastPositionMs = positionMs.coerceAtLeast(0L)
        )
    }

    fun clearSnapshot() {
        _snapshot.value = XroySavedPlaybackSnapshot()
    }
}
