package com.example.medicapp23

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class SplashActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Сразу переходим в главную Activity
        // Splash Screen уже отображается через тему
        startActivity(Intent(this, MainActivity::class.java))
        finish()
    }
}