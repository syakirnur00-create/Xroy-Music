package com.xroymusic.android.playback.stream

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.flow

enum class XroyAudioChunkStatus {
    IDLE,
    FETCHING,
    READY,
    RENEWING,
    ERROR
}

data class XroyAudioStreamChunk(
    val trackId: String,
    val sequenceIndex: Int,
    val byteSize: Int,
    val isFinalChunk: Boolean = false
)

data class XroyStreamSessionState(
    val trackId: String? = null,
    val status: XroyAudioChunkStatus = XroyAudioChunkStatus.IDLE,
    val bytesReceived: Long = 0L,
    val renewalCount: Int = 0,
    val lastError: String? = null
)

/**
 * Draf skrip aliran penstriman & pembaharuan strim untuk XROY MUSIC.
 * Kerangka logik draf di GitHub; belum disambungkan ke enjin main balik atau APK sebenar.
 */
class XroyAudioStreamScriptDraft {

    private val _sessionState = MutableStateFlow(XroyStreamSessionState())
    val sessionState: StateFlow<XroyStreamSessionState> = _sessionState.asStateFlow()

    fun startStreamSession(trackId: String): Flow<XroyAudioStreamChunk> = flow {
        _sessionState.value = XroyStreamSessionState(
            trackId = trackId,
            status = XroyAudioChunkStatus.FETCHING,
            bytesReceived = 0L,
            renewalCount = _sessionState.value.renewalCount,
            lastError = null
        )

        // Kerangka draf: gantikan blok ini dengan aliran chunk strim sebenar apabila berintegrasi
        val sampleChunk = XroyAudioStreamChunk(
            trackId = trackId,
            sequenceIndex = 0,
            byteSize = 0,
            isFinalChunk = true
        )
        emit(sampleChunk)

        _sessionState.value = _sessionState.value.copy(
            status = XroyAudioChunkStatus.READY
        )
    }

    fun renewActiveStream(trackId: String) {
        val current = _sessionState.value
        _sessionState.value = current.copy(
            trackId = trackId,
            status = XroyAudioChunkStatus.RENEWING,
            renewalCount = current.renewalCount + 1,
            lastError = null
        )
    }

    fun markStreamError(trackId: String, reason: String) {
        _sessionState.value = _sessionState.value.copy(
            trackId = trackId,
            status = XroyAudioChunkStatus.ERROR,
            lastError = reason
        )
    }

    fun resetSession() {
        _sessionState.value = XroyStreamSessionState()
    }
}
