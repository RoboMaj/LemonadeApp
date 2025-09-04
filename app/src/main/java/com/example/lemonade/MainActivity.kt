package com.example.lemonade

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
// ... other imports ...
import androidx.compose.foundation.BorderStroke // Import this
import androidx.compose.foundation.Image
import androidx.compose.foundation.background // Import this
import androidx.compose.foundation.border // Import this
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box // Can be useful for layering background and image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size // If you want to explicitly size the image/background
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.RoundedCornerShape // Import this
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip // Import this
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale // Import this, if needed for image scaling
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp // For font size if we add it later
import com.example.lemonade.ui.theme.LemonadeTheme

// MainActivity and LemonadeAppScreen remain the same as the previous version

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            LemonadeTheme {
                LemonadeAppScreen()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LemonadeAppScreen() {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = stringResource(id = R.string.app_name_header),
                        modifier = Modifier.fillMaxWidth(),
                        textAlign = TextAlign.Center
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Yellow,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        }
    ) { innerPadding ->
        LemonAppContent(modifier = Modifier.padding(innerPadding))
    }
}


@Composable
fun LemonAppContent(modifier: Modifier = Modifier) {
    var currentStep by remember { mutableStateOf(1) }
    var squeezeCount by remember { mutableStateOf(0) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .wrapContentSize(Alignment.Center),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        val imageResource = when (currentStep) {
            1 -> R.drawable.lemon_tree
            2 -> R.drawable.lemon_squeeze
            3 -> R.drawable.lemon_drink
            else -> R.drawable.lemon_restart
        }
        val textResource = when (currentStep) {
            1 -> R.string.lemon_tree_action_description
            2 -> R.string.lemon_squeeze_action_description
            3 -> R.string.lemonade_drink_action_description
            else -> R.string.empty_glass_action_description
        }
        val contentDescriptionResource = when (currentStep) {
            1 -> R.string.lemon_tree_content_description
            2 -> R.string.lemon_content_description
            3 -> R.string.lemonade_content_description
            else -> R.string.empty_glass_content_description
        }

        // Define border and shape once
        val imageCornerRadius = 40.dp // You can adjust this value
        val imageBorderColor = Color(0xFF69CDD8) // Light blue: 105, 205, 216
        val imageBackgroundColor = imageBorderColor.copy(alpha = 0.5f) // Lighter blue for background

        // Apply border, background, and rounding to the Image
        Image(
            painter = painterResource(id = imageResource),
            contentDescription = stringResource(id = contentDescriptionResource),
            modifier = Modifier
                // 1. Apply background with rounded corners
                .background(
                    color = imageBackgroundColor, // Light blue background
                    shape = RoundedCornerShape(imageCornerRadius)
                )
                // 2. Apply border with the same rounded corners
                .border(
                    BorderStroke(2.dp, imageBorderColor), // 2dp border, custom light blue
                    shape = RoundedCornerShape(imageCornerRadius)
                )
                // 3. Add padding inside the border so the image doesn't touch the border
                .padding(16.dp) // Adjust padding as needed
                // 4. Clip the image content to the rounded shape (optional but good practice)
                //    This is more relevant if the image itself doesn't have transparency
                //    or if you want to ensure the image corners are also clipped.
                .clip(RoundedCornerShape(imageCornerRadius - /* small offset if padding is large */ 0.dp )) // Clip to the inner shape
                // 5. Clickable behavior
                .clickable {
                    when (currentStep) {
                        1 -> {
                            currentStep = 2
                            squeezeCount = (2..4).random()
                        }
                        2 -> {
                            squeezeCount--
                            if (squeezeCount == 0) {
                                currentStep = 3
                            }
                        }
                        3 -> currentStep = 4
                        4 -> currentStep = 1
                    }
                }
                // Optional: If images are different sizes, .size() can ensure consistency
                // .size(200.dp) // Example fixed size, adjust as needed
                .wrapContentSize() // If you don't use fixed size, this helps with centering
        )

        Spacer(modifier = Modifier.height(16.dp)) // This was 16dp in your previous code. The blueprint asks for 32dp for the first two steps.
        // The final requirement asks for 16dp between text and image.
        // I'll keep it at 16dp for now as per the "Finalize the app" step.

        Text(
            text = stringResource(id = textResource),
            // fontSize = 18.sp // We'll add this in the final polishing step
        )
    }
}

@Preview(showBackground = true)
@Composable
fun DefaultPreview() {
    LemonadeTheme {
        LemonadeAppScreen()
    }
}
