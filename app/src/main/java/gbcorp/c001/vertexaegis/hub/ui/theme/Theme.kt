package gbcorp.c001.vertexaegis.hub.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val VRTXGColorScheme = lightColorScheme(
    primary = Primary,
    onPrimary = OnPrimary,
    primaryContainer = PrimaryContainer,
    onPrimaryContainer = OnPrimaryContainer,
    secondary = Secondary,
    onSecondary = OnSecondary,
    secondaryContainer = SecondaryContainer,
    onSecondaryContainer = OnSurface,
    tertiary = Secondary,
    onTertiary = OnSecondary,
    background = Background,
    onBackground = OnBackground,
    surface = Surface,
    onSurface = OnSurface,
    surfaceVariant = SurfaceVariant,
    onSurfaceVariant = OnSurface.copy(alpha = 0.64f),
    outline = Outline,
    outlineVariant = Outline.copy(alpha = 0.5f),
    error = ErrorColor,
    onError = Surface,
)

@Composable
fun ProductAppGRDSHTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = VRTXGColorScheme,
        typography = Typography,
        content = content
    )
}
