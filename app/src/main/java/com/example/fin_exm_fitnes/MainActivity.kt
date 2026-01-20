package com.example.fin_exm_fitnes

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.fin_exm_fitnes.fragments.AuthFragment

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, AuthFragment())
                .commit()
        }
    }
}
