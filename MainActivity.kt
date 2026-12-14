package id.liveai.interactive

import android.app.Activity
import android.os.Bundle
import android.graphics.Typeface
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val pad = (20 * resources.displayMetrics.density).toInt()
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(pad, pad, pad, pad)
            gravity = Gravity.TOP
        }
        val title = TextView(this).apply {
            text = "LIVE AI INTERACTIVE"
            textSize = 24f
            setTypeface(null, Typeface.BOLD)
        }
        val subtitle = TextView(this).apply {
            text = "Panel kontrol • OPPO A78 5G"
            textSize = 14f
        }
        val status = TextView(this).apply {
            text = "Status: Belum terhubung"
            textSize = 16f
            setPadding(0, pad, 0, pad)
        }
        val url = EditText(this).apply {
            hint = "Alamat backend (https://...)"
            inputType =  URI_INPUT_TYPE
        }
        val connect = Button(this).apply {
            text = "Simpan alamat server"
            setOnClickListener {
                val value = url.text.toString().trim()
                if (value.startsWith("https://")) {
                    getSharedPreferences("liveai", MODE_PRIVATE).edit()
                        .putString("backend_url", value).apply()
                    status.text = "Alamat server tersimpan. Integrasi belum aktif."
                } else status.text = "Masukkan alamat HTTPS yang valid."
            }
        }
        val note = TextView(this).apply {
            text = "Modul berikutnya: konektor komentar LIVE, Gemini, ElevenLabs, dan karakter game. API key disimpan di server, bukan di HP."
            textSize = 14f
            setPadding(0, pad, 0, 0)
        }
        layout.addView(title); layout.addView(subtitle); layout.addView(status)
        layout.addView(url); layout.addView(connect); layout.addView(note)
        setContentView(layout)
    }
    companion object { private const val URI_INPUT_TYPE = 17 }
}
