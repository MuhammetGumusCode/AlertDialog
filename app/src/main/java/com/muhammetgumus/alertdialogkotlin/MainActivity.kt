package com.muhammetgumus.alertdialogkotlin

import android.annotation.SuppressLint
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AlertDialog.*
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
   // 1)Toast  2)AlertDialog

   // Context
   //Activity Context ->this
   //Application Context ->applicationContext

   Toast.makeText(this,"Hello",Toast.LENGTH_LONG).show()
  // Toast.makeText(applicationContext,"Hop",Toast.LENGTH_LONG).show()
  // Toast.makeText(this.MainActivity,"Hop",Toast.LENGTH_LONG).show()




    }

    @SuppressLint("SuspiciousIndentation")

    fun save (view : View){

    val alert = AlertDialog.Builder(this)
      .setTitle("Save")
      .setMessage("Are you sure ")
      .setPositiveButton("Yes") { dialog, which ->
          Toast.makeText(this, "Saved", Toast.LENGTH_LONG).show()
      }

      .setNegativeButton("No") {dialog,which->

          Toast.makeText(this,"Not saved",Toast.LENGTH_LONG).show()

      }

        .create()



        alert.show()


      println("BUtton clicked")



    }


}