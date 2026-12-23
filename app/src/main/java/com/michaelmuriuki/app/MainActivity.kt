package com.michaelmuriuki.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Background = Color(0xFF101010)
private val SurfaceDark = Color(0xFF1C1C1C)
private val Accent = Color(0xFFB84700)
private val Muted = Color(0xFFAAAAAA)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MichaelApp() }
    }
}

private data class Destination(val label: String, val icon: ImageVector)

@Composable
fun MichaelApp() {
    val destinations = listOf(
        Destination("Home", Icons.Default.Home),
        Destination("Explore", Icons.Default.Explore),
        Destination("AI", Icons.Default.AutoAwesome),
        Destination("Stats", Icons.Default.Insights)
    )
    var selected by remember { mutableIntStateOf(0) }
    var page by remember { mutableStateOf("Home") }

    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = Accent,
            background = Background,
            surface = SurfaceDark,
            onBackground = Color.White,
            onSurface = Color.White
        )
    ) {
        Scaffold(
            containerColor = Background,
            bottomBar = {
                NavigationBar(containerColor = SurfaceDark, contentColor = Color.White) {
                    destinations.forEachIndexed { index, item ->
                        NavigationBarItem(
                            selected = selected == index,
                            onClick = {
                                selected = index
                                page = item.label
                            },
                            icon = { Icon(item.icon, contentDescription = item.label) },
                            label = { Text(item.label) },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = Color.White,
                                selectedTextColor = Color.White,
                                indicatorColor = Accent,
                                unselectedIconColor = Muted,
                                unselectedTextColor = Muted
                            )
                        )
                    }
                }
            }
        ) { padding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 22.dp, vertical = 18.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text("MICHAEL", color = Color.White, fontWeight = FontWeight.Bold, letterSpacing = 3.sp)
                        Text("PERSONAL SPACE", color = Muted, fontSize = 10.sp, letterSpacing = 2.sp)
                    }
                    IconButton(onClick = { page = "Settings" }) {
                        Icon(Icons.Default.Settings, contentDescription = "Settings", tint = Color.White)
                    }
                }
                Spacer(Modifier.height(34.dp))
                Text(
                    when (page) {
                        "AI" -> "Think beyond limits."
                        "Explore" -> "Discover my work."
                        "Stats" -> "The bigger picture."
                        else -> "Technology.\nAI.\nPharmaceutical Sciences."
                    },
                    color = Color.White,
                    fontSize = 32.sp,
                    lineHeight = 39.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(Modifier.height(12.dp))
                Text(
                    when (page) {
                        "AI" -> "An intelligent space for questions and ideas."
                        "Explore" -> "A closer look at my work, interests and expertise."
                        "Stats" -> "A snapshot of projects and areas of focus."
                        else -> "Ideas, innovation and a journey of continuous learning."
                    },
                    color = Muted,
                    fontSize = 14.sp,
                    lineHeight = 21.sp
                )
                Spacer(Modifier.height(28.dp))
                Box(
                    modifier = Modifier.fillMaxWidth()
                        .background(SurfaceDark, RoundedCornerShape(22.dp))
                        .padding(20.dp)
                ) {
                    Column {
                        Text("WELCOME", color = Accent, fontSize = 11.sp, fontWeight = FontWeight.Bold, letterSpacing = 2.sp)
                        Spacer(Modifier.height(10.dp))
                        Text("A little about me", color = Color.White, fontSize = 21.sp, fontWeight = FontWeight.SemiBold)
                        Spacer(Modifier.height(8.dp))
                        Text(
                            "I'm Michael. Explore my projects, interests and the ideas I'm bringing to life.",
                            color = Muted,
                            fontSize = 14.sp,
                            lineHeight = 21.sp
                        )
                    }
                }
                Spacer(Modifier.height(26.dp))
                Text("EXPLORE", color = Muted, fontSize = 11.sp, fontWeight = FontWeight.Bold, letterSpacing = 2.sp)
                Spacer(Modifier.height(12.dp))
                val sections = listOf(
                    Triple("About Me", "My background and story", Icons.Default.Person),
                    Triple("Projects", "Things I've built and explored", Icons.Default.Workspaces),
                    Triple("AI Assistant", "Ask, explore and learn", Icons.Default.AutoAwesome),
                    Triple("Expertise", "Skills and areas of interest", Icons.Default.Lightbulb),
                    Triple("My Journey", "Milestones and experiences", Icons.Default.Timeline),
                    Triple("Contact", "Let's connect", Icons.Default.MailOutline)
                )
                sections.forEach { (title, subtitle, icon) ->
                    Row(
                        modifier = Modifier.fillMaxWidth()
                            .padding(vertical = 5.dp)
                            .background(SurfaceDark, RoundedCornerShape(15.dp))
                            .clickable { page = title }
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(icon, contentDescription = null, tint = Accent)
                        Spacer(Modifier.width(14.dp))
                        Column(Modifier.weight(1f)) {
                            Text(title, color = Color.White, fontWeight = FontWeight.SemiBold)
                            Text(subtitle, color = Muted, fontSize = 12.sp)
                        }
                        Icon(Icons.Default.ChevronRight, contentDescription = null, tint = Muted)
                    }
                }
                Spacer(Modifier.height(18.dp))
                Text("Built with purpose.", color = Muted, fontSize = 12.sp, modifier = Modifier.align(Alignment.CenterHorizontally))
                Spacer(Modifier.height(12.dp))
            }
        }
    }
}
