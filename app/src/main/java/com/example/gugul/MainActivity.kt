package com.example.gugul

import android.os.Bundle
import android.view.View
import android.widget.LinearLayout
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.children
import androidx.core.view.isVisible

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

        for (child in findViewById<LinearLayout>(R.id.props).children)
        {
            child.setOnClickListener(::probClick)

            println(child.id.toString()+" istnieje, "+child.left+" "+child.bottom)
        }
    }
    fun probClick(view: View)
    {
        view.isVisible=false;
        println(view.id.toString()+" kliknięty")
    }

    override fun onStop() {
        super.onStop()
        for (child in findViewById<LinearLayout>(R.id.props).children)
        {

            println(child.id.toString()+" stop, "+child.left+" "+child.bottom)
        }
    }
}