package com.navegadordavid
import android.content.Intent
import android.os.Bundle
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import java.net.URLEncoder
class MainActivity : AppCompatActivity() {
    lateinit var webView: WebView
    lateinit var urlInput: EditText
    lateinit var phoneInput: EditText
    lateinit var btnIr: Button
    lateinit var btnLogin: Button
    lateinit var logText: TextView
    var miNumero = ""
    val MI_HOSTING = "https://tu-hosting.com/proxy.php"
    fun addLog(m: String){ runOnUiThread{ logText.append("\n$m") } }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        webView = findViewById(R.id.webView)
        urlInput = findViewById(R.id.urlInput)
        phoneInput = findViewById(R.id.phoneInput)
        btnIr = findViewById(R.id.btnIr)
        btnLogin = findViewById(R.id.btnLogin)
        logText = findViewById(R.id.logText)
        NavegadorService.logListener = { addLog(it) }
        webView.settings.javaScriptEnabled = true
        webView.settings.domStorageEnabled = true
        webView.webViewClient = object : WebViewClient() {
            override fun onPageFinished(v: WebView?, url: String?) {
                super.onPageFinished(v, url)
                addLog("✅ Página cargada: $url")
            }
        }
        btnLogin.setOnClickListener {
            miNumero = phoneInput.text.toString().trim()
            if (miNumero.length < 8) { addLog("❌ Pon tu número completo"); return@setOnClickListener }
            addLog("📱 Número: $miNumero")
            addLog("🔌 Conectando con servidor...")
            val i = Intent(this, NavegadorService::class.java)
            i.putExtra("miNumero", miNumero)
            startService(i)
            addLog("✅ Conectado a servidor como $miNumero")
            addLog("🟢 Notificación en segundo plano activada")
            Toast.makeText(this, "✅ Conectado como $miNumero", Toast.LENGTH_SHORT).show()
        }
        btnIr.setOnClickListener {
            var url = urlInput.text.toString().trim()
            if (url.isEmpty()) return@setOnClickListener
            if (miNumero.isEmpty()) { addLog("❌ Primero pon tu número y dale ENTRAR"); return@setOnClickListener }
            addLog("🌐 Pidiendo: $url")
            addLog("📡 Servidor buscando $url...")
            val final = "$MI_HOSTING?url=" + URLEncoder.encode(url, "UTF-8") + "&numero=$miNumero"
            webView.loadUrl(final)
        }
    }
}
