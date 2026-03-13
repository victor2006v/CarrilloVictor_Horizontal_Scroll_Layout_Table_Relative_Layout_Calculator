package com.victor.carrillovictor_horizontal_scroll_tablelayout_relativelayout_calculadora

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        setupNavigation()
    }

    private fun setupNavigation() {
        findViewById<Button>(R.id.btn_ex11).setOnClickListener {
            navigateTo(Exercise11Activity::class.java)
        }

        findViewById<Button>(R.id.btn_ex12).setOnClickListener {
            navigateTo(Exercise12Activity::class.java)
        }

        findViewById<Button>(R.id.btn_ex13).setOnClickListener {
            navigateTo(Exercise13Activity::class.java)
        }

        findViewById<Button>(R.id.btn_ex14).setOnClickListener {
            navigateTo(Exercise14Activity::class.java)
        }
    }

    private fun <T> navigateTo(activityClass: Class<T>) {
        val intent = Intent(this, activityClass)
        startActivity(intent)
    }
}