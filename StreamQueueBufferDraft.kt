package com.xroymusic.android.playback.stream

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

enum class XroyBufferState {
    EMPTY,
    BUFFERING,
    READY_TO_PLAY,
    LOW_WATERMARK
}

data class XroyStreamQueueItem(
    val trackId: String,
    val title: String,
    val artist: String,
    val isPreloaded: Boolean = false
)

data class XroyStreamQueueBufferState(
    val items: List<XroyStreamQueueItem> = emptyList(),
    val activeIndex: Int = -1,
    val bufferState: XroyBufferState = XroyBufferState.EMPTY,
    val bufferedBytes: Long = 0L,
    val targetBufferBytes: Long = 4L * 1024L * 1024L
)

/**
 * Draf pengurusan giliran strim dan keadaan buffer untuk XROY MUSIC.
 * Kerangka logik draf di GitHub; belum disambungkan ke enjin main balik atau APK sebenar.
 */
class XroyStreamQueueBufferDraft {

    private val _state = MutableStateFlow(XroyStreamQueueBufferState())
    val state: StateFlow<XroyStreamQueueBufferState> = _state.asStateFlow()

    fun loadQueue(items: List<XroyStreamQueueItem>, startIndex: Int = 0) {
        if (items.isEmpty() || startIndex !in items.indices) {
            _state.value = XroyStreamQueueBufferState()
            return
        }
        _state.value = _state.value.copy(
            items = items,
            activeIndex = startIndex,
            bufferState = XroyBufferState.BUFFERING,
            bufferedBytes = 0L
        )
    }

    fun updateBufferedBytes(bytes: Long) {
        val current = _state.value
        val safeBytes = bytes.coerceAtLeast(0L)
        val nextBufferState = when {
            safeBytes == 0L -> XroyBufferState.EMPTY
            safeBytes < current.targetBufferBytes / 4L -> XroyBufferState.LOW_WATERMARK
            safeBytes >= current.targetBufferBytes -> XroyBufferState.READY_TO_PLAY
            else -> XroyBufferState.BUFFERING
        }
        _state.value = current.copy(
            bufferedBytes = safeBytes,
            bufferState = nextBufferState
        )
    }

    fun markTrackPreloaded(trackId: String, preloaded: Boolean = true) {
        val updated = _state.value.items.map { item ->
            if (item.trackId == trackId) item.copy(isPreloaded = preloaded) else item
        }
        _state.value = _state.value.copy(items = updated)
    }

    fun advanceToNext(): Boolean {
        val current = _state.value
        val nextIdx = current.activeIndex + 1
        if (nextIdx !in current.items.indices) return false
        _state.value = current.copy(
            activeIndex = nextIdx,
            bufferState = XroyBufferState.BUFFERING,
            bufferedBytes = 0L
        )
        return true
    }
}
