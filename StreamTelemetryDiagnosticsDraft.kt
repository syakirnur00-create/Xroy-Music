package com.xroymusic.android.playback.stream

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

enum class XroyStreamLogLevel {
    INFO,
    WARN,
    ERROR
}

data class XroyStreamLogEntry(
    val timestampMs: Long,
    val level: XroyStreamLogLevel,
    val trackId: String?,
    val message: String
)

data class XroyStreamDiagnosticsState(
    val positionMs: Long = 0L,
    val outputRouteLabel: String = "DEFAULT_OUTPUT",
    val stallEventsCount: Int = 0,
    val recentLogs: List<XroyStreamLogEntry> = emptyList()
)

/**
 * Draf diagnostik posisi main balik, laluan output, dan log peristiwa strim untuk XROY MUSIC.
 * Kerangka logik draf di GitHub; belum disambungkan ke enjin main balik atau APK sebenar.
 */
class XroyStreamTelemetryDiagnosticsDraft(
    private val maxLogEntries: Int = 50
) {

    private val _state = MutableStateFlow(XroyStreamDiagnosticsState())
    val state: StateFlow<XroyStreamDiagnosticsState> = _state.asStateFlow()

    fun updatePositionAndRoute(positionMs: Long, outputRouteLabel: String) {
        _state.value = _state.value.copy(
            positionMs = positionMs.coerceAtLeast(0L),
            outputRouteLabel = outputRouteLabel.ifBlank { "DEFAULT_OUTPUT" }
        )
    }

    fun recordStallEvent(trackId: String?, timestampMs: Long, detail: String) {
        val current = _state.value
        appendLog(
            entry = XroyStreamLogEntry(
                timestampMs = timestampMs,
                level = XroyStreamLogLevel.WARN,
                trackId = trackId,
                message = "Stall detected: $detail"
            ),
            extraStall = 1
        )
        _state.value = _state.value.copy(
            stallEventsCount = current.stallEventsCount + 1
        )
    }

    fun appendLog(entry: XroyStreamLogEntry, extraStall: Int = 0) {
        val current = _state.value
        val updatedLogs = (current.recentLogs + entry).takeLast(maxLogEntries.coerceAtLeast(1))
        _state.value = current.copy(
            stallEventsCount = current.stallEventsCount + extraStall,
            recentLogs = updatedLogs
        )
    }

    fun clearDiagnostics() {
        _state.value = XroyStreamDiagnosticsState()
    }
}
