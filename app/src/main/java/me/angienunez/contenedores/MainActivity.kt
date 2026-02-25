package me.angienunez.contenedores

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import me.angienunez.contenedores.ui.theme.ContenedoresTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {

        }
    }
}

@Preview(showSystemUi = true)
@Composable
fun ContentScreen() {
    Column(
        modifier = Modifier
            .background(Color.LightGray)
            .padding(30.dp)
            .fillMaxSize(),
        verticalArrangement = Arrangement.SpaceBetween,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            modifier = Modifier
                .background(Color.DarkGray)
                .fillMaxWidth()
                .padding(30.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "inicio", modifier =
                    Modifier
                        .background(Color.Yellow)
                        .padding(8.dp)
            )
            Text(
                text = "perfil", modifier =
                    Modifier
                        .background(Color.Blue)
                        .padding(8.dp)
            )
            Text(
                text = "configuracion", modifier =
                    Modifier
                        .background(Color.Red)
                        .padding(8.dp)
            )
        }
        Text(
            text = "Encabezado", modifier =
                Modifier
                    .background(Color.Yellow)
                    .padding(8.dp)
        )
        Text(
            text = "Campo", modifier =
                Modifier
                    .background(Color.Blue)
                    .padding(8.dp)
        )
        Text(
            text = "Footier", modifier =
                Modifier
                    .background(Color.Red)
                    .padding(8.dp)
        )
    }

}

@Preview(showSystemUi = true)
@Composable
fun Check() {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        val painter = painterResource(R.drawable.ejercicio)


        Row() {
            Image(
                painter = painter,
                contentDescription = "f1",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .width(width = 200.dp)
                    .height(200.dp)
                    .clip(CircleShape)
                    .fillMaxWidth(),

                )

        }

        Text(
            text = "All task complete!", modifier =
                Modifier
                    .padding(8.dp), fontWeight = FontWeight.Bold)
        Text(
            text = "Nice Work!", modifier =
                Modifier
                    .padding(8.dp))
    }
}