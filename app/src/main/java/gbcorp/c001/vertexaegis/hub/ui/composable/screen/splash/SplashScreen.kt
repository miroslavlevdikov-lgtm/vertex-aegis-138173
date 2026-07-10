package gbcorp.c001.vertexaegis.hub.ui.composable.screen.splash

import androidx.compose.animation.core.*
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.compose.ui.res.stringResource
import gbcorp.c001.vertexaegis.hub.R
import gbcorp.c001.vertexaegis.hub.ui.viewmodel.VRTXGSplashVM
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import org.koin.androidx.compose.koinViewModel

@Composable
fun SplashScreen(
    modifier: Modifier = Modifier,
    viewModel: VRTXGSplashVM = koinViewModel(),
    onNavigateToHomeScreen: () -> Unit,
    onNavigateToOnboarding: () -> Unit,
) {
    val onboardedState by viewModel.onboardedState.collectAsStateWithLifecycle()
    var startNavigation by remember { mutableStateOf(false) }

    LaunchedEffect(startNavigation) {
        if (startNavigation) {
            delay(500) // Small buffer for smooth transition
            if (onboardedState) onNavigateToHomeScreen() else onNavigateToOnboarding()
        }
    }

    SplashContent(
        modifier = modifier,
        onAnimationFinished = { startNavigation = true }
    )
}

@Composable
fun SplashContent(
    modifier: Modifier = Modifier,
    onAnimationFinished: () -> Unit = {}
) {
    val logoScale = remember { Animatable(0f) }
    val logoAlpha = remember { Animatable(0f) }
    val textAlpha = remember { Animatable(0f) }
    val textTranslationY = remember { Animatable(40f) }
    
    val backgroundBrushAlpha = remember { Animatable(0f) }

    LaunchedEffect(Unit) {
        // Initial quick background fade
        backgroundBrushAlpha.animateTo(1f, animationSpec = tween(1000))
        
        // Logo pops in
        launch {
            logoAlpha.animateTo(1f, animationSpec = tween(1000))
        }
        launch {
            logoScale.animateTo(1.1f, animationSpec = tween(700, easing = LinearOutSlowInEasing))
            logoScale.animateTo(1.0f, animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy))
        }

        delay(500) // Stagger for text

        // Text content slides and fades
        launch {
            textAlpha.animateTo(1f, animationSpec = tween(1200))
        }
        launch {
            textTranslationY.animateTo(0f, animationSpec = tween(1200, easing = EaseOutQuart))
        }

        delay(1500) // Let the user see the full screen
        onAnimationFinished()
    }

    val primaryColor = MaterialTheme.colorScheme.primary
    val secondaryColor = MaterialTheme.colorScheme.secondary
    val onPrimaryColor = MaterialTheme.colorScheme.onPrimary

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(primaryColor),
        contentAlignment = Alignment.Center,
    ) {
        // Animated Gradient Layer
        Box(
            modifier = Modifier
                .fillMaxSize()
                .alpha(backgroundBrushAlpha.value)
                .background(
                    Brush.verticalGradient(
                        listOf(
                            primaryColor,
                            primaryColor,
                            secondaryColor.copy(alpha = 0.4f)
                        )
                    )
                )
        )

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // Icon Container with soft glow
            Box(
                modifier = Modifier
                    .scale(logoScale.value)
                    .alpha(logoAlpha.value)
                    .size(140.dp)
                    .clip(CircleShape)
                    .background(Color.White.copy(alpha = 0.08f)),
                contentAlignment = Alignment.Center,
            ) {
                // Secondary pulse/glow layer
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(8.dp)
                        .background(secondaryColor.copy(alpha = 0.12f), CircleShape)
                )

                Image(
                    painter = painterResource(R.drawable.new_icon),
                    contentDescription = stringResource(R.string.app_name),
                    modifier = Modifier.size(95.dp),
                    contentScale = ContentScale.Fit,
                )
            }

            Spacer(modifier = Modifier.height(32.dp))

            // Textual branding with translation
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .graphicsLayer {
                        translationY = textTranslationY.value
                        alpha = textAlpha.value
                    }
            ) {
                Text(
                    text = stringResource(R.string.app_name),
                    style = MaterialTheme.typography.displaySmall.copy(
                        fontWeight = FontWeight.ExtraBold,
                        color = onPrimaryColor
                    )
                )

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = stringResource(R.string.app_tagline),
                    style = MaterialTheme.typography.titleMedium,
                    color = onPrimaryColor.copy(alpha = 0.7f),
                    fontWeight = FontWeight.Medium
                )
            }
        }
    }
}
