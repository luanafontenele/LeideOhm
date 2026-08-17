package com.example.appleiohm

import android.os.Bundle
import android.widget.EditText
import android.widget.Button
import android.widget.Toast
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
        val edtV = findViewById<EditText>(R.id.edt_v)
        val edtR = findViewById<EditText>(R.id.edt_r)
        val edtI = findViewById<EditText>(R.id.edt_i)
        val btnCalc = findViewById<Button>(R.id.btn_Calc)
        val txvResultado = findViewById<TextView>(R.id.txv_resultado)
        var campospreenchidos = 0

        btnCalc.setOnClickListener {
            campospreenchidos = 0
            val V = edtV.text.toString().toDoubleOrNull()
            val R = edtR.text.toString().toDoubleOrNull()
            val I = edtI.text.toString().toDoubleOrNull()

            if (V != null){ campospreenchidos++}
            if (R != null){ campospreenchidos++}
            if (I != null){ campospreenchidos++}


            if (campospreenchidos < 2){
                val msg = Toast.makeText(this, "Preencha mais campos!", Toast.LENGTH_SHORT).show()
            }
            else{
                if(V == null){
                   val resultadoV = R!! * I!!
                    txvResultado.setText("A tensão é: ${resultadoV}V")
                }
                if (R == null){
                    val resultadoR = V!! / I!!
                    txvResultado.setText("A resistência é: ${resultadoR}Ω")
                }
                if(I == null){
                   val resultadoI = V!! / R!!
                    txvResultado.setText("A corrente é: ${resultadoI}A")
                }
            }

            if (campospreenchidos == 3){

                val msg = Toast.makeText(this, "Preencha só dois campos!", Toast.LENGTH_SHORT).show()
            }



        }
    }
}