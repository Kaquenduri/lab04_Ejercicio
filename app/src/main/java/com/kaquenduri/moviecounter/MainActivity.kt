package com.kaquenduri.moviecounter

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.absolutePadding
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.paddingFromBaseline
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.google.accompanist.systemuicontroller.rememberSystemUiController
import com.kaquenduri.moviecounter.ui.theme.MovieCounterTheme



class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MovieCounterTheme {
                    InterfazMovil()
            }
        }
    }
}



@Composable
fun InterfazMovil(modifier: Modifier = Modifier) {
    val systemUiController = rememberSystemUiController()
    var numeroCultivos by rememberSaveable { mutableStateOf(0) }
    SideEffect {
        systemUiController.setStatusBarColor(
            color = Color(0xFF2A6B69),
            darkIcons = true           // true = íconos oscuros, false = íconos claros
        )
        systemUiController.setNavigationBarColor(
            color = Color(0xFF000000),
            darkIcons = false
        )
    }
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.verticalScroll(rememberScrollState())
            .padding(WindowInsets.systemBars.asPaddingValues())
    ){
        //Titulo
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(171, 194, 193))
                .padding(16.dp)

        )
        {
            Text(
                text = "Tus cultivos = $numeroCultivos",
                modifier = Modifier.align(Alignment.Center),
                fontSize = 18.sp
            )
        }

        Spacer(modifier = Modifier.height(16.dp))
        
        Button(onClick = { numeroCultivos++ },
            colors = ButtonDefaults.buttonColors(Color(8,142,146))
        ) {
            Text(
                "+ Agregar un nuevo cultivo",
                color = Color.White)
        }

        //Contenido
        Column(
            modifier = modifier.padding(16.dp)
                    .background(Color(242, 250,250))
                    ,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            //Cultivos
            CartaCultivo("Tomates",R.drawable.imagen_tomates)
            Spacer(modifier = Modifier.height(16.dp))
            CartaCultivo("Fresas", R.drawable.imagen_fresas)
        }
    }

}

@Composable
fun CartaCultivo(titulo : String, imagen_url : Int) {
    Box(
        modifier = Modifier.background(Color.White)
            .border(0.5.dp, Color.Black, shape = RoundedCornerShape(8.dp))
            .absolutePadding(left = 20.dp, right = 20.dp, top = 15.dp, bottom = 15.dp )

    )
    {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        )
        {
            Text(
                text = "Area de $titulo"
            )

            Spacer (modifier = Modifier.height(16.dp))

            Image(
                painter = painterResource(id = imagen_url),
                contentDescription = "Imagen de cultivo",
                modifier = Modifier
                    .clip(RoundedCornerShape(10.dp))
                    .border(0.5.dp, Color.Black, shape = RoundedCornerShape(10.dp))
                    .size(150.dp),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = {},
                colors = ButtonDefaults.buttonColors(Color(142,71,8))
            ) {
                Text(
                    "Presionar AQUI para ver ",
                    color = Color.White)
            }
        }

    }
}

@Preview(showBackground = true)
@Composable
fun PreviewMovieCounter() {
    InterfazMovil()
}
