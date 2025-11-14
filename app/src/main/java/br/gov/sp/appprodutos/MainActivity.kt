package br.gov.sp.appprodutos

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        var acao = findViewById<TextView>(R.id.titulo)

        acao.setText("teste")
        acao.setOnClickListener {
            var intent = Intent(this, MainActivity2::class.java);
            var message = "Hello from SourceActivity!";
            intent.putExtra(
                "extra_message",
                message
            ); // Puts a string extra with key "extra_message"
            startActivity(intent);
        }
    }
}