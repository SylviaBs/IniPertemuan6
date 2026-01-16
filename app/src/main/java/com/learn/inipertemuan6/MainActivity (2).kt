package com.learn.inipertemuan6

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.learn.inipertemuan6.ui.theme.IniPertemuan6Theme
import com.learn.inipertemuan6.view.QuoteScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            IniPertemuan6Theme {
                QuoteScreen()
            }
        }
    }
}