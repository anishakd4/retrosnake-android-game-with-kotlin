package com.geekconvert.retrosnake

import android.os.SystemClock
import android.util.Log
import android.view.SurfaceHolder
import com.geekconvert.retrosnake.AppConstants.gameEngine


class GameThread(private val surfaceHolder: SurfaceHolder): Thread() {

    var isRunning = true
    private var startTime: Long = 0
    private var loopTime: Long = 0
    private val DELAY: Long = 200
    private var startGame = false

    override fun run() {
        while (isRunning){
            startTime = SystemClock.uptimeMillis()
            val canvas = surfaceHolder.lockCanvas(null)
            if (canvas != null) {
                synchronized(surfaceHolder) {
                    if (!startGame) {
                        gameEngine.generateNewApple()
                        startGame = true
                    }
                    gameEngine.moveGrowAndDrawSnake(canvas)
                    surfaceHolder.unlockCanvasAndPost(canvas)
                }
            }
            loopTime = SystemClock.uptimeMillis() - startTime
            if (loopTime < DELAY) {
                try {
                    sleep(DELAY - loopTime)
                } catch (e: InterruptedException) {
                    Log.e("Interrupted", "Interrupted while sleeping")
                }
            }
        }
    }
}