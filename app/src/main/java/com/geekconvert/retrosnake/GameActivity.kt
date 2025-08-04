package com.geekconvert.retrosnake

import android.media.MediaPlayer
import android.os.Bundle
import android.view.SurfaceHolder
import android.view.SurfaceView
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import com.geekconvert.retrosnake.AppConstants.gameEngine


class GameActivity: AppCompatActivity(), SurfaceHolder.Callback {

    var gameThread: GameThread? = null
    var surfaceHolder: SurfaceHolder? = null
    private var surfaceView: SurfaceView? = null
    var btn_click: MediaPlayer? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_game);

        btn_click = MediaPlayer.create(this, R.raw.btn_click);

        surfaceView = findViewById(R.id.surfaceView);
        surfaceView?.holder?.addCallback(this);
        surfaceView?.setFocusable(true);

        AppConstants.initialization(this);
    }


    fun changeSnakeDirection(view: View) {
        btn_click?.start()

        val movement = view.tag.toString()
        when (movement) {
            "top" -> if (gameEngine.movingPosition != "bottom") {
                gameEngine.movingPosition = "top"
            }

            "bottom" -> if (gameEngine.movingPosition != "top") {
                gameEngine.movingPosition = "bottom"
            }

            "left" -> if (gameEngine.movingPosition != "right") {
                gameEngine.movingPosition = "left"
            }

            "right" -> if (gameEngine.movingPosition != "left") {
                gameEngine.movingPosition = "right"
            }
        }
    }

    override fun surfaceCreated(p0: SurfaceHolder) {
        surfaceHolder = p0
        surfaceHolder?.let {
            gameThread = GameThread(it)
            if (gameThread?.isRunning == false){
                gameThread = GameThread(it);
                gameThread?.start();
            } else{
                gameThread?.start();
            }
        }
    }

    override fun surfaceChanged(p0: SurfaceHolder, p1: Int, p2: Int, p3: Int) {
        AppConstants.surfaceViewWidth = surfaceView?.width ?: 0
        AppConstants.surfaceViewHeight = surfaceView?.height ?: 0
    }

    override fun surfaceDestroyed(p0: SurfaceHolder) {
        gameThread?.isRunning = false
        var retry = true
        while (retry) {
            try {
                gameThread!!.join()
                retry = false
            } catch (e: InterruptedException) {
            }
        }
    }
}