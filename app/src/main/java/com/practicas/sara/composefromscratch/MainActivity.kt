package com.practicas.sara.composefromscratch

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.practicas.sara.composefromscratch.ui.theme.ComposeFromScratchTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.TextButton
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.FilledTonalButton
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Card
import androidx.compose.foundation.layout.padding
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.Image
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Checkbox
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ComposeFromScratchTheme {
                var selectedItem by remember { mutableIntStateOf(0) }
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    bottomBar = {
                        BottomBar(
                            selectedItem = selectedItem,
                            onItemSelected = { selectedItem = it }
                        )
                    }
                ) { innerPadding ->

                    Box(modifier = Modifier.padding(innerPadding)) {
                        when (selectedItem) {
                            0 -> Screen1()
                            1 -> Screen2()
                            2 -> Screen3()
                        }
                    }
                }
            }
        }
    }


    @Composable
    fun Greeting(name: String, modifier: Modifier = Modifier) {
        Text(
            text = "Hello $name!",
            modifier = modifier
        )
    }

    @Preview(showBackground = true)
    @Composable
    fun GreetingPreview() {
        ComposeFromScratchTheme {
            Greeting("Android")
        }
    }

    @Composable
    fun BottomBar(
        selectedItem: Int,
        onItemSelected: (Int) -> Unit
    ) {
        NavigationBar {

            for (index in 0..2) {

                NavigationBarItem(
                    selected = selectedItem == index,
                    onClick = { onItemSelected(index) },
                    icon = {
                        Text(text = "${index + 1}")
                    },
                    label = {
                        Text(text = "Screen ${index + 1}")
                    }
                )
            }
        }
    }

    @Composable
    fun Screen1() {

        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Button(onClick = {}) {
                Text("Button")
            }

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedButton(onClick = {}) {
                Text("OutlinedButton")
            }

            Spacer(modifier = Modifier.height(12.dp))

            TextButton(onClick = {}) {
                Text("TextButton")
            }

            Spacer(modifier = Modifier.height(12.dp))

            ElevatedButton(onClick = {}) {
                Text("ElevatedButton")
            }

            Spacer(modifier = Modifier.height(12.dp))

            FilledTonalButton(onClick = {}) {
                Text("FilledTonalButton")
            }
        }
    }

    @Composable
    fun Screen2() {

        val elementos = listOf(
            "Elemento 1",
            "Elemento 2",
            "Elemento 3",
            "Elemento 4",
            "Elemento 5"
        )

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {

            items(elementos) { elemento ->

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                ) {

                    Text(
                        text = elemento,
                        modifier = Modifier.padding(16.dp)
                    )
                }
            }
        }
    }

    @Composable
    fun Screen3() {

        var marcado by remember { mutableStateOf(false) }
        var texto by remember { mutableStateOf("") }
        var valorSlider by remember { mutableFloatStateOf(0.5f) }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            // CHECKBOX
            Text("Checkbox")

            Checkbox(
                checked = marcado,
                onCheckedChange = { marcado = it }
            )

            // IMAGEN
            Text("Imagen")

            Image(
                painter = painterResource(id = R.drawable.imagen_ejemplo),
                contentDescription = "Imagen de ejemplo",
                modifier = Modifier.height(150.dp),
                contentScale = ContentScale.Fit
            )

            // CAMPO DE TEXTO
            Text("Campo de texto")

            OutlinedTextField(
                value = texto,
                onValueChange = { texto = it },
                label = { Text("Escribe algo") }
            )

            // SLIDER
            Text("Slider")

            Slider(
                value = valorSlider,
                onValueChange = { valorSlider = it },
                valueRange = 0f..1f
            )

            Text("Valor: $valorSlider")
        }
    }


}