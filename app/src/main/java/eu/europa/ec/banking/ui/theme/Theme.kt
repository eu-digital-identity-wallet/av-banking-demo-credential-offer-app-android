package eu.europa.ec.banking.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColorScheme = lightColorScheme(
    primary = PrimaryBlue,
    onPrimary = White,
    secondary = NavyDark,
    onSecondary = White,
    background = LightBlueBackground,
    onBackground = NavyDark,
    surface = SurfaceWhite,
    onSurface = NavyDark
)

@Composable
fun BankingSampleAppTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = LightColorScheme,
        typography = Typography,
        content = content
    )
}
