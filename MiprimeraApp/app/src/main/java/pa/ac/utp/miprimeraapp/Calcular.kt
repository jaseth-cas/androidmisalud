package pa.ac.utp.miprimeraapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Calcular : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_calcular)
        /*ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets*/

            val titulo = findViewById<TextView>(R.id.txtTitulo)
            val valor1 = findViewById<EditText>(R.id.etvalor1)
            val valor2 = findViewById<EditText>(R.id.etvalor2)
            val boton = findViewById<Button>(R.id.btncal)
            val resultado = findViewById<TextView>(R.id.TxtResult)

            titulo.text = "Ejercicio de prueba"

            boton.setOnClickListener {

                val valor1texto = valor1.text.toString()
                val valor2texto = valor2.text.toString()

                if(valor1texto.isEmpty() && valor2texto.isNotEmpty()){
                    val valor1num = valor1texto.toInt()
                    val valor2num = valor2texto.toInt()
                    val suma = valor1num + valor2num
                    resultado.text = suma.toString()
                }
            }
    }
}