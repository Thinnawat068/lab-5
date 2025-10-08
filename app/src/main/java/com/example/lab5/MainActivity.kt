package com.example.lab5

import android.R
import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ImageView
import android.widget.ProgressBar
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.OnApplyWindowInsetsListener
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat


class MainActivity : AppCompatActivity() {
    var aboutmeButton: Button? = null
    var addNote: Button? = null
    var DisplayNote: Button? = null
    var logo: ImageView? = null
    var progressBar: ProgressBar? = null

    @SuppressLint("WrongViewCast")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        this.enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(
            findViewById<View?>(R.id.main),
            OnApplyWindowInsetsListener { v: View?, insets: WindowInsetsCompat? ->
                val systemBars = insets!!.getInsets(WindowInsetsCompat.Type.systemBars())
                v!!.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
                insets
            })
        aboutmeButton = findViewById<Button?>(R.id.button)
        logo = findViewById<ImageView?>(R.id.imageView)
        logo!!.setImageResource(R.drawable.moncan)

        aboutmeButton!!.setOnClickListener(object : View.OnClickListener {
            override fun onClick(view: View?) {
                println("click")
                val aboutMeAct: Intent =
                    Intent(getApplicationContext(), AboutMeActivity::class.java)
                startActivity(aboutMeAct)
            }
        })

        addNote = findViewById<Button?>(R.id.button4)
        addNote!!.setOnClickListener(object : View.OnClickListener {
            override fun onClick(view: View?) {
                println("click")
                val addNoteAct: Intent =
                    Intent(getApplicationContext(), AddNoteActivity::class.java)
                startActivity(addNoteAct)
            }
        })
        progressBar = findViewById<ProgressBar?>(R.id.progressBar)
        progressBar!!.setVisibility(View.GONE)
        DisplayNote = findViewById<Button?>(R.id.button5)
        DisplayNote!!.setOnClickListener(object : View.OnClickListener {
            override fun onClick(view: View?) {
                progressBar!!.setVisibility(View.VISIBLE)
                Thread(Runnable {
                    //
                    try {
                        Thread.sleep(2000)
                    } catch (e: InterruptedException) {
                        e.printStackTrace()
                    }
                    //
                    runOnUiThread(Runnable {
                        //
                        progressBar!!.setVisibility(View.GONE)
                    })

                    val displayNoteAct: Intent =
                        Intent(getApplicationContext(), DisplayNoteActivity::class.java)
                    startActivity(displayNoteAct)
                }).start()
            }
        })
    }
}
