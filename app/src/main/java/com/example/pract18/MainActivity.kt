package com.example.pract18

import android.os.Bundle
import com.google.android.material.snackbar.Snackbar
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.findNavController
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.navigateUp
import androidx.navigation.ui.setupActionBarWithNavController
import android.view.Menu
import android.view.MenuItem
import android.view.View
import android.content.SharedPreferences
import com.example.pract18.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    lateinit var pref:SharedPreferences
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
    }
    fun onClick(view: View) {
            Snackbar.make(view, "Вы нажали на кнопку", Snackbar.LENGTH_SHORT).show()
    }
    fun onClick2(view: View) {
        val snackbar = Snackbar.make(view, "Нажмите далее", Snackbar.LENGTH_LONG)
        snackbar.setAction("Далее") {
            Snackbar.make(view, "Вы нажали!", Snackbar.LENGTH_SHORT).show()
        }
        snackbar.show()
    }
    fun onClick3(view: View) {
        pref = getPreferences(MODE_PRIVATE)
        val count = pref.getInt("countMemory", 0) + 1
        Snackbar.make(view, "Вы нажали $count раз", Snackbar.LENGTH_LONG).show()

        val ed = pref.edit()
        ed.putInt("countMemory", count)
        ed.apply()

    }
}
