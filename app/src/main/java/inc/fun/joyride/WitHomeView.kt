package inc.`fun`.joyride

import android.content.Context
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView

internal class WitHomeView(context: Context) : LinearLayout(context) {

    private val cyan = Color.rgb(53, 217, 255)
    private val backgroundColor = Color.rgb(5, 13, 27)
    private val panelColor = Color.rgb(14, 31, 49)
    private val muted = Color.rgb(145, 170, 195)

    init {
        orientation = VERTICAL
        gravity = Gravity.CENTER_HORIZONTAL
        setPadding(dp(24), dp(48), dp(24), dp(28))
        setBackgroundColor(backgroundColor)

        addView(label("WIT AI", 34f, Color.WHITE, true))
        addView(label("INDEPENDENT PERSONAL INTELLIGENCE", 11f, cyan, true))

        val core = TextView(context).apply {
            text = "W"
            textSize = 58f
            gravity = Gravity.CENTER
            setTextColor(cyan)
            typeface = Typeface.create("sans-serif", Typeface.BOLD)
            background = GradientDrawable(
                GradientDrawable.Orientation.TL_BR,
                intArrayOf(Color.rgb(20, 65, 91), Color.rgb(8, 22, 42))
            ).apply {
                shape = GradientDrawable.OVAL
                setStroke(dp(2), cyan)
            }
        }

        val coreParams = LayoutParams(dp(190), dp(190))
        coreParams.topMargin = dp(54)
        coreParams.bottomMargin = dp(20)
        addView(core, coreParams)

        addView(label("WIT AI CORE", 18f, Color.WHITE, true))
        addView(label("Independent engine — development in progress", 13f, muted))

        val modules = listOf(
            "VOICE" to "Voice intelligence · Not connected",
            "VISION" to "Screen and camera understanding · Not connected",
            "AUTOMATION" to "Android control bridge · Not connected",
            "LOCAL AI" to "Offline intelligence · Not connected"
        )

        modules.forEach { (name, description) ->
            val panel = LinearLayout(context).apply {
                orientation = VERTICAL
                setPadding(dp(16), dp(13), dp(16), dp(13))
                background = GradientDrawable().apply {
                    setColor(panelColor)
                    cornerRadius = dp(14).toFloat()
                    setStroke(dp(1), Color.rgb(35, 68, 91))
                }
                addView(label(name, 14f, cyan, true))
                addView(label(description, 12f, muted))
            }

            val params = LayoutParams(
                LayoutParams.MATCH_PARENT,
                LayoutParams.WRAP_CONTENT
            )
            params.topMargin = dp(10)
            addView(panel, params)
        }

        val footerParams = LayoutParams(
            LayoutParams.WRAP_CONTENT,
            LayoutParams.WRAP_CONTENT
        )
        footerParams.topMargin = dp(24)
        addView(label("HEY WIT AI  ·  TELUGU + ENGLISH", 12f, cyan, true), footerParams)
    }

    private fun label(
        value: String,
        size: Float,
        color: Int,
        bold: Boolean = false
    ) = TextView(context).apply {
        text = value
        textSize = size
        setTextColor(color)
        gravity = Gravity.CENTER
        typeface = Typeface.create(
            "sans-serif",
            if (bold) Typeface.BOLD else Typeface.NORMAL
        )
        setPadding(0, dp(5), 0, dp(5))
    }

    private fun dp(value: Int): Int =
        (value * resources.displayMetrics.density).toInt()
}
