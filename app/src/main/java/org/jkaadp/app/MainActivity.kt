package org.jkaadp.app

import android.os.Bundle
import org.json.JSONArray
import java.net.HttpURLConnection
import java.net.URL
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Forest = Color(0xFF174B38)
private val Leaf = Color(0xFF356B50)
private val Cream = Color(0xFFF6F2E8)
private val Gold = Color(0xFFC7A45B)
private val Ink = Color(0xFF26352D)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { JkaadpApp() }
    }
}

@Composable
fun JkaadpApp() {
    var page by remember { mutableStateOf("Home") }
    BackHandler(enabled = page != "Home") { page = "Home" }
    MaterialTheme(
        colorScheme = lightColorScheme(
            primary = Forest, secondary = Gold, background = Cream,
            surface = Color.White, onPrimary = Color.White, onBackground = Ink
        )
    ) {
        Scaffold(
            containerColor = Cream,
            topBar = {
                Column(Modifier.fillMaxWidth().background(Forest).padding(horizontal = 20.dp, vertical = 15.dp)) {
                    Text("JKAADP", color = Gold, fontSize = 12.sp, fontWeight = FontWeight.Bold, letterSpacing = 3.sp)
                    Text("Jammu Kashmir All Alliance Democratic Party", color = Color.White, fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
                }
            },
            bottomBar = {
                NavigationBar(containerColor = Color.White) {
                    listOf("Home", "About", "Updates", "Contact").forEach { item ->
                        NavigationBarItem(
                            selected = page == item,
                            onClick = { page = item },
                            icon = { Text(when (item) { "Home" -> "⌂"; "About" -> "ⓘ"; "Updates" -> "▤"; else -> "✉" }, fontSize = 19.sp) },
                            label = { Text(item, fontSize = 10.sp) },
                            colors = NavigationBarItemDefaults.colors(selectedIconColor = Forest, selectedTextColor = Forest, indicatorColor = Cream)
                        )
                    }
                }
            }
        ) { padding ->
            when (page) {
                "Home" -> HomeScreen(padding) { page = it }
                "About" -> ContentScreen(padding, "About JKAADP", "Organisation overview", "This app provides informational material about Jammu Kashmir All Alliance Democratic Party. Add an approved history, official documents and verified details before publication.")
                "Principles" -> ContentScreen(padding, "Principles", "Published documents", "This section is reserved for the organisation's approved public principles and policy documents. No policy statements have been added yet.")
                "Updates" -> SupabaseUpdatesScreen(padding)
                "Organisation" -> ContentScreen(padding, "Organisation", "Public directory", "Official office names, roles and public contact channels can be listed here after they are verified and approved for publication.")
                "Registration" -> ContentScreen(padding, "Registration information", "Official records", "Registration authority, number, date and certificate are not yet provided. This app does not claim a registration status; verify all details against official records.")
                else -> ContactScreen(padding)
            }
        }
    }
}

@Composable
private fun HomeScreen(padding: PaddingValues, navigate: (String) -> Unit) {
    LazyColumn(
        Modifier.fillMaxSize().padding(padding),
        contentPadding = PaddingValues(18.dp),
        verticalArrangement = Arrangement.spacedBy(13.dp)
    ) {
        item {
            Column(Modifier.fillMaxWidth().background(Forest, RoundedCornerShape(24.dp)).padding(22.dp)) {
                Text("JAMMU & KASHMIR", color = Gold, fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 2.sp)
                Spacer(Modifier.height(7.dp))
                Text("JKAADP", color = Color.White, fontSize = 32.sp, fontWeight = FontWeight.Bold)
                Text("Jammu Kashmir All Alliance\nDemocratic Party", color = Color.White, fontSize = 17.sp, lineHeight = 23.sp)
                Spacer(Modifier.height(15.dp))
                Box(Modifier.fillMaxWidth().height(2.dp).background(Gold))
                Spacer(Modifier.height(10.dp))
                Text("Official information and public updates", color = Color(0xFFE6EAE4), fontSize = 12.sp)
            }
        }
        item { Text("Explore", color = Forest, fontSize = 20.sp, fontWeight = FontWeight.Bold) }
        item { DashboardCard("About JKAADP", "Background and verified organisation information", "About", "ⓘ", navigate) }
        item { DashboardCard("Principles", "Published statements and public documents", "Principles", "◇", navigate) }
        item { DashboardCard("News & Updates", "Dated public announcements", "Updates", "▤", navigate) }
        item { DashboardCard("Organisation", "Verified public directory and office details", "Organisation", "♧", navigate) }
        item { DashboardCard("Registration information", "Official registration records and certificate details", "Registration", "▣", navigate) }
        item { DashboardCard("Contact", "Official public contact information", "Contact", "✉", navigate) }
        item {
            Column(Modifier.fillMaxWidth().background(Color.White, RoundedCornerShape(16.dp)).padding(16.dp)) {
                Text("INFORMATION NOTICE", color = Forest, fontSize = 11.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.sp)
                Spacer(Modifier.height(6.dp))
                Text("Details shown in this app should be checked against official records. Unverified names, claims or announcements should not be published.", color = Ink, fontSize = 12.sp, lineHeight = 18.sp)
            }
        }
        item { Text("Informational app • Version 1.1", color = Leaf, fontSize = 11.sp) }
    }
}

@Composable
private fun DashboardCard(title: String, detail: String, destination: String, symbol: String, navigate: (String) -> Unit) {
    Card(
        Modifier.fillMaxWidth().clickable { navigate(destination) },
        colors = CardDefaults.cardColors(containerColor = Color.White),
        shape = RoundedCornerShape(17.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Row(Modifier.fillMaxWidth().padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(Modifier.size(43.dp).background(Cream, RoundedCornerShape(13.dp)), contentAlignment = Alignment.Center) {
                Text(symbol, color = Forest, fontSize = 21.sp)
            }
            Spacer(Modifier.width(13.dp))
            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(title, color = Forest, fontSize = 14.sp, fontWeight = FontWeight.Bold)
                Text(detail, color = Ink.copy(alpha = .75f), fontSize = 11.sp, lineHeight = 16.sp)
            }
            Text("›", color = Gold, fontSize = 27.sp)
        }
    }
}

@Composable
private fun ContentScreen(padding: PaddingValues, title: String, heading: String, body: String) {
    LazyColumn(Modifier.fillMaxSize().padding(padding), contentPadding = PaddingValues(18.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
        item {
            Column(Modifier.fillMaxWidth().background(Forest, RoundedCornerShape(21.dp)).padding(21.dp)) {
                Text("JKAADP", color = Gold, fontSize = 11.sp, fontWeight = FontWeight.Bold, letterSpacing = 2.sp)
                Spacer(Modifier.height(8.dp))
                Text(title, color = Color.White, fontSize = 25.sp, fontWeight = FontWeight.Bold)
                Text("Jammu Kashmir All Alliance Democratic Party", color = Color(0xFFE5EAE4), fontSize = 11.sp)
            }
        }
        item {
            Card(colors = CardDefaults.cardColors(containerColor = Color.White), shape = RoundedCornerShape(18.dp)) {
                Column(Modifier.padding(19.dp), verticalArrangement = Arrangement.spacedBy(9.dp)) {
                    Text(heading, color = Forest, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                    Text(body, color = Ink, fontSize = 14.sp, lineHeight = 21.sp)
                    Divider(color = Cream)
                    Text("Content awaiting verified official details.", color = Leaf, fontSize = 11.sp)
                }
            }
        }
    }
}

@Composable
private fun ContactScreen(padding: PaddingValues) {
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var enquiry by remember { mutableStateOf("") }
    var consent by remember { mutableStateOf(false) }
    var preview by remember { mutableStateOf(false) }
    LazyColumn(Modifier.fillMaxSize().padding(padding), contentPadding = PaddingValues(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        item {
            Column(Modifier.fillMaxWidth().background(Forest, RoundedCornerShape(21.dp)).padding(21.dp)) {
                Text("JKAADP", color = Gold, fontSize = 11.sp, fontWeight = FontWeight.Bold, letterSpacing = 2.sp)
                Text("Contact", color = Color.White, fontSize = 25.sp, fontWeight = FontWeight.Bold)
                Text("Prepare a general information enquiry", color = Color(0xFFE5EAE4), fontSize = 12.sp)
            }
        }
        item {
            Card(colors = CardDefaults.cardColors(containerColor = Color.White), shape = RoundedCornerShape(18.dp)) {
                Column(Modifier.padding(17.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text("Enquiry preview", color = Forest, fontWeight = FontWeight.Bold, fontSize = 17.sp)
                    Text("This form only creates a local preview. It does not send or store personal information.", color = Ink, fontSize = 12.sp, lineHeight = 18.sp)
                    OutlinedTextField(name, { name = it; preview = false }, label = { Text("Your name") }, modifier = Modifier.fillMaxWidth(), singleLine = true)
                    OutlinedTextField(email, { email = it; preview = false }, label = { Text("Email (optional)") }, modifier = Modifier.fillMaxWidth(), singleLine = true)
                    OutlinedTextField(enquiry, { enquiry = it; preview = false }, label = { Text("Your enquiry") }, modifier = Modifier.fillMaxWidth(), minLines = 3)
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Checkbox(checked = consent, onCheckedChange = { consent = it; preview = false })
                        Text("I agree to use these details for this enquiry preview.", fontSize = 11.sp, color = Ink)
                    }
                    Button(onClick = { preview = true }, enabled = name.isNotBlank() && enquiry.isNotBlank() && consent, modifier = Modifier.fillMaxWidth()) {
                        Text("Review enquiry")
                    }
                    if (preview) {
                        Text("Preview for $name", color = Forest, fontWeight = FontWeight.Bold)
                        if (email.isNotBlank()) Text(email, color = Ink, fontSize = 12.sp)
                        Text(enquiry, color = Ink, fontSize = 13.sp)
                        Text("Nothing has been sent. Online submission requires a secure approved service and privacy notice.", color = Leaf, fontSize = 11.sp, lineHeight = 16.sp)
                    }
                }
            }
        }
    }
}


private data class PublicAnnouncement(val title: String, val body: String, val date: String)

@Composable
private fun SupabaseUpdatesScreen(padding: PaddingValues) {
    var announcements by remember { mutableStateOf<List<PublicAnnouncement>>(emptyList()) }
    var loading by remember { mutableStateOf(true) }
    var error by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(Unit) {
        Thread {
            try {
                val projectUrl = BuildConfig.SUPABASE_URL.trimEnd('/')
                val publicKey = BuildConfig.SUPABASE_PUBLISHABLE_KEY
                if (projectUrl.isBlank() || publicKey.isBlank()) {
                    error = "Cloud database is not configured yet. Add your Supabase project URL and publishable key in the build settings."
                    loading = false
                    return@Thread
                }
                val connection = (URL("$projectUrl/rest/v1/announcements?select=title,body,published_at&is_published=eq.true&order=published_at.desc")
                    .openConnection() as HttpURLConnection).apply {
                    requestMethod = "GET"
                    connectTimeout = 15000
                    readTimeout = 15000
                    setRequestProperty("apikey", publicKey)
                    setRequestProperty("Authorization", "Bearer $publicKey")
                    setRequestProperty("Accept", "application/json")
                }
                try {
                    val status = connection.responseCode
                    if (status !in 200..299) throw IllegalStateException("Cloud request failed (HTTP $status). Check the Supabase setup.")
                    val response = connection.inputStream.bufferedReader().use { it.readText() }
                    val array = JSONArray(response)
                    val results = (0 until array.length()).map { index ->
                        val item = array.getJSONObject(index)
                        PublicAnnouncement(
                            title = item.optString("title"),
                            body = item.optString("body"),
                            date = item.optString("published_at").take(10)
                        )
                    }
                    announcements = results
                    error = null
                } finally {
                    connection.disconnect()
                }
            } catch (e: Exception) {
                error = e.message ?: "Could not load public updates."
            } finally {
                loading = false
            }
        }.start()
    }

    LazyColumn(
        Modifier.fillMaxSize().padding(padding),
        contentPadding = PaddingValues(18.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Column(Modifier.fillMaxWidth().background(Forest, RoundedCornerShape(21.dp)).padding(21.dp)) {
                Text("JKAADP", color = Gold, fontSize = 11.sp, fontWeight = FontWeight.Bold, letterSpacing = 2.sp)
                Text("News & Updates", color = Color.White, fontSize = 25.sp, fontWeight = FontWeight.Bold)
                Text("Live public announcements from the cloud", color = Color(0xFFE5EAE4), fontSize = 12.sp)
            }
        }
        if (loading) {
            item { CircularProgressIndicator(color = Forest) }
        } else if (error != null) {
            item {
                Card(colors = CardDefaults.cardColors(containerColor = Color.White)) {
                    Column(Modifier.padding(17.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("Cloud connection not ready", color = Forest, fontWeight = FontWeight.Bold)
                        Text(error!!, color = Ink, fontSize = 13.sp, lineHeight = 19.sp)
                    }
                }
            }
        } else if (announcements.isEmpty()) {
            item {
                Card(colors = CardDefaults.cardColors(containerColor = Color.White)) {
                    Text("No public announcements have been published yet.", Modifier.padding(18.dp), color = Ink)
                }
            }
        } else {
            items(announcements.size) { index ->
                val item = announcements[index]
                Card(colors = CardDefaults.cardColors(containerColor = Color.White), shape = RoundedCornerShape(17.dp)) {
                    Column(Modifier.padding(17.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(item.title, color = Forest, fontWeight = FontWeight.Bold, fontSize = 17.sp)
                        Text(item.date, color = Leaf, fontSize = 11.sp)
                        Text(item.body, color = Ink, fontSize = 13.sp, lineHeight = 19.sp)
                    }
                }
            }
        }
    }
}
