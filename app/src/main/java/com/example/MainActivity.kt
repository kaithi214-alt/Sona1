package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ui.NdssAppShell
import com.example.ui.i18n.AppLanguage
import com.example.ui.theme.NdssEcosystemTheme
import com.example.viewmodel.NdssViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val viewModel: NdssViewModel = viewModel()
            val language by viewModel.language.collectAsStateWithLifecycle()
            val isDarkTheme by viewModel.isDarkTheme.collectAsStateWithLifecycle()

            NdssEcosystemTheme(
                darkTheme = isDarkTheme,
                isHindi = language == AppLanguage.HINDI,
            ) {
                NdssAppShell(viewModel = viewModel)
            }
        }
    }
}
