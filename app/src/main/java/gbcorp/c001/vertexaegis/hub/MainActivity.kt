package gbcorp.c001.vertexaegis.hub

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.ui.graphics.toArgb
import gbcorp.c001.vertexaegis.hub.ui.composable.approot.AppRoot
import gbcorp.c001.vertexaegis.hub.ui.theme.Primary
import gbcorp.c001.vertexaegis.hub.ui.theme.ProductAppGRDSHTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(statusBarStyle = SystemBarStyle.dark(Primary.toArgb()))
        setContent {
            ProductAppGRDSHTheme {
                AppRoot()
            }
        }
    }
}