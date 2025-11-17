package com.example.hellocompose1

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.hellocompose1.ui.theme.HelloCompose1Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {

            //bungkus dg kolom
            Column(modifier = Modifier.fillMaxSize()) {
                CountView(
                    modifier = Modifier
                        .weight(1f)
                        .padding(16.dp)

                )
            }
        }
    }

    @Composable
    fun CountView(modifier: Modifier) {

        //bikin state
        var count by rememberSaveable { mutableStateOf(0) }
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {

            // Box Count
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .background(Color.Yellow),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Count: $count",
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Row Button
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Button(
                    onClick = {
                        val ctx = null
                        Toast.makeText(
                            ctx,
                            "Count ${count}",
                            Toast.LENGTH_SHORT
                        ).show()
                    },
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        text = "Toast",
                        fontSize = 16.sp
                    )
                }

                Button(
                    onClick = { count++ },
                    modifier = Modifier.weight(1f)
                ) {
                    Text(text = "Toast", fontSize = 16.sp)
                }
            }
        }
    }

    @Composable
    fun HelloWorld() {
        val number = 3
        if (number < 5) {
            Text(text = "Nilainya jelek", fontSize = 24.sp)
        } else {
            Text(text = "Nilainya Bagus", fontSize = 24.sp)
        }
    }

    @Preview(showBackground = true)
    @Composable
    fun CountViewPreview() {
        CountView(modifier = Modifier)
    }
}
