package com.leafvibe.leaftechnologie
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
class MainActivity : ComponentActivity() { override fun onCreate(savedInstanceState: Bundle?) { super.onCreate(savedInstanceState); setContent { Home() } } }
@OptIn(ExperimentalMaterial3Api::class)
@Composable private fun Home() {
 val topics=listOf("Informatique et programmation", "Électronique", "Robotique", "Matériaux et fabrication", "Énergie et systèmes", "Innovation et numérique")
 var query by remember { mutableStateOf("") }; var selected by remember { mutableStateOf<String?>(null) }; var tab by remember { mutableStateOf("Bibliothèque") }
 val filtered=topics.filter{it.contains(query,true)}
 MaterialTheme(colorScheme=lightColorScheme(primary=Color(0xFF397E9A))) {
 Scaffold(topBar={TopAppBar(title={Text("LeafTechnologie")})}) { p ->
 LazyColumn(Modifier.fillMaxSize().padding(p).padding(16.dp),verticalArrangement=Arrangement.spacedBy(12.dp)) {
 item { Text("Comprendre la technologie et apprendre à fabriquer",style=MaterialTheme.typography.titleLarge); Text("Informatique, sciences de l'ingénieur, outils, systèmes, méthodes et projets pratiques.") }
 item { Row(horizontalArrangement=Arrangement.spacedBy(8.dp)) { listOf("Bibliothèque","Fiches","Projets","Progression").forEach { t -> FilterChip(selected=tab==t,onClick={tab=t},label={Text(t)}) } } }
 item { OutlinedTextField(query,{query=it},Modifier.fillMaxWidth(),label={Text("Rechercher en technologie")},singleLine=true) }
 if(tab=="Projets") item { Text("Ateliers guidés et projets pratiques : parcours à intégrer dans les prochaines versions.") } else if(tab=="Progression") item { Text("Suivi des compétences, projets terminés et notions à revoir.") } else items(filtered) { topic -> ElevatedCard(onClick={selected=topic},modifier=Modifier.fillMaxWidth()) { Column(Modifier.padding(14.dp)) { Text(topic,style=MaterialTheme.typography.titleMedium); Text("Explorer les fiches et projets →") } } }
 selected?.let { topic -> item { ElevatedCard { Column(Modifier.padding(14.dp),verticalArrangement=Arrangement.spacedBy(8.dp)) { Text(topic,style=MaterialTheme.typography.titleLarge); Text("Fiche : principes, schémas, composants, sécurité, exemples, exercices et projet pratique."); OutlinedButton(onClick={selected=null}) { Text("Retour") } } } } }
 }
 }
 }
}
