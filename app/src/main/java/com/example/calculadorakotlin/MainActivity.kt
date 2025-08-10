package com.example.calculadorakotlin

import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.TextView

class MainActivity : AppCompatActivity() {
    var operacao: Int = 0
    var numero1: Double = 0.0


    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val btnLimpar: Button = findViewById(R.id.btnClear)
        val btnIgual: Button = findViewById(R.id.btnEqual)
        val tv_num2: TextView = findViewById(R.id.tv_num2)
        val tv_num1: TextView = findViewById(R.id.tv_num1)
        btnIgual.setOnClickListener{
         var numero2:Double = tv_num2.text.toString().toDouble()
            var resp: Double= 0.0
            when(operacao){
                1 -> resp = numero1 + numero2
                2 -> resp = numero1 - numero2
                3 -> resp = numero1 * numero2
                4 -> resp = numero1 / numero2

            }
            tv_num2.setText((resp.toString()))
            tv_num1.setText("")
        }
        btnLimpar.setOnClickListener{
            tv_num1.setText("")
            tv_num2.setText("")
            numero1 = 0.0
            operacao = 0
        }
    }

    fun pressionarDigito(view: View) {
        val tv_num2: TextView = findViewById(R.id.tv_num2)
        var num2: String = tv_num2.text.toString()
        when (view.id) {
            R.id.btn0 -> tv_num2.setText(num2 + "0")
            R.id.btn1 -> tv_num2.setText(num2 + "1")
            R.id.btn2 -> tv_num2.setText(num2 + "2")
            R.id.btn3 -> tv_num2.setText(num2 + "3")
            R.id.btn4 -> tv_num2.setText(num2 + "4")
            R.id.btn5 -> tv_num2.setText(num2 + "5")
            R.id.btn6 -> tv_num2.setText(num2 + "6")
            R.id.btn7 -> tv_num2.setText(num2 + "7")
            R.id.btn8 -> tv_num2.setText(num2 + "8")
            R.id.btn9 -> tv_num2.setText(num2 + "9")
            R.id.btnPoint -> tv_num2.setText(num2 + ".")
        }
    }

    fun operar(view: View) {
        val tv_num2: TextView = findViewById(R.id.tv_num2)
        val tv_num1: TextView = findViewById(R.id.tv_num1)
        numero1 = tv_num2.text.toString().toDouble()
        var num2_text: String = tv_num2.text.toString()
        tv_num2.setText("")
        when (view.id) {
            R.id.btnSum -> {
                tv_num1.setText(num2_text + " +")
                operacao = 1
            }
            R.id.btnSub -> {
                tv_num1.setText(num2_text + " -")
                operacao = 2
            }
            R.id.btnMulti -> {
                tv_num1.setText(num2_text + " x")
                operacao = 3
            }
            R.id.btnDividir -> {
                tv_num1.setText(num2_text + " /")
                operacao = 4
            }
        }
    }
}




