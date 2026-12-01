package com.shaysamp.mobile

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Background = Color(0xFF090D0B)
private val Panel = Color(0xFF151D19)
private val Accent = Color(0xFF9BEA45)
private val Muted = Color(0xFF9AA79E)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme(colorScheme = darkColorScheme(
                background = Background,
                surface = Panel,
                primary = Accent,
                onPrimary = Color(0xFF10170B),
                onBackground = Color.White,
                onSurface = Color.White
            )) {
                SampShayHome()
            }
        }
    }
}

@Composable
private fun SampShayHome() {
    Surface(modifier = Modifier.fillMaxSize(), color = Background) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 22.dp, vertical = 28.dp),
            verticalArrangement = Arrangement.spacedBy(22.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text("SAMP", color = Color.White, fontSize = 30.sp, fontWeight = FontWeight.Black)
                    Text("SHAY  /  MOBILE", color = Accent, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                }
                Text("BETA 0.1", color = Muted, fontSize = 11.sp, fontWeight = FontWeight.Bold)
            }

            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("Seu próximo destino", color = Color.White, fontSize = 25.sp, fontWeight = FontWeight.Bold)
                Text("Entre na comunidade e encontre seu servidor.", color = Muted, fontSize = 14.sp)
            }

            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                color = Panel
            ) {
                Column(modifier = Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
                    Text("SERVIDORES", color = Accent, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                    Text("Sua lista começa aqui", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                    Text(
                        "Ainda não há servidores cadastrados. Adicione um endereço IP e uma porta para começar.",
                        color = Muted,
                        fontSize = 14.sp,
                        lineHeight = 20.sp
                    )
                    Button(
                        onClick = { },
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(containerColor = Accent),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Text("ADICIONAR SERVIDOR", fontWeight = FontWeight.Bold)
                    }
                }
            }

            Text("ACESSO RÁPIDO", color = Muted, fontSize = 11.sp, fontWeight = FontWeight.Bold)
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.fillMaxWidth()) {
                QuickTile("Favoritos", "Seus servidores", Modifier.weight(1f))
                QuickTile("Conexão", "IP e porta", Modifier.weight(1f))
            }

            Spacer(modifier = Modifier.weight(1f))
            Text(
                "O launcher está em construção. A conexão multiplayer será adicionada após a validação do cliente e do protocolo.",
                color = Muted,
                fontSize = 11.sp,
                lineHeight = 16.sp
            )
        }
    }
}

@Composable
private fun QuickTile(title: String, subtitle: String, modifier: Modifier = Modifier) {
    Surface(modifier = modifier, color = Panel, shape = RoundedCornerShape(18.dp)) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Text(title, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 15.sp)
            Text(subtitle, color = Muted, fontSize = 12.sp)
        }
    }
}
