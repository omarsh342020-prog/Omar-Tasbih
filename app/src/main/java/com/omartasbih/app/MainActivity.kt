package com.omartasbih.app

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {

    private val names = arrayOf(
        "سُبْحَانَ اللَّهِ",
        "الْحَمْدُ لِلَّهِ",
        "اللَّهُ أَكْبَرُ"
    )

    private val english = arrayOf(
        "Subhanallah",
        "Alhamdulillah",
        "Allahu Akbar"
    )

    private val counts = IntArray(3)
    private var selected = 0

    private lateinit var counter: TextView
    private lateinit var total: TextView
    private lateinit var dhikr: TextView

    private val gold = Color.rgb(230, 190, 90)
    private val green = Color.rgb(13, 65, 48)
    private val bg = Color.rgb(8, 19, 17)
    private val white = Color.WHITE

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val prefs = getSharedPreferences("omar_tasbih", MODE_PRIVATE)

        for (i in counts.indices) {
            counts[i] = prefs.getInt("count_$i", 0)
        }

        val scroll = ScrollView(this)
        scroll.setBackgroundColor(bg)

        val main = LinearLayout(this)
        main.orientation = LinearLayout.VERTICAL
        main.gravity = Gravity.CENTER
        main.setPadding(22, 35, 22, 30)

        scroll.addView(main)

        val title = TextView(this)
        title.text = "OMAR TASBIH"
        title.textSize = 29f
        title.setTextColor(gold)
        title.typeface = Typeface.DEFAULT_BOLD
        title.gravity = Gravity.CENTER
        main.addView(title)

        val subtitle = TextView(this)
        subtitle.text = "Dhikr • Peace • Blessings"
        subtitle.textSize = 13f
        subtitle.setTextColor(white)
        subtitle.gravity = Gravity.CENTER
        main.addView(subtitle)

        addSpace(main, 35)

        val card = LinearLayout(this)
        card.orientation = LinearLayout.VERTICAL
        card.gravity = Gravity.CENTER
        card.setPadding(20, 30, 20, 30)
        card.background = box(green, 28)

        main.addView(card, params(-1, -2))

        val label = TextView(this)
        label.text = "SELECTED DHIKR"
        label.textSize = 12f
        label.setTextColor(gold)
        label.gravity = Gravity.CENTER
        card.addView(label)

        dhikr = TextView(this)
        dhikr.text = names[selected]
        dhikr.textSize = 29f
        dhikr.setTextColor(white)
        dhikr.gravity = Gravity.CENTER
        dhikr.setPadding(5, 25, 5, 25)
        card.addView(dhikr)

        counter = TextView(this)
        counter.textSize = 65f
        counter.setTextColor(gold)
        counter.typeface = Typeface.DEFAULT_BOLD
        counter.gravity = Gravity.CENTER
        card.addView(counter)

        val tap = Button(this)
        tap.text = "📿  TAP TO COUNT"
        tap.textSize = 18f
        tap.isAllCaps = false
        tap.setTextColor(bg)
        tap.background = box(gold, 50)

        val tapParams = params(-1, 65)
        tapParams.topMargin = 25
        card.addView(tap, tapParams)

        addSpace(main, 25)

        val choose = TextView(this)
        choose.text = "CHOOSE YOUR DHIKR"
        choose.textSize = 15f
        choose.setTextColor(gold)
        choose.typeface = Typeface.DEFAULT_BOLD
        choose.gravity = Gravity.CENTER
        main.addView(choose)

        addSpace(main, 12)

        val row = LinearLayout(this)
        row.orientation = LinearLayout.HORIZONTAL
        main.addView(row)

        for (i in names.indices) {
            val b = Button(this)
            b.text = english[i]
            b.textSize = 10f
            b.isAllCaps = false
            b.setTextColor(white)
            b.background = box(green, 15)

            val p = LinearLayout.LayoutParams(
                0, 60, 1f
            )
            p.setMargins(3, 3, 3, 3)
            row.addView(b, p)

            b.setOnClickListener {
                selected = i
                update()
            }
        }

        addSpace(main, 25)

        total = TextView(this)
        total.textSize = 18f
        total.setTextColor(gold)
        total.gravity = Gravity.CENTER
        main.addView(total)

        addSpace(main, 15)

        val reset = Button(this)
        reset.text = "↻  RESET CURRENT COUNTER"
        reset.isAllCaps = false
        reset.setTextColor(white)
        reset.background = box(
            Color.rgb(90, 40, 35), 18
        )

        main.addView(reset, params(-1, 55))

        val footer = TextView(this)
        footer.text = "May Allah accept your Dhikr 🤍"
        footer.textSize = 13f
        footer.setTextColor(white)
        footer.gravity = Gravity.CENTER

        val fp = params(-1, 60)
        main.addView(footer, fp)

        tap.setOnClickListener {
            counts[selected]++
            save()
            update()
        }

        reset.setOnClickListener {
            counts[selected] = 0
            save()
            update()
        }

        update()
        setContentView(scroll)
    }

    private fun update() {
        dhikr.text = names[selected]
        counter.text = counts[selected].toString()

        val sum = counts.sum()
        total.text = "TOTAL DHIKR: $sum"
    }

    private fun save() {
        val prefs = getSharedPreferences(
            "omar_tasbih", MODE_PRIVATE
        )

        val editor = prefs.edit()

        for (i in counts.indices) {
            editor.putInt("count_$i", counts[i])
        }

        editor.apply()
    }

    private fun box(color: Int, radius: Int): GradientDrawable {
        return GradientDrawable().apply {
            setColor(color)
            cornerRadius = radius.toFloat()
        }
    }

    private fun addSpace(
        layout: LinearLayout,
        height: Int
    ) {
        val space = TextView(this)
        layout.addView(space, params(1, height))
    }

    private fun params(
        width: Int,
        height: Int
    ): LinearLayout.LayoutParams {
        return LinearLayout.LayoutParams(width, height)
    }
}
