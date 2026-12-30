package com.shesebedeyti

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel
import com.shesebedeyti.ui.TimetableHomeScreen
import com.shesebedeyti.ui.theme.SheSeBeDeytiTheme
import com.shesebedeyti.viewmodel.TimetableViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SheSeBeDeytiTheme {
                val vm: TimetableViewModel = viewModel()
                TimetableHomeScreen(viewModel = vm)
            }
        }
    }
}
