package com.fredbuilds.filtrebot

import android.app.Activity
import android.os.Bundle
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val texte = TextView(this)
        texte.text = "Filtre Bot actif"
        texte.textSize = 24f
        texte.setPadding(48, 96, 48, 48)
        setContentView(texte)
    }
}
