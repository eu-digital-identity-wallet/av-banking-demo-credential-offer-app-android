package eu.europa.ec.banking

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import eu.europa.ec.banking.ui.screen.HomeScreen
import eu.europa.ec.banking.ui.theme.BankingSampleAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BankingSampleAppTheme {
                HomeScreen()
            }
        }
    }
}
