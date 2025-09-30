package com.example.a501hw3_1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            // A standard theme wrapper for Material Design components
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    // Call the main screen composable
                    WeightedLayoutScreen()
                }
            }
        }
    }
}

/**
 * This is the main screen composable that builds the required layout.
 */
@Composable
fun WeightedLayoutScreen() {
    // 1. A Row to split the screen horizontally.
    Row(modifier = Modifier.fillMaxSize()) {

        // 2. The first section, taking up 25% of the width.
        // We use weight(0.25f) which is equivalent to 25%.
        Box(
            modifier = Modifier
                .weight(0.25f) // Takes 25% of the available width
                .fillMaxHeight() // Fills the height of the parent Row
                .background(Color(0xFF0D47A1)), // Dark Blue
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "25% Width",
                color = Color.White,
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp
            )
        }

        // We use weight(0.75f) which is equivalent to 75%.
        Column(
            modifier = Modifier
                .weight(0.75f) // Takes 75% of the available width
                .fillMaxHeight()
        ) {
            // 4. Inside the 75% section, a Column with 3 weighted children.
            // The total weight is 2 + 3 + 5 = 10.
            // Child 1 gets 2/10 (20%) of the height.
            // Child 2 gets 3/10 (30%) of the height.
            // Child 3 gets 5/10 (50%) of the height.

            WeightedColumnChild(
                text = "Weight 2",
                modifier = Modifier.weight(2f),
                backgroundColor = Color(0xFF880E4F) // Maroon
            )

            WeightedColumnChild(
                text = "Weight 3",
                modifier = Modifier.weight(3f),
                backgroundColor = Color(0xFFFFD600), // Yellow
                textColor = Color.Black
            )

            WeightedColumnChild(
                text = "Weight 5",
                modifier = Modifier.weight(5f),
                backgroundColor = Color(0xFF64DD17), // Bright Green
                textColor = Color.Black
            )
        }
    }
}

/**
 * A reusable composable for the children inside the weighted Column.
 * It's a simple Box that fills the width and centers its text.
 */
@Composable
fun WeightedColumnChild(
    text: String,
    modifier: Modifier = Modifier,
    backgroundColor: Color,
    textColor: Color = Color.White
) {
    Box(
        // The modifier passed in will contain the .weight()
        modifier = modifier
            .fillMaxWidth() // Fills the width of the parent Column
            .background(backgroundColor)
            .padding(8.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            color = textColor,
            fontWeight = FontWeight.Bold,
            fontSize = 16.sp,
            textAlign = TextAlign.Center
        )
    }
}


/**
 * A preview function to see the layout in Android Studio's design view.
 */
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun DefaultPreview() {
    MaterialTheme {
        WeightedLayoutScreen()
    }
}

