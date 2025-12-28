package com.example.mediaplayer

import android.media.MediaPlayer
import android.os.Bundle
import android.widget.ImageView
import android.widget.SeekBar
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import java.util.logging.Handler

class MainActivity : AppCompatActivity() {
    lateinit var mediaPlayer: MediaPlayer
    var totalTime : Int = 0
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        mediaPlayer =MediaPlayer.create(this, R.raw.brxken)
        mediaPlayer.setVolume(1f,1f)
        totalTime = mediaPlayer.duration

        val imagePlay = findViewById<ImageView>(R.id.play)
        val imagePause = findViewById<ImageView>(R.id.pause)
        val imageStop = findViewById<ImageView>(R.id.stop)
        val imageSeekbar = findViewById<SeekBar>(R.id.seekBar)

        imagePlay.setOnClickListener {
            mediaPlayer.start()
        }
        imagePause.setOnClickListener {
            mediaPlayer.pause()
        }
        imageStop.setOnClickListener {
            mediaPlayer.stop()
            mediaPlayer.reset()
            mediaPlayer.release()
        }

        // when user change the time stamp, reflect that change
        imageSeekbar.max = totalTime
        imageSeekbar.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener{
            override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
               if (fromUser){
                   mediaPlayer.seekTo(progress)
               }
            }

            override fun onStartTrackingTouch(seekBar: SeekBar?) {
                mediaPlayer.pause()
            }

            override fun onStopTrackingTouch(seekBar: SeekBar?) {
                mediaPlayer.start()
            }

        })

        val handler = android.os.Handler()
        handler.postDelayed(object: Runnable{
            override fun run() {
                try {
                    imageSeekbar.progress = mediaPlayer.currentPosition
                    handler.postDelayed(this,1000)
                }catch (exception : Exception){
                    imageSeekbar.progress = 0
                }
            }
        },0)
    }
}