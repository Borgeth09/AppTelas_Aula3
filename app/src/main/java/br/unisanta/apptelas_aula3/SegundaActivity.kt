package br.unisanta.apptelas_aula3

import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.floatingactionbutton.FloatingActionButton

class SegundaActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_segunda)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val txv_Nome = findViewById<TextView>(R.id.txv_Nome)
        val txv_Autor = findViewById<TextView>(R.id.txv_Autor)
        val txv_Ano = findViewById<TextView>(R.id.txv_Ano)

        txv_Nome.text = "Nome livro: ${ intent.getStringExtra("nomeLivro")}"
        txv_Autor.text = "Autor: ${intent.getStringExtra("autor")}"
        txv_Ano.text = " Ano: ${intent.getStringExtra("ano")}"


        val fab_volta= findViewById<FloatingActionButton>(R.id.fab_volta)
        fab_volta.setOnClickListener {
            finish()
        }
    }
}