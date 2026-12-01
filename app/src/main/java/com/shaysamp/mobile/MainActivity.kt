package com.shaysamp.mobile

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.json.JSONArray
import org.json.JSONObject

private val Background = Color(0xFF090D0B)
private val Panel = Color(0xFF151D19)
private val Accent = Color(0xFF9BEA45)
private val Muted = Color(0xFF9AA79E)

private data class SampServer(val name: String, val address: String, val port: Int, val nickname: String)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme(colorScheme = darkColorScheme(
                background = Background, surface = Panel, primary = Accent,
                onPrimary = Color(0xFF10170B), onBackground = Color.White, onSurface = Color.White
            )) { SampShayHome() }
        }
    }
}

@Composable
private fun SampShayHome() {
    val context = LocalContext.current
    val servers = remember { mutableStateListOf<SampServer>().apply { addAll(loadServers(context)) } }
    val nativeStatus = remember {
        runCatching { NativeClientBridge.nativeBuildStatus() }
            .getOrElse { "Núcleo nativo indisponível nesta compilação." }
    }
    var showAddDialog by rememberSaveable { mutableStateOf(false) }

    Surface(Modifier.fillMaxSize(), color = Background) {
        Column(
            Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal = 22.dp, vertical = 28.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Column {
                    Text("SAMP", color = Color.White, fontSize = 30.sp, fontWeight = FontWeight.Black)
                    Text("SHAY  /  MOBILE", color = Accent, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                }
                Text("BETA 0.1", color = Muted, fontSize = 11.sp, fontWeight = FontWeight.Bold)
            }
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("Seu próximo destino", color = Color.White, fontSize = 25.sp, fontWeight = FontWeight.Bold)
                Text("Guarde seus servidores e acesse os dados rapidamente.", color = Muted, fontSize = 14.sp)
            }
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Text("SEUS SERVIDORES (" + servers.size + ")", color = Accent, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                TextButton(onClick = { showAddDialog = true }) { Text("＋ ADICIONAR", color = Accent, fontWeight = FontWeight.Bold) }
            }
            if (servers.isEmpty()) {
                Surface(Modifier.fillMaxWidth(), shape = RoundedCornerShape(20.dp), color = Panel) {
                    Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        Text("Sua lista começa aqui", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                        Text("Adicione nome, endereço, porta e nickname para guardar um servidor neste celular.", color = Muted, fontSize = 14.sp, lineHeight = 20.sp)
                        Button(
                            onClick = { showAddDialog = true }, modifier = Modifier.fillMaxWidth(),
                            colors = ButtonDefaults.buttonColors(containerColor = Accent), shape = RoundedCornerShape(14.dp)
                        ) { Text("ADICIONAR SERVIDOR", fontWeight = FontWeight.Bold) }
                    }
                }
            } else {
                servers.forEachIndexed { index, server ->
                    ServerCard(server) {
                        servers.removeAt(index)
                        saveServers(context, servers)
                    }
                }
            }
            Spacer(Modifier.height(8.dp))
            Text(
                "Os servidores ficam salvos apenas neste aparelho. A conexão multiplayer ainda está em desenvolvimento.",
                color = Muted, fontSize = 11.sp, lineHeight = 16.sp
            )
            Text(
                nativeStatus,
                color = Muted, fontSize = 10.sp, lineHeight = 14.sp
            )
        }
    }

    if (showAddDialog) {
        AddServerDialog(
            onDismiss = { showAddDialog = false },
            onSave = { server ->
                servers.add(server)
                saveServers(context, servers)
                showAddDialog = false
            }
        )
    }
}

@Composable
private fun ServerCard(server: SampServer, onDelete: () -> Unit) {
    Surface(Modifier.fillMaxWidth(), color = Panel, shape = RoundedCornerShape(18.dp)) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Text(server.name, color = Color.White, fontSize = 17.sp, fontWeight = FontWeight.Bold)
            Text(server.address + ":" + server.port, color = Accent, fontSize = 14.sp)
            Text("Nickname: " + server.nickname, color = Muted, fontSize = 12.sp)
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                TextButton(onClick = onDelete) { Text("REMOVER", color = Muted) }
            }
        }
    }
}

@Composable
private fun AddServerDialog(onDismiss: () -> Unit, onSave: (SampServer) -> Unit) {
    var name by rememberSaveable { mutableStateOf("") }
    var address by rememberSaveable { mutableStateOf("") }
    var port by rememberSaveable { mutableStateOf("7777") }
    var nickname by rememberSaveable { mutableStateOf("") }
    val validPort = port.toIntOrNull()?.let { it in 1..65535 } == true
    val canSave = name.isNotBlank() && address.isNotBlank() && validPort && nickname.isNotBlank()

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Adicionar servidor") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(name, { name = it }, label = { Text("Nome do servidor") }, singleLine = true)
                OutlinedTextField(address, { address = it }, label = { Text("IP ou endereço") }, singleLine = true)
                OutlinedTextField(
                    port, { port = it.filter(Char::isDigit).take(5) },
                    label = { Text("Porta") }, singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    isError = port.isNotEmpty() && !validPort
                )
                OutlinedTextField(nickname, { nickname = it }, label = { Text("Seu nickname") }, singleLine = true)
            }
        },
        confirmButton = {
            TextButton(enabled = canSave, onClick = {
                onSave(SampServer(name.trim(), address.trim(), port.toInt(), nickname.trim()))
            }) { Text("SALVAR", color = Accent) }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text("CANCELAR") } }
    )
}

private fun loadServers(context: Context): List<SampServer> {
    val raw = context.getSharedPreferences("samp_shay", Context.MODE_PRIVATE).getString("servers", "[]") ?: "[]"
    return runCatching {
        val array = JSONArray(raw)
        (0 until array.length()).mapNotNull { index ->
            val item = array.optJSONObject(index) ?: return@mapNotNull null
            val port = item.optInt("port", -1)
            if (port !in 1..65535) return@mapNotNull null
            SampServer(item.optString("name"), item.optString("address"), port, item.optString("nickname"))
                .takeIf { it.name.isNotBlank() && it.address.isNotBlank() && it.nickname.isNotBlank() }
        }
    }.getOrDefault(emptyList())
}

private fun saveServers(context: Context, servers: List<SampServer>) {
    val array = JSONArray()
    servers.forEach { server ->
        array.put(JSONObject().apply {
            put("name", server.name)
            put("address", server.address)
            put("port", server.port)
            put("nickname", server.nickname)
        })
    }
    context.getSharedPreferences("samp_shay", Context.MODE_PRIVATE).edit()
        .putString("servers", array.toString()).apply()
}
