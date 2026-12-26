package com.xroymusic.android.playback

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

data class XroyQueuePlaybackState(
    val queueUris: List<String> = emptyList(),
    val currentIndex: Int = -1,
    val isPlaying: Boolean = false,
    val currentUri: String? = null
)

/**
 * Draf penghubung senarai lagu/URI dengan XroyAudioPlayer untuk XROY MUSIC.
 * Memerlukan URI audio yang sah dan integrasi dalam binaan APK untuk memainkan bunyi.
 */
class XroyStreamQueuePlayerBridgeDraft(
    private val audioPlayer: XroyAudioPlayer
) {

    private val _state = MutableStateFlow(XroyQueuePlaybackState())
    val state: StateFlow<XroyQueuePlaybackState> = _state.asStateFlow()

    fun loadQueueAndPlay(uris: List<String>, startIndex: Int = 0) {
        if (uris.isEmpty()) {
            stopAndClear()
            return
        }
        val safeIndex = startIndex.coerceIn(0, uris.lastIndex)
        val targetUri = uris[safeIndex]
        audioPlayer.playUri(targetUri)
        _state.value = XroyQueuePlaybackState(
            queueUris = uris,
            currentIndex = safeIndex,
            isPlaying = true,
            currentUri = targetUri
        )
    }

    fun playNext() {
        val current = _state.value
        if (current.queueUris.isEmpty()) return
        val nextIndex = current.currentIndex + 1
        if (nextIndex <= current.queueUris.lastIndex) {
            val nextUri = current.queueUris[nextIndex]
            audioPlayer.playUri(nextUri)
            _state.value = current.copy(
                currentIndex = nextIndex,
                isPlaying = true,
                currentUri = nextUri
            )
        }
    }

    fun playPrevious() {
        val current = _state.value
        if (current.queueUris.isEmpty()) return
        val prevIndex = (current.currentIndex - 1).coerceAtLeast(0)
        val prevUri = current.queueUris[prevIndex]
        audioPlayer.playUri(prevUri)
        _state.value = current.copy(
            currentIndex = prevIndex,
            isPlaying = true,
            currentUri = prevUri
        )
    }

    fun togglePlayPause() {
        val current = _state.value
        if (current.currentUri == null) return
        if (current.isPlaying) {
            audioPlayer.pause()
            _state.value = current.copy(isPlaying = false)
        } else {
            audioPlayer.resume()
            _state.value = current.copy(isPlaying = true)
        }
    }

    fun stopAndClear() {
        audioPlayer.pause()
        _state.value = XroyQueuePlaybackState()
    }
}
