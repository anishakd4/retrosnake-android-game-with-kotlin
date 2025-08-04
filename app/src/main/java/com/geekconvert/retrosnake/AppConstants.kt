package com.geekconvert.retrosnake

import android.content.Context
import android.graphics.Color
import android.util.DisplayMetrics
import android.view.WindowManager


object AppConstants {

    lateinit var gameEngine: GameEngine

    var SCREEN_WIDTH: Int = 0
    var SCREEN_HEIGHT: Int = 0

    var surfaceViewWidth: Int = 0
    var surfaceViewHeight: Int = 0

    lateinit var gameActivityContext: Context

    var pointSize: Int = 0
    var defaultTailPoints: Int = 0
    var snakeColor: Int = Color.WHITE
    var appleColor: Int = 0

    fun initialization(context: Context) {
        setScreenSize(context)
        gameActivityContext = context
        setGameConstants()
        gameEngine = GameEngine()
    }

    fun setGameConstants() {
        pointSize = 24;
        defaultTailPoints = 3;
        snakeColor = Color.WHITE;
        appleColor = Color.RED;
    }

    fun setScreenSize(context: Context) {
        val wm = context.getSystemService(Context.WINDOW_SERVICE) as WindowManager
        val display = wm.getDefaultDisplay()
        val metrics = DisplayMetrics()
        display.getMetrics(metrics)
        val width = metrics.widthPixels
        val height = metrics.heightPixels
        SCREEN_WIDTH = width
        SCREEN_HEIGHT = height
    }

}