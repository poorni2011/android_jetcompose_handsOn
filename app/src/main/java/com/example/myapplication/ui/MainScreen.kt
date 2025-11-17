package com.example.myapplication.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class Contact(
    val name: String,
    val profile: String,
    val icon: ImageVector
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen() {
    val contacts = listOf(
        Contact("John Doe", "Data Analyst", Icons.Default.Person),
        Contact("Jane Smith", "UI/UX Designer", Icons.Default.Person),
        Contact("Michael Brown", "Software Engineer", Icons.Default.Person),
        Contact("Emily Davis", "Product Manager", Icons.Default.Person),
        Contact("David Wilson", "QA Tester", Icons.Default.Person),
    )

    Column(Modifier.fillMaxSize()) {
        AppBar()
        Spacer(Modifier.height(16.dp))
        ContactTextField()
        Spacer(Modifier.height(16.dp))
        ContactList(contacts)
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppBar() {
    TopAppBar(
        title = {
            Box(
                modifier = Modifier.fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                Text("Contacts", color = Color.White)
            }
        },
        navigationIcon = {
            IconButton(onClick = {}) {
                Icon(Icons.Default.Edit, contentDescription = "Edit", tint = Color.White)
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFF0000CD))
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ContactTextField() {
    var searchtext by remember { mutableStateOf("") }

    OutlinedTextField(
        value = searchtext,
        onValueChange = { searchtext = it },
        leadingIcon = { Icon(Icons.Default.Search, contentDescription = "Search") },
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        shape = RoundedCornerShape(50.dp),
        placeholder = { Text("Search contacts") }
    )
}

@Composable
fun ContactList(contacts: List<Contact>) {
    LazyColumn {
        items(contacts) { contact ->
            ContactListTile(contact.icon, contact.name, contact.profile)
        }
    }
}

@Composable
fun ContactListTile(image: ImageVector, name: String, profile: String) {
    Column {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth().padding(horizontal = 30.dp)
        ) {
            Icon(
                imageVector = image,
                contentDescription = "Contact",
                modifier = Modifier.size(55.dp),
                tint = Color(0xFF0000CD)
            )
            Spacer(Modifier.width(12.dp))
            Column {
                Text(name, fontSize = 19.sp)
                Text(profile, fontSize = 15.sp)
            }
            Spacer(Modifier.weight(1f))
            OutlinedButton(onClick = {}) {
                Text("Add")
            }
        }
        Spacer(Modifier.height(8.dp))
        Divider()
        Spacer(Modifier.height(12.dp))
    }
}
