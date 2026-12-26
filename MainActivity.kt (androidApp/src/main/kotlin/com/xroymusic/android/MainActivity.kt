package com.xroymusic.android

import android.os.Bundle
import androidx.activity.ComponentActivity
import com.xroymusic.android.playback.XroyAudioPlayer
import com.xroymusic.android.playback.XroyStreamQueuePlayerBridgeDraft

class MainActivity : ComponentActivity() {

    private lateinit var audioPlayer: XroyAudioPlayer
    private lateinit var queueBridge: XroyStreamQueuePlayerBridgeDraft

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        audioPlayer = XroyAudioPlayer(applicationContext)
        queueBridge = XroyStreamQueuePlayerBridgeDraft(audioPlayer)
    }

    override fun onDestroy() {
        queueBridge.stopAndClear()
        audioPlayer.release()
        super.onDestroy()
    }
}
