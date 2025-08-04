package com.geekconvert.retrosnake

import android.app.Activity
import android.content.Intent
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.PorterDuff
import android.media.MediaPlayer
import java.util.Random


class GameEngine {

    var snakePointsList: ArrayList<Snake> = ArrayList<Snake>()

    var movingPosition: String = "right"
    var score: Int = 0
    var appleX = 0
    var appleY: Int = 0
    var snakePaint: Paint
    var applePaint: Paint
    var scorePaint: Paint

    var random: Random = Random()
    val TEXT_SIZE: Int = 100
    var gameState: Int = 0
    var points: MediaPlayer

    init {
        snakePaint = createPaintObject(AppConstants.snakeColor)
        applePaint = createPaintObject(AppConstants.appleColor)

        scorePaint = Paint().apply {
            color = Color.WHITE
            textSize = TEXT_SIZE.toFloat()
            textAlign = Paint.Align.LEFT
        }

        points = MediaPlayer.create(AppConstants.gameActivityContext, R.raw.points)

        init()
    }

    fun init() {
        gameState = 1
        snakePointsList.clear()
        score = 0

        var snakeStartX = AppConstants.pointSize * AppConstants.defaultTailPoints

        for (i in 0..<AppConstants.defaultTailPoints) {
            val snake = Snake(snakeStartX, AppConstants.pointSize)
            snakePointsList.add(snake)
            snakeStartX = snakeStartX - (AppConstants.pointSize * 2)
        }
    }

    private fun createPaintObject(color: Int): Paint {
        val paint = Paint()
        paint.color = color
        paint.style = Paint.Style.FILL
        paint.isAntiAlias = true
        return paint
    }

    fun moveGrowAndDrawSnake(canvas: Canvas){
        if(gameState == 1){
            var headX = snakePointsList[0].snakeX
            var headY = snakePointsList[0].snakeY

            if(headX == appleX && headY == appleY){
                growSnake();
                generateNewApple();
            }

            when(movingPosition){
                "right" -> {
                    snakePointsList[0].snakeX = headX + (AppConstants.pointSize * 2);
                    snakePointsList[0].snakeY = headY;
                    if (snakePointsList[0].snakeX > AppConstants.surfaceViewWidth - AppConstants.pointSize){
                        snakePointsList[0].snakeX = (AppConstants.pointSize);
                    }
                }
                "left" -> {
                    snakePointsList[0].snakeX = headX - (AppConstants.pointSize * 2)
                    snakePointsList[0].snakeY = headY
                    if (snakePointsList.get(0).snakeX < -AppConstants.pointSize) {
                        val surfaceWidth = AppConstants.surfaceViewWidth - (AppConstants.pointSize * 2)
                        var validX = surfaceWidth / AppConstants.pointSize
                        if (validX % 2 != 0) {
                            validX++
                        }
                        val newHeadX = validX * AppConstants.pointSize + AppConstants.pointSize
                        snakePointsList.get(0).snakeX = newHeadX
                    }
                }
                "top" -> {
                    snakePointsList[0].snakeX = headX
                    snakePointsList[0].snakeY = headY - AppConstants.pointSize * 2
                    if (snakePointsList[0].snakeY < 0) {
                        val surfaceHeight = AppConstants.surfaceViewHeight - (AppConstants.pointSize * 2)
                        var validY = surfaceHeight / AppConstants.pointSize
                        if (validY % 2 != 0) {
                            validY++
                        }
                        val newHeadY = validY * AppConstants.pointSize + AppConstants.pointSize
                        snakePointsList[0].snakeY = newHeadY
                    }
                }
                "bottom" -> {
                    snakePointsList[0].snakeX = (headX);
                    snakePointsList[0].snakeY = (headY + AppConstants.pointSize * 2);
                    if (snakePointsList[0].snakeY > AppConstants.surfaceViewHeight - AppConstants.pointSize){
                        snakePointsList[0].snakeY = (AppConstants.pointSize);
                    }
                }
            }

            if (checkGameOver(headX, headY)) {
                gameState = 2
                val context = AppConstants.gameActivityContext
                val intent = Intent(context, GameOver::class.java)
                intent.putExtra("score", score)
                context.startActivity(intent)
                (context as Activity).finish()
            } else{
                canvas.drawColor(Color.BLACK, PorterDuff.Mode.CLEAR);
                canvas.drawRect((snakePointsList.get(0).snakeX - AppConstants.pointSize).toFloat(), (snakePointsList.get(0).snakeY - AppConstants.pointSize).toFloat(),
                    (snakePointsList.get(0).snakeX + AppConstants.pointSize).toFloat(), (snakePointsList.get(0).snakeY + AppConstants.pointSize).toFloat(), snakePaint);
                canvas.drawRect((appleX - AppConstants.pointSize).toFloat(), (appleY - AppConstants.pointSize).toFloat(), (appleX + AppConstants.pointSize).toFloat(),
                    (appleY + AppConstants.pointSize).toFloat(), applePaint);

                for (i in 1 until snakePointsList.size) {
                    val tempX = snakePointsList[i].snakeX
                    val tempY = snakePointsList[i].snakeY

                    snakePointsList[i].snakeX = headX
                    snakePointsList[i].snakeY = headY

                    canvas.drawRect(
                        snakePointsList[i].snakeX - AppConstants.pointSize.toFloat(),
                        snakePointsList[i].snakeY - AppConstants.pointSize.toFloat(),
                        snakePointsList[i].snakeX + AppConstants.pointSize.toFloat(),
                        snakePointsList[i].snakeY + AppConstants.pointSize.toFloat(),
                        snakePaint
                    )

                    headX = tempX
                    headY = tempY
                }

            }
        }
    }

    fun generateNewApple(){
        val surfaceWidth = AppConstants.surfaceViewWidth - (AppConstants.pointSize * 2)
        val surfaceHeight = AppConstants.surfaceViewHeight - (AppConstants.pointSize * 2)

        var valid = true

        while (valid) {
            valid = false
            var randomX = random.nextInt(surfaceWidth / AppConstants.pointSize)
            var randomY = random.nextInt(surfaceHeight / AppConstants.pointSize)

            if (randomX % 2 != 0) {
                randomX++
            }

            if (randomY % 2 != 0) {
                randomY++
            }

            appleX = randomX * AppConstants.pointSize + AppConstants.pointSize
            appleY = randomY * AppConstants.pointSize + AppConstants.pointSize

            for (i in snakePointsList.indices) {
                if (appleX == snakePointsList[i].snakeX && appleY == snakePointsList[i].snakeY) {
                    valid = true
                    break
                }
            }
        }
    }

    fun growSnake(){
        points.start()
        val snakePoint = Snake(0, 0)
        snakePointsList.add(snakePoint)
        score++
    }

    fun checkGameOver(headX: Int, headY: Int): Boolean{
        var gameOver = false
        for (i in 1..<snakePointsList.size) {
            if (headX == snakePointsList[i].snakeX && headY == snakePointsList[i].snakeY) {
                gameOver = true
                break
            }
        }
        return gameOver
    }
}