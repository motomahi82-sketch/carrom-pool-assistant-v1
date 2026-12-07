
package com.carromassistant.v1

import android.app.Activity
import android.os.Bundle
import android.content.Intent
import android.net.Uri
import android.provider.Settings
import android.graphics.Color
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(28, 32, 28, 32)
            setBackgroundColor(Color.rgb(12, 17, 29))
        }

        val title = TextView(this).apply {
            text = "CARROM POOL\nASSISTANT V1"
            textSize = 28f
            gravity = Gravity.CENTER
            setTextColor(Color.WHITE)
        }

        val subtitle = TextView(this).apply {
            text = "PRACTICE GUIDE"
            textSize = 15f
            gravity = Gravity.CENTER
            setTextColor(Color.rgb(0, 220, 170))
        }

        val permissionButton = Button(this).apply {
            text = "ENABLE FLOATING PERMISSION"
            setOnClickListener {
                if (!Settings.canDrawOverlays(this@MainActivity)) {
                    val intent = Intent(
                        Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                        Uri.parse("package:$packageName")
                    )
                    startActivity(intent)
                } else {
                    Toast.makeText(
                        this@MainActivity,
                        "Permission already enabled",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        }

        val openButton = Button(this).apply {
            text = "OPEN CARROM POOL"
            setOnClickListener {
                val intent = packageManager
                    .getLaunchIntentForPackage("com.miniclip.carrom")

                if (intent != null) {
                    startActivity(intent)
                } else {
                    Toast.makeText(
                        this@MainActivity,
                        "Install Carrom Pool first",
                        Toast.LENGTH_LONG
                    ).show()
                }
            }
        }

        layout.addView(title)
        layout.addView(subtitle)
        layout.addView(permissionButton)
        layout.addView(openButton)

        setContentView(layout)
    }
}
