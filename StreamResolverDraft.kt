package com.xroymusic.android.playback.stream

enum class XroyStreamQuality {
    AUTO,
    LOW,
    NORMAL,
    HIGH
}

enum class XroyStreamErrorReason {
    NETWORK,
    UNAVAILABLE,
    NO_PLAYABLE_STREAM,
    UNKNOWN
}

data class XroyStreamRequest(
    val trackId: String,
    val quality: XroyStreamQuality = XroyStreamQuality.AUTO,
    val forceRefresh: Boolean = false
)

data class XroyResolvedStream(
    val trackId: String,
    val streamUrl: String?,
    val bitrateKbps: Int? = null,
    val isSabrStream: Boolean = false,
    val errorReason: XroyStreamErrorReason? = null
)

/**
 * Draf skrip resolver strim audio untuk XROY MUSIC.
 * Rujukan struktur asal daripada Metrolist (GPL-3.0):
 * StreamResolver.kt, StreamResolveException.kt, SabrPlaybackStreams.kt & TokenlessStreamRenewal.kt.
 */
interface XroyStreamResolverDraft {
    suspend fun resolveStream(request: XroyStreamRequest): XroyResolvedStream
    suspend fun refreshStream(trackId: String, quality: XroyStreamQuality = XroyStreamQuality.AUTO): XroyResolvedStream
    suspend fun clearFailureState(trackId: String)
}

class PlaceholderXroyStreamResolver : XroyStreamResolverDraft {
    override suspend fun resolveStream(request: XroyStreamRequest): XroyResolvedStream {
        return XroyResolvedStream(
            trackId = request.trackId,
            streamUrl = null,
            bitrateKbps = null,
            isSabrStream = false,
            errorReason = XroyStreamErrorReason.NO_PLAYABLE_STREAM
        )
    }

    override suspend fun refreshStream(
        trackId: String,
        quality: XroyStreamQuality
    ): XroyResolvedStream = resolveStream(
        XroyStreamRequest(
            trackId = trackId,
            quality = quality,
            forceRefresh = true
        )
    )

    override suspend fun clearFailureState(trackId: String) {
        // Draf kosong untuk fasa perancangan di GitHub
    }
}
