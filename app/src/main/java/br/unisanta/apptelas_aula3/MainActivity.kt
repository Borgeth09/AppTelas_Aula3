package br.unisanta.apptelas_aula3

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.floatingactionbutton.FloatingActionButton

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


        val txt_nomeLivro = findViewById<EditText>(R.id.txt_Nome)
        val txt_Autor = findViewById<EditText>(R.id.txt_Autor)
        val txt_Ano = findViewById<EditText>(R.id.txt_ano)
        val btnCadastrar = findViewById<Button>(R.id.btn_confirma)
        val txv_Mensagem = findViewById<TextView>(R.id.txv_Menssagem)

        var nomeLivro =""
        var autor =""
        var ano = ""


        btnCadastrar.setOnClickListener{
             nomeLivro = txt_nomeLivro.text.toString()
             autor = txt_Autor.text.toString()
             ano = txt_Ano.text.toString()

            txv_Mensagem.text = "Feito com sucesso"

            txt_nomeLivro.text.clear()
            txt_Autor.text.clear()
            txt_Ano.text.clear()

        }

        val fab_avanca = findViewById<FloatingActionButton>(R.id.fab_avanca)
        fab_avanca.setOnClickListener{
            val intent = Intent(this,SegundaActivity::class.java)
            startActivity(intent)
            intent.putExtra("nomeLivro", nomeLivro)
            intent.putExtra("autor", autor)
            intent.putExtra("ano", ano)
            startActivity(intent)

        }


    }
}