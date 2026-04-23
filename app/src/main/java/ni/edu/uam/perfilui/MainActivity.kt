package ni.edu.uam.perfilui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import ni.edu.uam.perfilui.ui.screens.PerfilScreen
import ni.edu.uam.perfilui.ui.theme.PerfilUITheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            PerfilUITheme {
                PerfilScreen()
            }
        }
    }
}