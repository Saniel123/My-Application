package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    ColorCreatorScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ColorCreatorScreen(modifier: Modifier = Modifier) {
    // State variables to hold the input values for each color channel
    var redChannelInput by remember { mutableStateOf("") }
    var greenChannelInput by remember { mutableStateOf("") }
    var blueChannelInput by remember { mutableStateOf("") }

    // State variable to hold the currently displayed color
    var displayedColor by remember { mutableStateOf(Color.Gray) }
    // State variable to hold the RGB string
    var rgbString by remember { mutableStateOf("#------") }

    // State for error messages
    var redError by remember { mutableStateOf<String?>(null) }
    var greenError by remember { mutableStateOf<String?>(null) }
    var blueError by remember { mutableStateOf<String?>(null) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp) // Adds space between items
    ) {
        // 2. Title
        Text(
            text = "RGB Color Creator",
            fontSize = 24.sp,
            style = MaterialTheme.typography.titleLarge
        )

        // 3. Description
        Text(
            text = "Enter two hexadecimal characters (0-9, A-F) for each color channel.",
            fontSize = 14.sp,
            style = MaterialTheme.typography.bodyMedium
        )

        // 4. Input Fields
        ColorChannelInput(
            label = "Red Channel",
            value = redChannelInput,
            onValueChange = {
                if (it.length <= 2) {
                    redChannelInput = it.uppercase()
                }
                redError = null // Clear error on change
            },
            isError = redError != null,
            errorMessage = redError
        )

        ColorChannelInput(
            label = "Green Channel",
            value = greenChannelInput,
            onValueChange = {
                if (it.length <= 2) {
                    greenChannelInput = it.uppercase()
                }
                greenError = null // Clear error on change
            },
            isError = greenError != null,
            errorMessage = greenError
        )

        ColorChannelInput(
            label = "Blue Channel",
            value = blueChannelInput,
            onValueChange = {
                if (it.length <= 2) {
                    blueChannelInput = it.uppercase()
                }
                blueError = null // Clear error on change
            },
            isError = blueError != null,
            errorMessage = blueError
        )

        // 5. Button
        Button(
            onClick = {
                // (your validation + color creation logic stays the same)
                var isValid = true
                if (!isValidHexChannel(redChannelInput)) {
                    redError = "Invalid Red (00-FF)"
                    isValid = false
                }
                if (!isValidHexChannel(greenChannelInput)) {
                    greenError = "Invalid Green (00-FF)"
                    isValid = false
                }
                if (!isValidHexChannel(blueChannelInput)) {
                    blueError = "Invalid Blue (00-FF)"
                    isValid = false
                }

                if (isValid) {
                    val r = redChannelInput.padStart(2, '0')
                    val g = greenChannelInput.padStart(2, '0')
                    val b = blueChannelInput.padStart(2, '0')
                    val colorHex = "#$r$g$b"
                    try {
                        displayedColor = Color(android.graphics.Color.parseColor(colorHex))
                        rgbString = colorHex.uppercase()
                    } catch (e: IllegalArgumentException) {
                        rgbString = "#ERROR"
                        displayedColor = Color.Gray
                    }
                } else {
                    displayedColor = Color.Gray
                    rgbString = "#------"
                }
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF008577), // teal-green background
                contentColor = Color.White          // white text
            ),
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp) // makes it look like your screenshot
        ) {
            Text(
                text = "CREATE RGB COLOR",
                style = MaterialTheme.typography.labelLarge.copy(
                    color = Color.White
                )
            )
        }

        // 6. View to display the color
        Box(
            modifier = Modifier
                .size(100.dp)
                .background(displayedColor)
        )

        // 7. Display RGB color value
        Text(
            text = "RGB: $rgbString",
            fontSize = 18.sp,
            style = MaterialTheme.typography.labelLarge
        )
    }
}

// Helper composable for the text input fields
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ColorChannelInput(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    isError: Boolean,
    errorMessage: String?
) {
    Column {
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            label = { Text(label) },
            singleLine = true,
            keyboardOptions = KeyboardOptions(
                capitalization = KeyboardCapitalization.Characters, // Suggests uppercase
                keyboardType = KeyboardType.Text // Allows hex characters
            ),
            isError = isError,
            modifier = Modifier.fillMaxWidth()
        )
        if (isError && errorMessage != null) {
            Text(
                text = errorMessage,
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier.padding(start = 16.dp)
            )
        }
    }
}

// Helper function to validate hex input
fun isValidHexChannel(hex: String): Boolean {
    if (hex.length != 2) return false
    return hex.matches(Regex("[0-9a-fA-F]{2}"))
}


@Preview(showBackground = true)
@Composable
fun ColorCreatorScreenPreview() {
    MyApplicationTheme {
        ColorCreatorScreen()
    }
}
