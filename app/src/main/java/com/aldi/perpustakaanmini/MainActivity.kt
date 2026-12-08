package com.aldi.perpustakaanmini

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.aldi.perpustakaanmini.ui.ReviewComposeScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                ReviewComposeScreen()
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
fun PreviewApp() {
    MaterialTheme {
        ReviewComposeScreen()
    }
}
