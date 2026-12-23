package com.crowbuilt.app

import android.app.Activity
import android.graphics.Color
import android.os.Bundle
import android.view.Gravity
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val prefs = getSharedPreferences("crowbuilt", MODE_PRIVATE)
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(Color.rgb(11, 5, 7)); setPadding(40, 56, 40, 40)
        }
        root.addView(TextView(this).apply {
            text = "تطبيق الغراب"; textSize = 28f; setTextColor(Color.rgb(224, 27, 60))
            gravity = Gravity.CENTER
        })
        root.addView(TextView(this).apply {
            text = "انشئ تطبيق خرائط احترافي بمستودع آخر"
            textSize = 16f; setTextColor(Color.LTGRAY); gravity = Gravity.CENTER
            setPadding(0, 24, 0, 24)
        })
        val input = EditText(this).apply {
            hint = "اكتب هنا…"; setTextColor(Color.WHITE); setHintTextColor(Color.GRAY)
            setText(prefs.getString("note", ""))
        }
        root.addView(input)
        val status = TextView(this).apply {
            textSize = 15f; setTextColor(Color.rgb(155, 231, 196)); gravity = Gravity.CENTER
        }
        root.addView(Button(this).apply {
            text = "حفظ"; textSize = 18f
            setOnClickListener {
                prefs.edit().putString("note", input.text.toString()).apply()
                status.text = "انحفظ ✓"
            }
        })
        root.addView(status)
        setContentView(root)
    }
}
