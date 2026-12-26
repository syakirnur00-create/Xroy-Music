package com.xroymusic.android.playback.cache

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

enum class XroyDownloadStatus {
    NOT_DOWNLOADED,
    QUEUED,
    DOWNLOADING,
    DOWNLOADED,
    FAILED
}

data class XroyCachedTrackInfo(
    val trackId: String,
    val isCachedStream: Boolean = false,
    val downloadStatus: XroyDownloadStatus = XroyDownloadStatus.NOT_DOWNLOADED,
    val progressPercent: Int = 0,
    val localPath: String? = null
)

/**
 * Draf pengurusan cache penstriman dan status muat turun lagu untuk XROY MUSIC.
 * Rujukan seni bina asal: AudioCacheManager.kt & SongDownloadManager.kt (Metrolist, GPL-3.0).
 */
class XroyAudioCacheDraft {

    private val _tracksCache = MutableStateFlow>(emptyMap())
    val tracksCache: StateFlow> = _tracksCache.asStateFlow()

    fun markStreamCached(trackId: String, cached: Boolean) {
        val currentMap = _tracksCache.value.toMutableMap()
        val existing = currentMap[trackId] ?: XroyCachedTrackInfo(trackId = trackId)
        currentMap[trackId] = existing.copy(isCachedStream = cached)
        _tracksCache.value = currentMap
    }

    fun queueDownload(trackId: String) {
        val currentMap = _tracksCache.value.toMutableMap()
        val existing = currentMap[trackId] ?: XroyCachedTrackInfo(trackId = trackId)
        currentMap[trackId] = existing.copy(
            downloadStatus = XroyDownloadStatus.QUEUED,
            progressPercent = 0
        )
        _tracksCache.value = currentMap
    }

    fun updateDownloadProgress(trackId: String, progress: Int) {
        val clamped = progress.coerceIn(0, 100)
        val currentMap = _tracksCache.value.toMutableMap()
        val existing = currentMap[trackId] ?: XroyCachedTrackInfo(trackId = trackId)
        currentMap[trackId] = existing.copy(
            downloadStatus = if (clamped >= 100) XroyDownloadStatus.DOWNLOADED else XroyDownloadStatus.DOWNLOADING,
            progressPercent = clamped
        )
        _tracksCache.value = currentMap
    }

    fun removeDownload(trackId: String) {
        val currentMap = _tracksCache.value.toMutableMap()
        val existing = currentMap[trackId] ?: return
        currentMap[trackId] = existing.copy(
            downloadStatus = XroyDownloadStatus.NOT_DOWNLOADED,
            progressPercent = 0,
            localPath = null
        )
        _tracksCache.value = currentMap
    }
}
