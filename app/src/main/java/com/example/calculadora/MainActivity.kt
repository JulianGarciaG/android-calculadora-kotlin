package com.example.calculadora

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import net.objecthunter.exp4j.ExpressionBuilder

class MainActivity : AppCompatActivity() {

    lateinit var txt_historial : TextView
    lateinit var txt_resultado : TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        txt_resultado = findViewById(R.id.txt_resultado)
        txt_historial = findViewById(R.id.txt_historial)

    }
    var numero_uno : Float = 0F
    var numero_dos : Float = 0F
    var resultado : Float = 0F
    var historial = ""
    var operacion = ""


    fun clickBoton(v:View){

        var boton = v as Button
        val textoBoton = boton.text.toString()
        val textoResultadoActual = txt_resultado.text.toString()

        if (textoBoton == "=") {
            val expression = ExpressionBuilder(txt_historial.text.toString() + txt_resultado.text.toString()).build()
            val result = expression.evaluate()
            txt_resultado.text = result.toString()
            txt_historial.text = txt_historial.text.toString() + textoResultadoActual + "="

        } else if (textoBoton == "CE" || textoBoton == "C") {
            txt_resultado.text = "0"
            txt_historial.text = if (textoBoton == "C") "" else txt_historial.text
        } else if (textoBoton in listOf("+", "-", "x", "/", "%")) {
            txt_historial.text = txt_historial.text.toString() + textoResultadoActual + textoBoton
            txt_resultado.text = ""
        } else {
            if (textoResultadoActual == "0") {
                txt_resultado.text = textoBoton
            } else {
                txt_resultado.text = textoResultadoActual + textoBoton
            }
        }
    }




//        if(boton.text.toString().equals("+") ||
//            boton.text.toString().equals("-") ||
//            boton.text.toString().equals("x") ||
//            boton.text.toString().equals("%") ||
//            boton.text.toString().equals("/")
//            )
//        {
//            operacion  =boton.text.toString()
//            numero_uno = txt_resultado.text.toString().toFloat()
//            txt_historial.text = "${numero_uno} ${operacion}"
//            txt_resultado.text = ""
//
//        }else if (boton.text.toString().equals("CE")){
//            txt_resultado.text="0"
//        }else if (boton.text.toString().equals("C")){
//            txt_resultado.text="0"
//            txt_historial.text=""
//        }else if (boton.text.toString().equals("=")){
//            numero_dos = txt_resultado.text.toString().toFloat()
//            when (operacion){
//                "+" ->{
//                    resultado = numero_uno + numero_dos
//                    historial = "${numero_uno} ${operacion} ${numero_dos}"
//                }
//
//                "-" ->{
//                    resultado = numero_uno - numero_dos
//                    historial = "${numero_uno} ${operacion} ${numero_dos}"
//                }
//
//                "x" ->{
//                    resultado = numero_uno * numero_dos
//                    historial = "${numero_uno} ${operacion} ${numero_dos}"
//                }
//
//                "/" ->{
//                    if (numero_dos!= 0F){
//                        resultado = numero_uno / numero_dos
//                        historial = "${numero_uno} ${operacion} ${numero_dos}"
//                    }else{
//                        resultado = 0F
//                        historial = "Erro: division por cero"
//                    }
//
//                }
//
//                "%" ->{
//                    resultado = numero_uno % numero_dos
//                    historial = "${numero_uno} ${operacion} ${numero_dos}"
//                }
//
//            }
//            txt_resultado.text="${resultado}"
//            txt_historial.text=historial
//        }else{
//            txt_resultado.text = "${txt_resultado.text} ${boton.text.toString()}"
//        }
//    }

    fun cambiaSigno(view: View) {
        val numeroActual = txt_resultado.text.toString()
        if(numeroActual.isNotEmpty() && numeroActual != "0"){
            if(numeroActual.startsWith("-")){
                txt_resultado.text = numeroActual.substring(1) //substring sirve para eliminar
                                                                        //el caracter en esa poscion 1
            }else{
                txt_resultado.text = "-${numeroActual}"
            }
        }
    }


}