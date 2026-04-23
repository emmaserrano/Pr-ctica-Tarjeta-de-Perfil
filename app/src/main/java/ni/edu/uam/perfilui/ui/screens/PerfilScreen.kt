package ni.edu.uam.perfilui.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ni.edu.uam.perfilui.R

@Composable
fun PerfilScreen() {

    // ESTADOS
    var nombre by remember { mutableStateOf("Louis Tomlinson") }

    var descripcionPerfil by remember {
        mutableStateOf("Compositor y cantante británico, conocido por One Direction. Apasionado por la música y el arte, siempre buscando nuevas formas de expresarme.")
    }

    var descripcionPost by remember {
        mutableStateOf("Nueva canción en camino 🎶✨ ¿Qué opinan del adelanto?")
    }

    // VALIDACIONES
    val nombreSeguro = nombre.ifBlank { "Usuario" }
    val descripcionPerfilSegura = descripcionPerfil.ifBlank { "Sin descripción disponible" }
    val descripcionPostSegura = descripcionPost.ifBlank { "Sin descripción del post" }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(Color(0xFF1E1E2F), Color(0xFF2C2C54))
                )
            )
            .padding(16.dp)
    ) {

        // TÍTULO
        Text(
            text = "Perfil",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White
        )

        Spacer(modifier = Modifier.height(20.dp))

        // IMAGEN PERFIL
        Box(
            modifier = Modifier.fillMaxWidth(),
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(id = R.drawable.profile),
                contentDescription = null,
                modifier = Modifier
                    .size(120.dp)
                    .clip(CircleShape)
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        // 👤 NOMBRE
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center,
            modifier = Modifier.fillMaxWidth()
        ) {
            Icon(Icons.Default.Person, contentDescription = null, tint = Color.White)
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = nombreSeguro,
                color = Color.White,
                fontSize = 22.sp,
                fontWeight = FontWeight.SemiBold
            )
        }

        Spacer(modifier = Modifier.height(10.dp))

        // DESCRIPCIÓN PERFIL (BIO)
        Text(
            text = descripcionPerfilSegura,
            color = Color.LightGray,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )

        Spacer(modifier = Modifier.height(20.dp))

        // BOTONES PERFIL
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Button(onClick = {}) {
                Icon(Icons.Default.Favorite, null)
                Spacer(modifier = Modifier.width(5.dp))
                Text("Like")
            }

            Button(onClick = {}) {
                Icon(Icons.Default.Email, null)
                Spacer(modifier = Modifier.width(5.dp))
                Text("Comentar")
            }

            Button(onClick = {}) {
                Icon(Icons.Default.Share, null)
                Spacer(modifier = Modifier.width(5.dp))
                Text("Compartir")
            }
        }

        Spacer(modifier = Modifier.height(30.dp))

        //TARJETA POST (CON DESCRIPCIÓN)
        SocialCard(
            nombre = nombreSeguro,
            descripcionPost = descripcionPostSegura
        )
    }
}

@Composable
fun SocialCard(
    nombre: String,
    descripcionPost: String
) {

    Card(
        shape = RoundedCornerShape(20.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column {

            // IMAGEN + NOMBRE
            Box {
                Image(
                    painter = painterResource(id = R.drawable.post),
                    contentDescription = null,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(180.dp)
                )

                Text(
                    text = nombre,
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(10.dp)
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            // PIE DE FOTO (POST)
            Text(
                text = descripcionPost,
                modifier = Modifier.padding(horizontal = 12.dp),
                fontSize = 14.sp
            )

            Spacer(modifier = Modifier.height(10.dp))

            // ACCIONES POST
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(10.dp),
                horizontalArrangement = Arrangement.SpaceAround
            ) {
                IconButton(onClick = {}) {
                    Icon(Icons.Outlined.FavoriteBorder, null)
                }
                IconButton(onClick = {}) {
                    Icon(Icons.Outlined.Email, null)
                }
                IconButton(onClick = {}) {
                    Icon(Icons.Outlined.Share, null)
                }
            }
        }
    }
}