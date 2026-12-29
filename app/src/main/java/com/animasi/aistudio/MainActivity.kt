package com.animasi.aistudio

import android.os.Bundle
import android.speech.tts.TextToSpeech
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Movie
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.RecordVoiceOver
import androidx.compose.material.icons.filled.TextSnippet
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import java.util.Locale

class MainActivity : ComponentActivity() {
    private var tts: TextToSpeech? = null
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        tts = TextToSpeech(this) { status ->
            if (status == TextToSpeech.SUCCESS) tts?.language = Locale("id", "ID")
        }
        setContent { MaterialTheme { StudioScreen(onSpeak = { text ->
            tts?.speak(text, TextToSpeech.QUEUE_FLUSH, null, "animasi_preview")
        }) } }
    }
    override fun onDestroy() { tts?.stop(); tts?.shutdown(); super.onDestroy() }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StudioScreen(onSpeak: (String) -> Unit) {
    val context = LocalContext.current
    val preferences = remember { context.getSharedPreferences("animasi_ai_studio", android.content.Context.MODE_PRIVATE) }
    var script by remember {
        mutableStateOf(preferences.getString("script", "NAYA: Hari ini aku menemukan sebuah kotak misterius.\nARGA: Apa isi kotak itu?\n\nNAYA: Ayo kita cari tahu bersama!") ?: "")
    }
    var projectName by remember {
        mutableStateOf(preferences.getString("project_name", "Film Animasi Baru") ?: "Film Animasi Baru")
    }
    var savedNotice by remember { mutableStateOf("Proyek tersimpan di perangkat") }
    val scenes = remember(script) { script.split(Regex("\\n\\s*\\n")).map { it.trim() }.filter { it.isNotBlank() } }
    Scaffold(topBar = { TopAppBar(title = { Text("Animasi AI Studio", fontWeight = FontWeight.Bold) }) }) { padding ->
        LazyColumn(modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
            item {
                Card(shape = RoundedCornerShape(22.dp), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)) {
                    Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("CERITAMU, JADI FILM!", style = MaterialTheme.typography.labelMedium)
                        Text("Studio animasi dalam genggaman", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                        Text("Tulis naskah, susun adegan, lalu siapkan karakter dan suara.")
                    }
                }
            }
            item {
                OutlinedTextField(
                    value = projectName,
                    onValueChange = {
                        projectName = it
                        preferences.edit().putString("project_name", it).apply()
                        savedNotice = "Perubahan nama tersimpan"
                    },
                    label = { Text("Nama proyek") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )
                Text(savedNotice, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
            }
            item {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    FeatureChip(Icons.Default.TextSnippet, "Naskah")
                    FeatureChip(Icons.Default.Person, "Karakter 3D")
                    FeatureChip(Icons.Default.RecordVoiceOver, "Suara")
                }
            }
            item {
                Text("Naskah cerita", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                OutlinedTextField(
                    value = script,
                    onValueChange = {
                        script = it
                        preferences.edit().putString("script", it).apply()
                        savedNotice = "Naskah tersimpan otomatis"
                    },
                    modifier = Modifier.fillMaxWidth().heightIn(min = 190.dp),
                    placeholder = { Text("Tulis dialog dan narasi di sini...") }
                )
                Text("${script.length} karakter • ${scenes.size} adegan", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.primary)
                Text("Pisahkan adegan dengan satu baris kosong. Awali dialog dengan nama tokoh.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            item {
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text("Daftar adegan", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                    Text("${scenes.size} scene", color = MaterialTheme.colorScheme.primary)
                }
            }
            items(scenes.withIndex().toList()) { (index, scene) ->
                Card {
                    Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("SCENE ${index + 1}", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                        Text(scene)
                        OutlinedButton(onClick = { onSpeak(scene) }) { Icon(Icons.Default.RecordVoiceOver, null); Spacer(Modifier.width(6.dp)); Text("Dengarkan contoh suara") }
                    }
                }
            }
            item {
                Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)) {
                    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Icon(Icons.Default.Movie, contentDescription = null)
                        Text("Status pembangunan versi 0.2", fontWeight = FontWeight.Bold)
                        Text("✓ Editor naskah dan pemisahan adegan")
                        Text("✓ Penyimpanan otomatis di HP")
                        Text("✓ Pratinjau suara Android")
                        Text("◷ Karakter 3D, gerakan, sinkronisasi bibir, timeline, dan ekspor MP4 masih dalam tahap pembangunan.")
                    }
                }
            }
        }
    }
}

@Composable
fun FeatureChip(icon: androidx.compose.ui.graphics.vector.ImageVector, label: String) {
    AssistChip(onClick = {}, label = { Text(label) }, leadingIcon = { Icon(icon, contentDescription = null) })
}
