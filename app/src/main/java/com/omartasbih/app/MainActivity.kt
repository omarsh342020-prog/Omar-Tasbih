package com.omartasbih.app

import android.app.Activity
import android.os.Bundle
import android.os.Build
import android.os.Vibrator
import android.os.VibrationEffect
import android.content.Context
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
    private lateinit var vibrator: Vibrator

    private val gold = Color.rgb(230, 190, 90)
    private val green = Color.rgb(13, 65, 48)
    private val bg = Color.rgb(8, 19, 17)
    private val white = Color.WHITE

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        vibrator = getSystemService(
            Context.VIBRATOR_SERVICE
        ) as Vibrator

        val prefs = getSharedPreferences(
            "omar_tasbih", MODE_PRIVATE
        )

        for (i in counts.indices) {
            counts[i] = prefs.getInt("count_$i", 0)
        }

        val scroll = ScrollView(this)
        scroll.setBackgroundColor(bg)
        scroll.fillViewport = true

        val main = LinearLayout(this)
        main.orientation = LinearLayout.VERTICAL
        main.gravity = Gravity.CENTER
        main.setPadding(20, 30, 20, 30)

        scroll.addView(main)

        // APP TITLE

        val title = TextView(this)
        title.text = "OMAR TASBIH"
        title.textSize = 30f
        title.setTextColor(gold)
        title.typeface = Typeface.DEFAULT_BOLD
        title.gravity = Gravity.CENTER

        main.addView(title)

        val subtitle = TextView(this)
        subtitle.text = "Dhikr • Peace • Blessings"
        subtitle.textSize = 14f
        subtitle.setTextColor(white)
        subtitle.gravity = Gravity.CENTER

        main.addView(subtitle)

        addSpace(main, 30)

        // MAIN CARD

        val card = LinearLayout(this)
        card.orientation = LinearLayout.VERTICAL
        card.gravity = Gravity.CENTER
        card.setPadding(18, 25, 18, 25)
        card.background = box(green, 28)

        main.addView(card, params(-1, -2))

        val label = TextView(this)
        label.text = "SELECTED DHIKR"
        label.textSize = 13f
        label.setTextColor(gold)
        label.gravity = Gravity.CENTER

        card.addView(label)

        // ARABIC DHIKR

        dhikr = TextView(this)
        dhikr.text = names[selected]
        dhikr.textSize = 29f
        dhikr.setTextColor(white)
        dhikr.gravity = Gravity.CENTER
        dhikr.setPadding(5, 25, 5, 25)

        card.addView(dhikr)

        // COUNTER

        counter = TextView(this)
        counter.textSize = 72f
        counter.setTextColor(gold)
        counter.typeface = Typeface.DEFAULT_BOLD
        counter.gravity = Gravity.CENTER

        card.addView(counter)

        addSpace(card, 15)

        // COUNT BUTTON

        val tap = Button(this)
        tap.text = "📿  TAP TO COUNT"
        tap.textSize = 16f
        tap.isAllCaps = false
        tap.gravity = Gravity.CENTER
        tap.setTextColor(bg)
        tap.background = box(gold, 50)
        tap.minHeight = 0
        tap.minimumHeight = 0
        tap.setPadding(12, 12, 12, 12)

        card.addView(tap, params(-1, 68))

        addSpace(main, 25)

        // CHOOSE DHIKR

        val choose = TextView(this)
        choose.text = "CHOOSE YOUR DHIKR"
        choose.textSize = 17f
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
            b.gravity = Gravity.CENTER
            b.setTextColor(white)
            b.background = box(green, 15)
            b.minHeight = 0
            b.minimumHeight = 0
            b.setPadding(3, 8, 3, 8)

            val p = LinearLayout.LayoutParams(
                0, 65, 1f
            )

            p.setMargins(3, 3, 3, 3)
            row.addView(b, p)

            b.setOnClickListener {
                selected = i
                update()
            }
        }

        addSpace(main, 25)

        // TOTAL COUNTER

        total = TextView(this)
        total.textSize = 23f
        total.setTextColor(gold)
        total.gravity = Gravity.CENTER

        main.addView(total)

        addSpace(main, 20)

        // RESET BUTTON

        val reset = Button(this)
        reset.text = "↻  RESET CURRENT COUNTER"
        reset.textSize = 15f
        reset.isAllCaps = false
        reset.gravity = Gravity.CENTER
        reset.setTextColor(white)
        reset.background = box(
            Color.rgb(100, 43, 37), 18
        )

        reset.minHeight = 0
        reset.minimumHeight = 0
        reset.setPadding(10, 10, 10, 10)

        main.addView(reset, params(-1, 65))

        addSpace(main, 10)

        // FOOTER

        val footer = TextView(this)
        footer.text = "May Allah accept your Dhikr 🤍"
        footer.textSize = 15f
        footer.setTextColor(white)
        footer.gravity = Gravity.CENTER

        main.addView(footer, params(-1, 55))

        // COUNT ACTION

        tap.setOnClickListener {

            counts[selected]++

            if (counts[selected] % 99 == 0) {
                vibrateMilestone()
            } else {
                vibrateTap()
            }

            save()
            update()
        }

        // RESET ACTION

        reset.setOnClickListener {

            counts[selected] = 0

            save()
            update()
        }

        update()

        setContentView(scroll)
    }

    // UPDATE DISPLAY

    private fun update() {

        dhikr.text = names[selected]

        counter.text = counts[selected].toString()

        total.text = "TOTAL DHIKR: ${counts.sum()}"
    }

    // SAVE COUNTS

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

    // NORMAL VIBRATION

    private fun vibrateTap() {

        if (!vibrator.hasVibrator()) return

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {

            vibrator.vibrate(
                VibrationEffect.createOneShot(
                    35,
                    VibrationEffect.DEFAULT_AMPLITUDE
                )
            )

        } else {

            @Suppress("DEPRECATION")
            vibrator.vibrate(35)
        }
    }

    // SPECIAL VIBRATION AT 99

    private fun vibrateMilestone() {

        if (!vibrator.hasVibrator()) return

        val timings = longArrayOf(
            0, 100, 80, 180
        )

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {

            val amplitudes = intArrayOf(
                0, 180, 0, 255
            )

            vibrator.vibrate(
                VibrationEffect.createWaveform(
                    timings,
                    amplitudes,
                    -1
                )
            )

        } else {

            @Suppress("DEPRECATION")
            vibrator.vibrate(timings, -1)
        }
    }

    // BACKGROUND BOX

    private fun box(
        color: Int,
        radius: Int
    ): GradientDrawable {

        return GradientDrawable().apply {
            setColor(color)
            cornerRadius = radius.toFloat()
        }
    }

    // SPACE

    private fun addSpace(
        layout: LinearLayout,
        height: Int
    ) {

        val space = TextView(this)

        layout.addView(
            space,
            params(1, height)
        )
    }

    // LAYOUT PARAMETERS

    private fun params(
        width: Int,
        height: Int
    ): LinearLayout.LayoutParams {

        return LinearLayout.LayoutParams(
            width,
            height
        )
    }
}
