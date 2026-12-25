package com.example.gyro

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PowerSettingsNew
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.gyro.ui.theme.GyroTheme

class Transfert {
    companion object {
        init {
            System.loadLibrary("native-lib");
        }

        external fun envoiValBouton(l: Int)
    }
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GyroTheme {
                Bouton()
            }
        }
    }
}

@Composable
fun FilledButtonOnClick(label : String, couleur: Color,
                        onClick: () -> Unit, modifier: Modifier = Modifier){
    Button(onClick = onClick,
        colors = ButtonDefaults.buttonColors(containerColor = couleur),
        modifier = modifier){
        Text(text = label, color = Color.Black)
    }
}

@Composable
fun Bouton(){
    Box (
        modifier = Modifier.fillMaxSize().background(Color(0xFFB3E5FC)),
        contentAlignment = Alignment.Center) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            FilledButtonOnClick(
                "Rouge",
                Color(0xFFE97A80),
                {Transfert.envoiValBouton(5)},
                Modifier.fillMaxWidth().padding(25.dp))
            FilledButtonOnClick(
                "Jaune",
                Color(0xFFFFFACD),
                {Transfert.envoiValBouton(4)},
                Modifier.fillMaxWidth().padding(25.dp))
            FilledButtonOnClick(
                "Blanc",
                Color.White,
                {Transfert.envoiValBouton(2)},
                Modifier.fillMaxWidth().padding(25.dp))
            IconButton(onClick = {Transfert.envoiValBouton(0)}) {
                Icon(
                    imageVector = Icons.Default.PowerSettingsNew,
                    contentDescription = "Eteindre",
                    modifier = Modifier.size(60.dp)
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun BoutonPreview() {
    GyroTheme {
        Bouton()
    }
}