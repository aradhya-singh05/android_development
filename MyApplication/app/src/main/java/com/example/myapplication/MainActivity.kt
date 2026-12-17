package com.example.myapplication

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    //create planets array
    private val planets=arrayOf("Mercury","Venus", "Earth","Mars","Jupiter", "Saturn", "Uranus","Neptune")
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        //to define layout elements
        val spinner= findViewById<Spinner>(R.id.spinnerPlanets)
        val weightInput = findViewById<EditText>(R.id.etWeight)
        val btnWeight= findViewById<Button>(R.id.btnCalculateWeight)
        val result= findViewById<TextView>(R.id.tvResult)
        val adapter= ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, planets)
        spinner.adapter=adapter

        btnWeight.setOnClickListener {
            val selectedPlanet= spinner.selectedItem.toString()
            val weightOnSelectedPlanet= calculateWeightOnPlanet(weightInput.text.toString().toDouble(),selectedPlanet)

            result.text="Your Weight on the selected planet is $weightOnSelectedPlanet kg"


        }
    }
    private fun calculateWeightOnPlanet(weight:Double,planet:String):Double{
        return when(planet){
            "Mercury" -> weight * 0.38
            "Venus" -> weight *0.91
            "Earth" -> weight
            "Mars" -> weight * 0.38
            "Jupiter" -> weight * 2.34
            "Saturn" -> weight * 1.06
            "Uranus" -> weight * 0.92
            "Neptune" -> weight *1.19
            else -> 0.0
          }
    }

    }
