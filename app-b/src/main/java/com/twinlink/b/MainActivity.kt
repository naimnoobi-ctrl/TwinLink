
package com.twinlink.b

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

        fun addText(value: String, size: Float) {
            layout.addView(TextView(this).apply {
                text = value
                textSize = size
                setTextColor(Color.WHITE)
                setPadding(0, 15, 0, 15)
            })
        }

        addText("TwinLink B", 30f)
        addText("REMOTE DEVICE", 13f)
        addText("Your companion phone", 19f)

        val status = TextView(this).apply {
            text = "● Not connected"
            textSize = 15f
            setTextColor(Color.YELLOW)
            setPadding(0, 15, 0, 15)
        }
        layout.addView(status)

        val pairButton = Button(this).apply {
            text = "CONNECT TO PHONE A"
            setOnClickListener {
                status.text = "Waiting for Phone A..."
            }
        }
        layout.addView(pairButton)

        addText("CALL ACTIVITY", 20f)
        addText("No synced call records", 15f)

        addText("SMS INBOX", 20f)
        addText("No synced messages", 15f)

        addText("REMOTE CALLING", 20f)
        addText("Internet calling: Not configured", 15f)

        addText("SECURITY", 20f)
        addText("Secure pairing required", 14f)

        setContentView(ScrollView(this).apply {
            addView(layout)
        })
    }
}
