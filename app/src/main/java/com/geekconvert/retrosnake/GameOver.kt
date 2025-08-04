package com.geekconvert.retrosnake

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity


class GameOver : AppCompatActivity() {

    var tvScore: TextView? = null
    var tvPersonalBest: TextView? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.game_over)

        val score = getIntent().getExtras()!!.getInt("score")
        val pref = getSharedPreferences("MyPref", 0)
        var scoreSP = pref.getInt("scoreSP", 0)
        val editor = pref.edit()
        if (score > scoreSP) {
            scoreSP = score
            editor.putInt("scoreSP", scoreSP)
            editor.apply()
        }
        tvScore = findViewById(R.id.tvPoints)
        tvPersonalBest = findViewById(R.id.tvPersonalBest)
        tvScore?.text = "" + score
        tvPersonalBest?.text = "" + scoreSP
    }

    fun restart(view: View?) {
        val intent = Intent(this@GameOver, MainActivity::class.java)
        startActivity(intent)
        finish()
    }

    fun exit(view: View?) {
        finish()
    }
}