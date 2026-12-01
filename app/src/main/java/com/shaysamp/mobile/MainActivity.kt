package com.shaysamp.mobile

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.DocumentsContract
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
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
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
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
    val coroutineScope = rememberCoroutineScope()
    val servers = remember { mutableStateListOf<SampServer>().apply { addAll(loadServers(context)) } }
    val nativeStatus = remember {
        runCatching { NativeClientBridge.nativeBuildStatus() }
            .getOrElse { "Núcleo nativo indisponível nesta compilação." }
    }
    var gameFolderUri by rememberSaveable {
        mutableStateOf(context.getSharedPreferences("samp_shay", Context.MODE_PRIVATE).getString("game_folder_uri", null))
    }
    var gameFolderStatus by rememberSaveable {
        mutableStateOf(if (gameFolderUri == null) "Selecione a pasta onde você guardou os arquivos do GTA." else "Pasta selecionada. Toque em verificar para analisar os arquivos.")
    }
    var showAddDialog by rememberSaveable { mutableStateOf(false) }
    var isCheckingGameFolder by rememberSaveable { mutableStateOf(false) }
    val folderPicker = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocumentTree()) { uri ->
        if (uri != null) {
            val permission = runCatching {
                context.contentResolver.takePersistableUriPermission(uri, Intent.FLAG_GRANT_READ_URI_PERMISSION)
            }
            if (permission.isSuccess) {
                gameFolderUri = uri.toString()
                context.getSharedPreferences("samp_shay", Context.MODE_PRIVATE).edit()
                    .putString("game_folder_uri", uri.toString()).apply()
                gameFolderStatus = "Pasta selecionada. Toque em verificar para analisar os arquivos."
            } else {
                gameFolderStatus = "O Android não permitiu manter o acesso a essa pasta. Escolha outra pasta ou tente novamente."
            }
        }
    }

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
            Surface(Modifier.fillMaxWidth(), color = Panel, shape = RoundedCornerShape(18.dp)) {
                Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text("ARQUIVOS DO GTA 2.10", color = Accent, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                    Text("Escolha uma pasta com os arquivos de uma cópia legítima do jogo. A seleção fica no aparelho; nenhum arquivo é enviado.", color = Muted, fontSize = 13.sp, lineHeight = 18.sp)
                    Text(gameFolderStatus, color = Color.White, fontSize = 12.sp, lineHeight = 17.sp)
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Button(onClick = { folderPicker.launch(null) }, colors = ButtonDefaults.buttonColors(containerColor = Accent)) {
                            Text(if (gameFolderUri == null) "ESCOLHER PASTA" else "TROCAR PASTA", color = Color(0xFF10170B), fontWeight = FontWeight.Bold)
                        }
                        if (gameFolderUri != null) {
                            OutlinedButton(
                                enabled = !isCheckingGameFolder,
                                onClick = {
                                    val selectedUri = gameFolderUri?.let(Uri::parse) ?: return@OutlinedButton
                                    coroutineScope.launch {
                                        isCheckingGameFolder = true
                                        gameFolderStatus = "Verificando arquivos..."
                                        try {
                                            gameFolderStatus = withContext(Dispatchers.IO) {
                                                inspectGameFolder(context, selectedUri)
                                            }
                                        } finally {
                                            isCheckingGameFolder = false
                                        }
                                    }
                                }
                            ) { Text(if (isCheckingGameFolder) "VERIFICANDO..." else "VERIFICAR") }
                        }
                    }
                }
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


private fun inspectGameFolder(context: Context, treeUri: Uri): String {
    return runCatching {
        val resolver = context.contentResolver
        val pending = ArrayDeque<Pair<String, Int>>()
        val visitedIds = hashSetOf<String>()
        val files = linkedMapOf<String, Pair<String, Uri>>()
        pending.add(DocumentsContract.getTreeDocumentId(treeUri) to 0)
        var visited = 0
        var truncated = false

        while (pending.isNotEmpty()) {
            val (parentId, depth) = pending.removeFirst()
            if (!visitedIds.add(parentId)) continue
            val childrenUri = DocumentsContract.buildChildDocumentsUriUsingTree(treeUri, parentId)
            resolver.query(
                childrenUri,
                arrayOf(
                    DocumentsContract.Document.COLUMN_DOCUMENT_ID,
                    DocumentsContract.Document.COLUMN_DISPLAY_NAME,
                    DocumentsContract.Document.COLUMN_MIME_TYPE
                ),
                null, null, null
            )?.use { cursor ->
                val idColumn = cursor.getColumnIndexOrThrow(DocumentsContract.Document.COLUMN_DOCUMENT_ID)
                val nameColumn = cursor.getColumnIndexOrThrow(DocumentsContract.Document.COLUMN_DISPLAY_NAME)
                val typeColumn = cursor.getColumnIndexOrThrow(DocumentsContract.Document.COLUMN_MIME_TYPE)
                while (cursor.moveToNext()) {
                    if (visited >= 3000) {
                        truncated = true
                        break
                    }
                    visited++
                    val id = cursor.getString(idColumn) ?: continue
                    val name = cursor.getString(nameColumn)?.trim().orEmpty()
                    if (name.isEmpty()) continue
                    val mime = cursor.getString(typeColumn)
                    if (mime == DocumentsContract.Document.MIME_TYPE_DIR) {
                        if (depth < 6) pending.add(id to (depth + 1))
                    } else {
                        val key = name.lowercase()
                        if (key == "libgtasa.so" || key == "libscand.so" ||
                            key == "libopenal64.so" || key == "libopenal.so" ||
                            key == "gta_sa.set" || key == "default.dat" ||
                            key == "gta.dat" || key == "handling.cfg" ||
                            key == "gta3.img" ||
                            key.matches(Regex("main\\.[0-9]+\\.com\\.rockstargames\\.gtasa\\.obb"))
                        ) {
                            files.putIfAbsent(key, name to DocumentsContract.buildDocumentUriUsingTree(treeUri, id))
                        }
                    }
                }
            }
        }

        fun describeElf(file: Pair<String, Uri>?): String {
            if (file == null) return "não encontrado"
            val header = ByteArray(20)
            val bytesRead = resolver.openInputStream(file.second)?.use { stream ->
                var total = 0
                while (total < header.size) {
                    val count = stream.read(header, total, header.size - total)
                    if (count <= 0) break
                    total += count
                }
                total
            } ?: 0
            if (bytesRead < header.size ||
                header[0] != 0x7f.toByte() || header[1] != 'E'.code.toByte() ||
                header[2] != 'L'.code.toByte() || header[3] != 'F'.code.toByte()
            ) return "encontrado, mas cabeçalho ELF inválido ou ilegível"
            val elfClass = header[4].toInt() and 0xff
            val byteOrder = header[5].toInt() and 0xff
            if (byteOrder != 1) return "ELF encontrado com formato de bytes não suportado"
            val machine = (header[18].toInt() and 0xff) or
                ((header[19].toInt() and 0xff) shl 8)
            return when {
                elfClass == 1 && machine == 40 -> "ELF ARM32"
                elfClass == 2 && machine == 183 -> "ELF ARM64"
                else -> "ELF encontrado, arquitetura não reconhecida (classe=" + elfClass + ", máquina=" + machine + ")"
            }
        }

        val gta = files["libgtasa.so"]
        val companionNames = listOf("libscand.so", "libopenal64.so", "libopenal.so")
        val companions = companionNames.mapNotNull { name ->
            files[name]?.let { file -> file.first to describeElf(file) }
        }
        val obb = files.values.firstOrNull {
            it.first.matches(Regex("main\\.[0-9]+\\.com\\.rockstargames\\.gtasa\\.obb", RegexOption.IGNORE_CASE))
        }?.first
        val dataFiles = listOf("default.dat", "gta.dat", "handling.cfg", "gta3.img")
            .filter { files.containsKey(it) }

        buildString {
            append("Análise preliminar: " + visited + " itens examinados")
            if (truncated || pending.isNotEmpty()) append(" (limite de busca atingido)")
            append("\nlibGTASA.so: " + describeElf(gta))
            append("\nBibliotecas auxiliares e arquitetura: ")
            append(
                if (companions.isEmpty()) "nenhuma das bibliotecas conhecidas"
                else companions.joinToString(", ") { (name, architecture) -> "$name ($architecture)" }
            )
            append("\nOBB: " + (obb ?: "não encontrado"))
            append("\nArquivos de dados soltos: ")
            append(if (dataFiles.isEmpty()) "nenhum dos nomes conhecidos" else dataFiles.joinToString(", "))
            append("\n")
            append(if (gta == null) {
                "Não encontrei libGTASA.so. Confira se selecionou a pasta correta ou uma pasta extraída do APK."
            } else {
                "O cabeçalho e a arquitetura foram verificados para libGTASA.so e para as bibliotecas auxiliares listadas. Isso não confirma GTA 2.10, integridade, dependências ou inicialização do motor."
            })
            append("\nNenhum arquivo foi enviado; somente os primeiros 20 bytes de cada biblioteca verificada foram lidos.")
        }
    }.getOrElse { "Não consegui verificar essa pasta: " + (it.message ?: "acesso indisponível") + ". Confira a permissão e tente selecionar novamente." }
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
