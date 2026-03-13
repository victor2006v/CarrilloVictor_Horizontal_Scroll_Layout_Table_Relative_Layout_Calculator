package com.victor.carrillovictor_horizontal_scroll_tablelayout_relativelayout_calculadora

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.HorizontalScrollView
import android.widget.ToggleButton

class Exercise11Activity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ex11)

        setupHorizontalScrollView()
    }

    private fun setupHorizontalScrollView() {
        val horizontalScrollView = findViewById<HorizontalScrollView>(R.id.horizontal_scroll_view_buttons)
        val toggleScrollButton = findViewById<ToggleButton>(R.id.tb_scroll)

        toggleScrollButton.setOnCheckedChangeListener { _, isChecked -> //first parameter is not used and we use _
            horizontalScrollView.isHorizontalScrollBarEnabled = isChecked
        }
    }
}