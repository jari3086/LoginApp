package com.example.loginapp.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.loginapp.data.entity.User
import com.example.loginapp.ui.theme.DarkText
import com.example.loginapp.ui.theme.GreenPastel

@Composable
fun HomeScreen(
    users: List<User>,
    onLogout: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(GreenPastel)
    ) {
        Column(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                "Usuarios registrados",
                fontSize = 24.sp,
                color = DarkText,
                modifier = Modifier.padding(bottom = 16.dp)
            )
            LazyColumn(modifier = Modifier.weight(1f)) {
                items(users) { user ->               // 'user' es cada elemento de la lista
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp),
                        colors = CardDefaults.cardColors(containerColor = GreenPastel)
                    ) {
                        Text(
                            text = "👤 ${user.username} (${user.email})",
                            modifier = Modifier.padding(16.dp),
                            color = DarkText,
                            fontSize = 18.sp
                        )
                    }
                }
            }
            Button(
                onClick = onLogout,
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary
                )
            ) {
                Text("Cerrar sesión")
            }
        }
    }
}
