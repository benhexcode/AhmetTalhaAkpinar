// Made with claudOct by 1982/Hexcode
package com.example.ahmettalhaakpinar

import android.app.Application
import android.media.MediaPlayer
import androidx.lifecycle.AndroidViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class HornViewModel(application: Application) : AndroidViewModel(application) {
    private var player: MediaPlayer? = null
    private val _isPlaying = MutableStateFlow(false)
    val isPlaying = _isPlaying.asStateFlow()

    fun play() {
        if (player != null) return
        player = MediaPlayer.create(getApplication(), R.raw.korna)?.apply {
            isLooping = true
            start()
        }
        _isPlaying.value = player != null
    }

    fun stop() {
        player?.release()
        player = null
        _isPlaying.value = false
    }

    override fun onCleared() = stop()
}
