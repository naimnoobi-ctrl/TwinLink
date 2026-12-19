
package com.twinlink.a

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(24, 35, 24, 24)
            setBackgroundColor(Color.rgb(10, 15, 28))
        }

        fun text(value: String, size: Float): TextView {
            return TextView(this).apply {
                text = value
                textSize = size
                setTextColor(Color.WHITE)
                setPadding(0, 15, 0, 15)
            }
        }

        layout.addView(text("TwinLink A", 30f))
        layout.addView(text("MAIN DEVICE", 13f))
        layout.addView(text("Your phone is ready", 19f))

        val status = text("● Device status: Not connected", 15f)
        layout.addView(status)

        val pairButton = Button(this).apply {
            text = "PAIR WITH TWINLINK B"
            setOnClickListener {
                status.text = "● Waiting for secure pairing"
            }
        }
        layout.addView(pairButton)

        layout.addView(text("DEVICE SHARING", 20f))
        layout.addView(text("Call activity: Permission required", 15f))
        layout.addView(text("SMS activity: Permission required", 15f))

        layout.addView(text("Privacy & Security", 20f))
        layout.addView(text(
            "Data sharing will require your permission.",
            14f
        ))

        setContentView(ScrollView(this).apply {
            addView(layout)
        })
    }
}
