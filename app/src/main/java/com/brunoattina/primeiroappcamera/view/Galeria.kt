package com.brunoattina.primeiroappcamera.view

import android.graphics.BitmapFactory
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import java.io.File

@Composable
fun Galeria(navController: NavController) {
    val context = LocalContext.current

    // Lista de arquivos do diretório de imagens
    var imagens by remember { mutableStateOf(listOf<File>()) }

    LaunchedEffect(Unit) {
        val dir = File(context.externalMediaDirs.first(), "minhas_fotos")
        if (dir.exists()) {
            imagens = dir.listFiles()?.toList() ?: emptyList()
        }
    }

    Column() {
        Button(
            onClick = { navController.navigate("Camera")},
            modifier = Modifier.padding(start = 10.dp,top = 30.dp)
        ) {
            Text("🔙", fontSize = 24.sp)
        }
        LazyColumn(modifier = Modifier.fillMaxSize().padding(top = 15.dp)) {
            items(imagens) { file ->
                val bitmap = BitmapFactory.decodeFile(file.absolutePath)
                bitmap?.let {
                    Image(
                        bitmap = it.asImageBitmap(),
                        contentDescription = "Foto",
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(200.dp)
                            .padding(8.dp)
                    )
                }
            }
        }
    }
}