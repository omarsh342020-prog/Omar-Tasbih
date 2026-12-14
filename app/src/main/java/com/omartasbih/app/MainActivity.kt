package com.omartasbih.app

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.*
import android.content.Context

class MainActivity : Activity() {

    private var count = 0
    private lateinit var counter: TextView
    private lateinit var dhikr: TextView

    private val names = arrayOf(
        "سُبْحَانَ اللَّهِ",
        "الْحَمْدُ لِلَّهِ",
        "اللَّهُ أَكْبَرُ"
    )

    private var selected = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val prefs = getSharedPreferences("tasbih", Context.MODE_PRIVATE)
        count = prefs.getInt("count", 0)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.gravity = Gravity.CENTER
        layout.setPadding(25, 30, 25, 30)
        layout.setBackgroundColor(Color.rgb(16, 20, 25))

        val title = TextView(this)
        title.text = "OMAR TASBIH 📿"
        title.textSize = 28f
        title.setTextColor(Color.rgb(225, 183, 92))
        title.gravity = Gravity.CENTER
        layout.addView(title)

        dhikr = TextView(this)
        dhikr.text = names[selected]
        dhikr.textSize = 30f
        dhikr.setTextColor(Color.WHITE)
        dhikr.gravity = Gravity.CENTER
        dhikr.setPadding(10, 50, 10, 30)
        layout.addView(dhikr)

        counter = TextView(this)
        counter.text = count.toString()
        counter.textSize = 65f
        counter.setTextColor(Color.rgb(225, 183, 92))
        counter.gravity = Gravity.CENTER
        layout.addView(counter)

        val button = Button(this)
        button.text = "TAP TO COUNT"
        button.textSize = 20f
        layout.addView(button)

        button.setOnClickListener {
            count++
            updateCounter()
        }

        for (i in names.indices) {
            val b = Button(this)
            b.text = names[i]
            layout.addView(b)

            b.setOnClickListener {
                selected = i
                dhikr.text = names[i]
                count = 0
                updateCounter()
            }
        }

        val reset = Button(this)
        reset.text = "RESET"
        layout.addView(reset)

        reset.setOnClickListener {
            count = 0
            updateCounter()
        }

        setContentView(layout)
    }

    private fun updateCounter() {
        counter.text = count.toString()
        getSharedPreferences("tasbih", Context.MODE_PRIVATE)
            .edit().putInt("count", count).apply()
    }
}
