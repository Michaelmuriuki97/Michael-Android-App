package com.michaelmuriuki.app

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import coil.compose.AsyncImage
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Black = Color(0xFF000000)
private val Charcoal = Color(0xFF0A0A0A)
private val SurfaceDark = Color(0xFF111111)
private val White = Color(0xFFFFFFFF)
private val Silver = Color(0xFFA3A3A3)
private val Muted = Color(0xFF737373)
private val BurntOrange = Color(0xFFB84700)
private val OrangeHover = Color(0xFFCE5306)

private data class Project(
    val number: String,
    val title: String,
    val domain: String,
    val stage: String,
    val tagline: String,
    val summary: String,
    val url: String? = null,
    val technologies: List<String>
)

private val projects = listOf(
    Project(
        "01", "Trading & Financial Markets", "Trading Technology & Financial Markets",
        "Live Trading Journal · Illustrative XAUUSD Study",
        "Exploring financial markets through technical analysis, Smart Money Concepts, risk management and trading technology.",
        "An integrated view of Forex and Gold (XAUUSD) study alongside Michael's Trading Journal (PIP MINIMALIST), a dedicated MT5 platform built to organize trading activity, document trade decisions, monitor performance and support continuous improvement.",
        "https://trading-journal-kappa-six.vercel.app/",
        listOf("MetaTrader 5", "XAUUSD · Forex", "Smart Money Concepts", "Trading Analytics", "Risk Management", "Vercel")
    ),
    Project(
        "02", "Polypharm ADE", "Clinical Decision Support & Geriatric Pharmacotherapy",
        "Live Clinical Prototype",
        "A smart clinical support system focused on identifying and preventing adverse drug events associated with polypharmacy.",
        "A clinical decision-support project focused on improving medication safety among elderly patients through polypharmacy risk assessment, geriatric pharmacotherapy review and clinical intelligence. Its rule-aligned workflows draw on AGS Beers and STOPP/START frameworks.",
        "https://polypharm-ade.vercel.app/",
        listOf("Clinical Pharmacy", "Beers Criteria", "STOPP/START", "Medication Safety", "Python", "FastAPI", "React")
    ),
    Project(
        "03", "OpportunityBridge", "Platform Architecture & Global Discovery",
        "Live Web Application",
        "A platform designed to connect people with opportunities and simplify opportunity discovery and management.",
        "A live digital opportunity platform built to lower discovery friction and connect people with scholarships, careers, grants, internships and learning pathways through an accessible, modern experience.",
        "https://theopportunitybridge.vercel.app/",
        listOf("TypeScript", "React", "Python", "FastAPI", "PostgreSQL", "Vercel")
    ),
    Project(
        "04", "AI Automation", "AI Automation & Agentic Systems",
        "Implemented Workflows · Ongoing Experiments & Future Concepts",
        "Exploring intelligent workflows, AI-powered applications, automation systems and agentic technologies.",
        "Focused engineering in AI automation and intelligent workflows. Implemented work includes server-side Gemini streaming assistants and schema-validated API orchestration, alongside ongoing experiments in supervised multi-step automation.",
        null,
        listOf("LLM Integrations", "Gemini", "TypeScript", "Python", "FastAPI", "Workflow Automation")
    )
)

private data class SkillGroup(val title: String, val subtitle: String, val focus: String, val skills: List<String>)

private val skillGroups = listOf(
    SkillGroup("Technology", "Full-stack systems engineered for clarity, speed and longevity", "Software Engineering",
        listOf("Web development", "Frontend engineering", "Backend development", "Database management", "API integration", "Software architecture")),
    SkillGroup("Artificial Intelligence", "Applied intelligence woven into real-world human workflows", "Intelligent Systems",
        listOf("AI automation", "AI-powered applications", "LLM integrations", "Intelligent systems", "Workflow automation")),
    SkillGroup("Healthcare & Pharmaceutical Sciences", "Evidence-led clinical reasoning and medication safety", "Clinical Domain",
        listOf("Clinical pharmacy", "Pharmacology", "Pharmaceutical research", "Clinical decision support", "Medication safety")),
    SkillGroup("Innovation & Research", "Structured execution from first-principles research to delivery", "Inquiry & Synthesis",
        listOf("Critical thinking", "Research", "Problem-solving", "Project management", "Innovation"))
)

private data class Milestone(val phase: String, val discipline: String, val title: String, val summary: String)
private val milestones = listOf(
    Milestone("STAGE 01", "Pharmaceutical Sciences", "Clinical & Pharmacological Foundation", "Built deep grounding in pharmacology, clinical pharmacy, medication safety and evidence-based research methodologies."),
    Milestone("STAGE 02", "Software Engineering", "Full-Stack Web & Systems Architecture", "Expanded into modern frontend engineering, backend API design, relational databases and scalable web architecture."),
    Milestone("STAGE 03", "Artificial Intelligence", "AI Systems & Intelligent Automation", "Explored LLM integrations, workflow automation and human-centered intelligent systems solving real operational problems."),
    Milestone("STAGE 04", "Product & Clinical Innovation", "OpportunityBridge & Polypharm ADE", "Synthesized technology and domain rigor into initiatives spanning opportunity access and geriatric medication safety."),
    Milestone("STAGE 05", "Future Ambition", "Advancing Healthcare, AI & Human Potential", "Continuing to architect impactful platforms and clinical intelligence systems that scale thoughtful design and real-world utility.")
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MichaelApp() }
    }
}

@Composable
private fun BrandMark(modifier: Modifier = Modifier, light: Boolean = true) {
    val first = if (light) White else Black
    val second = if (light) Color(0xFFD4D4D4) else Color(0xFF262626)
    Canvas(modifier.size(62.dp)) {
        val sx = size.width / 100f
        val sy = size.height / 100f
        fun path(points: List<Pair<Float, Float>>, color: Color) {
            val p = Path()
            points.forEachIndexed { index, point ->
                val x = point.first * sx
                val y = point.second * sy
                if (index == 0) p.moveTo(x, y) else p.lineTo(x, y)
            }
            p.close()
            drawPath(p, color)
        }
        path(listOf(17f to 11f, 56.5f to 48.5f, 49.5f to 55.2f, 26.2f to 33.5f, 26.2f to 71.8f, 17f to 79.8f), first)
        path(listOf(53.5f to 66.5f, 58.5f to 60.8f, 62.5f to 64.5f, 96f to 28f, 96f to 90.6f, 86.5f to 90.6f, 86.5f to 51.5f, 62.5f to 76.5f), second)
        val blade = Path().apply {
            moveTo(4f*sx,96f*sy); cubicTo(36f*sx,69f*sy,68f*sx,38f*sy,96f*sx,4.2f*sy)
            lineTo(96f*sx,20.2f*sy); cubicTo(67f*sx,51f*sy,35f*sx,76f*sy,4f*sx,96f*sy); close()
        }
        drawPath(blade, Muted)
    }
}

@Composable
fun MichaelApp() {
    var selected by remember { mutableIntStateOf(0) }
    var dark by remember { mutableStateOf(true) }
    var selectedProject by remember { mutableStateOf<Project?>(null) }
    val pages = listOf("Home", "About", "Work", "Expertise", "Contact")
    val bg = if (dark) Black else Color(0xFFFFFFFF)
    val surface = if (dark) SurfaceDark else Color(0xFFF1F1F1)
    val fg = if (dark) White else Black
    val secondary = if (dark) Silver else Color(0xFF525252)
    val context = LocalContext.current

    MaterialTheme(colorScheme = if (dark) darkColorScheme(primary = BurntOrange, background = bg, surface = surface, onSurface = fg)
        else lightColorScheme(primary = BurntOrange, background = bg, surface = surface, onSurface = fg)) {
        Scaffold(
            containerColor = bg,
            topBar = {
                Row(
                    Modifier.fillMaxWidth().background(bg).statusBarsPadding().padding(horizontal = 20.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    BrandMark(Modifier.size(34.dp), light = dark)
                    Spacer(Modifier.width(11.dp))
                    Column(Modifier.weight(1f)) {
                        Text("MICHAEL MURIUKI", color = fg, fontSize = 14.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.5.sp)
                        Text("TECHNOLOGY · AI · PHARMACEUTICAL SCIENCES", color = secondary, fontSize = 9.sp, letterSpacing = .7.sp)
                    }
                    IconButton(onClick = {
                        runCatching {
                            context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://michael-muriuki-portfolio.pages.dev/")))
                        }
                    }) {
                        Icon(Icons.Default.Language, contentDescription = "Visit official website", tint = fg)
                    }
                    IconButton(onClick = { dark = !dark }) {
                        Icon(if (dark) Icons.Default.LightMode else Icons.Default.DarkMode, contentDescription = "Toggle theme", tint = fg)
                    }
                }
            },
            bottomBar = {
                NavigationBar(containerColor = surface, contentColor = fg, tonalElevation = 0.dp) {
                    val icons = listOf(Icons.Default.Home, Icons.Default.PersonOutline, Icons.Default.Workspaces, Icons.Default.BubbleChart, Icons.Default.MailOutline)
                    pages.forEachIndexed { index, label ->
                        NavigationBarItem(
                            selected = selected == index,
                            onClick = { selected = index },
                            icon = { Icon(icons[index], contentDescription = label) },
                            label = { Text(label, fontSize = 11.sp) },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = White, selectedTextColor = fg,
                                indicatorColor = BurntOrange, unselectedIconColor = secondary, unselectedTextColor = secondary
                            )
                        )
                    }
                }
            }
        ) { padding ->
            Column(
                Modifier.fillMaxSize().padding(padding).verticalScroll(rememberScrollState())
                    .padding(horizontal = 20.dp).padding(top = 20.dp, bottom = 34.dp)
            ) {
                when (selected) {
                    0 -> HomePage(fg, secondary, surface, dark, onNavigate = { selected = it }, onProject = { selectedProject = it })
                    1 -> AboutPage(fg, secondary, surface, dark)
                    2 -> WorkPage(fg, secondary, surface, onProject = { selectedProject = it })
                    3 -> ExpertisePage(fg, secondary, surface)
                    else -> ContactPage(fg, secondary, surface, onOpen = { url ->
                        runCatching { context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url))) }
                    })
                }
            }
        }
    }

    selectedProject?.let { project ->
        AlertDialog(
            onDismissRequest = { selectedProject = null },
            containerColor = surface,
            title = { Text(project.title, color = fg, fontWeight = FontWeight.Bold) },
            text = {
                Column(Modifier.heightIn(max = 420.dp).verticalScroll(rememberScrollState())) {
                    Eyebrow(project.domain)
                    Spacer(Modifier.height(10.dp))
                    Text(project.summary, color = secondary, lineHeight = 21.sp)
                    Spacer(Modifier.height(14.dp))
                    Text("TECHNOLOGIES", color = BurntOrange, fontSize = 10.sp, letterSpacing = 1.5.sp, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(6.dp))
                    Text(project.technologies.joinToString("  ·  "), color = fg, lineHeight = 22.sp)
                    Spacer(Modifier.height(10.dp))
                    Text(project.stage, color = secondary, fontSize = 12.sp)
                }
            },
            confirmButton = {
                if (project.url != null) TextButton(onClick = {
                    context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(project.url)))
                }) { Text("OPEN PROJECT", color = BurntOrange) }
                else TextButton(onClick = { selectedProject = null }) { Text("CLOSE", color = BurntOrange) }
            },
            dismissButton = { TextButton(onClick = { selectedProject = null }) { Text("BACK", color = secondary) } }
        )
    }
}

@Composable
private fun HomePage(fg: Color, secondary: Color, surface: Color, dark: Boolean, onNavigate: (Int) -> Unit, onProject: (Project) -> Unit) {
    Box(Modifier.fillMaxWidth().clip(RoundedCornerShape(22.dp)).background(if (dark) Charcoal else Color(0xFFF7F7F7)).padding(horizontal = 22.dp, vertical = 34.dp)) {
        Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
            AsyncImage(model = "https://michael-muriuki-portfolio.pages.dev/assets/aistudio/1795952125785_35e909a1.jpg", contentDescription = "Portrait of Michael Muriuki", contentScale = ContentScale.Crop, alignment = Alignment.TopCenter, modifier = Modifier.size(176.dp).clip(CircleShape).border(2.dp, BurntOrange, CircleShape))
            Spacer(Modifier.height(14.dp))
            BrandMark(Modifier.size(54.dp), light = dark)
            Spacer(Modifier.height(22.dp))
            Eyebrow("PERSONAL PORTFOLIO", center = true)
            Spacer(Modifier.height(12.dp))
            Text("MICHAEL MURIUKI", color = fg, fontSize = 30.sp, fontWeight = FontWeight.ExtraBold, letterSpacing = 2.sp, textAlign = TextAlign.Center, lineHeight = 33.sp)
            Spacer(Modifier.height(12.dp))
            Text("TECHNOLOGY, AI & PHARMACEUTICAL SCIENCES", color = secondary, fontSize = 12.sp, letterSpacing = .8.sp, textAlign = TextAlign.Center, lineHeight = 17.sp)
            Spacer(Modifier.height(20.dp))
            Box(Modifier.width(44.dp).height(1.dp).background(secondary.copy(alpha = .5f)))
            Spacer(Modifier.height(18.dp))
            Text("Building Ideas. Engineering Possibilities. Creating Impact.", color = fg, fontFamily = FontFamily.Serif, fontSize = 21.sp, textAlign = TextAlign.Center, lineHeight = 29.sp)
            Spacer(Modifier.height(24.dp))
            Button(onClick = { onNavigate(2) }, colors = ButtonDefaults.buttonColors(containerColor = BurntOrange), shape = RoundedCornerShape(12.dp)) {
                Text("EXPLORE MY WORK", color = White, letterSpacing = 1.sp, fontSize = 11.sp)
            }
        }
    }
    Spacer(Modifier.height(30.dp))
    Eyebrow("A MULTIDISCIPLINARY PRACTICE")
    Spacer(Modifier.height(10.dp))
    Heading("Technology. Intelligence. Clinical care.", fg)
    Spacer(Modifier.height(10.dp))
    BodyText("Exploring the intersection of technology, healthcare, artificial intelligence, innovation and human potential.", secondary)
    Spacer(Modifier.height(22.dp))
    SectionCard(surface, fg, secondary, "THE PRACTICE",
        "Michael Muriuki works across software engineering, artificial intelligence and pharmaceutical sciences, bringing analytical precision from clinical healthcare together with modern product architecture.")
    Spacer(Modifier.height(24.dp))
    Eyebrow("SELECTED WORK")
    Spacer(Modifier.height(10.dp))
    Heading("Projects I Have Built", fg)
    Spacer(Modifier.height(8.dp))
    BodyText("A collection of digital products, applications and practical solutions I have developed.", secondary)
    Spacer(Modifier.height(12.dp))
    projects.forEach { ProjectCard(it, fg, secondary, surface) { onProject(it) } }
    Spacer(Modifier.height(12.dp))
    OutlinedButton(onClick = { onNavigate(1) }, colors = ButtonDefaults.outlinedButtonColors(contentColor = fg)) { Text("DISCOVER MY JOURNEY") }
    Spacer(Modifier.height(28.dp))
    TradingPanel(fg, secondary, surface)
    Spacer(Modifier.height(26.dp))
    ServicesPanel(fg, secondary, surface)
    Spacer(Modifier.height(26.dp))
    JourneyPanel(fg, secondary, surface)
    Spacer(Modifier.height(26.dp))
    StackPanel(fg, secondary, surface)
    Spacer(Modifier.height(26.dp))
    BeyondPanel(fg, secondary, surface)
}

@Composable
private fun AboutPage(fg: Color, secondary: Color, surface: Color, dark: Boolean) {
    PageHeader("ABOUT MICHAEL MURIUKI", "A multidisciplinary practice bridging code, intelligence and clinical care.", fg, secondary)
    Spacer(Modifier.height(18.dp))
    BodyText("Michael Muriuki works across software engineering, artificial intelligence and pharmaceutical sciences, bringing analytical precision from clinical healthcare together with modern product architecture.", secondary)
    Spacer(Modifier.height(12.dp))
    BodyText("Driven by continuous learning and entrepreneurial curiosity, his work focuses on translating complex domain problems into resilient digital platforms, clinical decision support tools and intelligent workflows.", secondary)
    Spacer(Modifier.height(24.dp))
    SectionCard(surface, fg, secondary, "PERSONAL PHILOSOPHY",
        "Meaningful engineering begins with clarity of purpose: designing systems where clinical rigor, intelligent software and human dignity elevate one another.")
    Spacer(Modifier.height(24.dp))
    Eyebrow("CORE AREAS OF EXPLORATION")
    Spacer(Modifier.height(12.dp))
    listOf("Technology & Software Development", "Artificial Intelligence & Automation", "Healthcare & Pharmaceutical Sciences", "Innovation & Entrepreneurship", "Systems Problem-Solving", "Continuous Growth").forEach { BulletRow(it, fg, secondary) }
    Spacer(Modifier.height(28.dp))
    Eyebrow("MY JOURNEY")
    Spacer(Modifier.height(8.dp))
    Heading("An evolving trajectory from clinical sciences to intelligent systems.", fg)
    Spacer(Modifier.height(14.dp))
    milestones.forEach { MilestoneCard(it, fg, secondary, surface) }
}

@Composable
private fun WorkPage(fg: Color, secondary: Color, surface: Color, onProject: (Project) -> Unit) {
    PageHeader("SELECTED WORK", "Projects I Have Built", fg, secondary,
        "A collection of digital products, applications and practical solutions I have developed.")
    Spacer(Modifier.height(18.dp))
    projects.forEach { ProjectCard(it, fg, secondary, surface) { onProject(it) } }
}

@Composable
private fun ExpertisePage(fg: Color, secondary: Color, surface: Color) {
    PageHeader("EXPERTISE & CAPABILITIES", "Domain depth across software, AI and clinical sciences.", fg, secondary)
    Spacer(Modifier.height(18.dp))
    skillGroups.forEach { group ->
        Column(Modifier.fillMaxWidth().clip(RoundedCornerShape(16.dp)).background(surface).padding(18.dp)) {
            Eyebrow(group.focus)
            Spacer(Modifier.height(10.dp))
            Heading(group.title, fg)
            Spacer(Modifier.height(8.dp))
            BodyText(group.subtitle, secondary)
            Spacer(Modifier.height(14.dp))
            group.skills.forEach { BulletRow(it, fg, secondary) }
        }
        Spacer(Modifier.height(14.dp))
    }
    Eyebrow("TECHNOLOGY STACK")
    Spacer(Modifier.height(8.dp))
    Heading("Core languages, frameworks and platforms.", fg)
    Spacer(Modifier.height(10.dp))
    BodyText("HTML5 · CSS3 · JavaScript · TypeScript · React · Next.js · Python · FastAPI · PostgreSQL · GitHub · Vercel · AI Tooling", secondary)
}

@Composable
private fun ContactPage(fg: Color, secondary: Color, surface: Color, onOpen: (String) -> Unit) {
    PageHeader("CONTACT", "Have an idea worth building? Let's create something meaningful.", fg, secondary,
        "Open to conversations around software engineering, clinical decision support, AI workflow systems and purposeful collaborations.")
    Spacer(Modifier.height(18.dp))
    ContactRow("EMAIL", "michaelmuriuki707@gmail.com", fg, secondary, surface) { onOpen("mailto:michaelmuriuki707@gmail.com") }
    ContactRow("PHONE", "+254 797 746 839", fg, secondary, surface) { onOpen("tel:+254797746839") }
    ContactRow("WHATSAPP", "Start a conversation", fg, secondary, surface) { onOpen("https://wa.me/254797746839") }
    ContactRow("INSTAGRAM", "@_the._michaels", fg, secondary, surface) { onOpen("https://www.instagram.com/_the._michaels/") }
    ContactRow("GITHUB", "Michaelmuriuki97", fg, secondary, surface) { onOpen("https://github.com/Michaelmuriuki97") }
}

@Composable
private fun ProjectCard(project: Project, fg: Color, secondary: Color, surface: Color, onClick: () -> Unit) {
    val imageUrl = when (project.number) {
        "01" -> "https://michael-muriuki-portfolio.pages.dev/assets/photos/trading-workstation.jpg"
        "02" -> "https://michael-muriuki-portfolio.pages.dev/assets/photos/pharma-research-lab.jpg"
        "03" -> "https://michael-muriuki-portfolio.pages.dev/assets/photos/software-workspace.jpg"
        else -> "https://michael-muriuki-portfolio.pages.dev/assets/photos/beyond-architecture.webp"
    }
    Column(Modifier.fillMaxWidth().padding(bottom = 16.dp).clip(RoundedCornerShape(18.dp)).background(Color(0xFF0D0D0F)).clickable(onClick = onClick)) {
        AsyncImage(model = imageUrl, contentDescription = project.title, contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxWidth().height(174.dp))
        Column(Modifier.fillMaxWidth().padding(19.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(project.number, color = Color(0xFFF07832), fontSize = 11.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.5.sp)
            Spacer(Modifier.width(10.dp))
            Text(project.domain, color = Color(0xFFA3A3A3), fontSize = 12.sp, lineHeight = 17.sp)
        }
        Spacer(Modifier.height(12.dp))
        Text(project.title, color = White, fontSize = 23.sp, fontWeight = FontWeight.Bold, lineHeight = 29.sp)
        Spacer(Modifier.height(8.dp))
        Text(project.tagline, color = Color(0xFFA3A3A3), fontSize = 15.sp, lineHeight = 23.sp)
        Spacer(Modifier.height(15.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("VIEW PROJECT DETAILS", color = White, fontSize = 12.sp, letterSpacing = .8.sp, fontWeight = FontWeight.SemiBold)
            Spacer(Modifier.weight(1f))
            Box(Modifier.size(38.dp).clip(CircleShape).background(White), contentAlignment = Alignment.Center) {
                Icon(Icons.Default.ArrowOutward, contentDescription = null, tint = Black, modifier = Modifier.size(18.dp))
            }
        }
        }
    }
}

@Composable
private fun MilestoneCard(item: Milestone, fg: Color, secondary: Color, surface: Color) {
    Row(Modifier.fillMaxWidth().padding(bottom = 12.dp), verticalAlignment = Alignment.Top) {
        Box(Modifier.width(3.dp).height(112.dp).clip(CircleShape).background(BurntOrange))
        Spacer(Modifier.width(14.dp))
        Column(Modifier.weight(1f).clip(RoundedCornerShape(14.dp)).background(surface).padding(16.dp)) {
            Eyebrow(item.phase)
            Spacer(Modifier.height(5.dp))
            Text(item.discipline, color = BurntOrange, fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
            Spacer(Modifier.height(7.dp))
            Text(item.title, color = fg, fontSize = 19.sp, fontWeight = FontWeight.Bold, lineHeight = 25.sp)
            Spacer(Modifier.height(7.dp))
            BodyText(item.summary, secondary)
        }
    }
}

@Composable
private fun SectionCard(surface: Color, fg: Color, secondary: Color, title: String, body: String) {
    Column(Modifier.fillMaxWidth().clip(RoundedCornerShape(16.dp)).background(surface).padding(18.dp)) {
        Eyebrow(title)
        Spacer(Modifier.height(10.dp))
        BodyText(body, secondary)
    }
}

@Composable
private fun ContactRow(label: String, value: String, fg: Color, secondary: Color, surface: Color, onClick: () -> Unit) {
    Row(Modifier.fillMaxWidth().padding(bottom = 10.dp).clip(RoundedCornerShape(14.dp)).background(surface).clickable(onClick = onClick).padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
        Column(Modifier.weight(1f)) {
            Eyebrow(label)
            Spacer(Modifier.height(5.dp))
            Text(value, color = fg, fontSize = 16.sp, fontWeight = FontWeight.Medium)
        }
        Icon(Icons.Default.ArrowOutward, contentDescription = "Open $label", tint = BurntOrange)
    }
}

@Composable
private fun PageHeader(eyebrow: String, title: String, fg: Color, secondary: Color, intro: String? = null) {
    Eyebrow(eyebrow)
    Spacer(Modifier.height(9.dp))
    Heading(title, fg)
    if (intro != null) {
        Spacer(Modifier.height(10.dp))
        BodyText(intro, secondary)
    }
    Spacer(Modifier.height(18.dp))
    Box(Modifier.fillMaxWidth().height(1.dp).background(secondary.copy(alpha = .25f)))
}

@Composable
private fun Eyebrow(text: String, center: Boolean = false) {
    Text(text.uppercase(), color = BurntOrange, fontSize = 12.sp, fontWeight = FontWeight.SemiBold,
        letterSpacing = 1.2.sp, textAlign = if (center) TextAlign.Center else TextAlign.Start)
}

@Composable
private fun Heading(text: String, color: Color) {
    Text(text, color = color, fontSize = 28.sp, fontWeight = FontWeight.Bold, lineHeight = 35.sp, fontFamily = FontFamily.SansSerif)
}

@Composable
private fun BodyText(text: String, color: Color) {
    Text(text, color = color, fontSize = 16.sp, lineHeight = 25.sp)
}

@Composable
private fun BulletRow(text: String, fg: Color, secondary: Color) {
    Row(Modifier.fillMaxWidth().padding(vertical = 7.dp), verticalAlignment = Alignment.CenterVertically) {
        Box(Modifier.size(6.dp).clip(CircleShape).background(BurntOrange))
        Spacer(Modifier.width(12.dp))
        Text(text, color = fg, fontSize = 15.sp, modifier = Modifier.weight(1f))
        Icon(Icons.Default.Check, contentDescription = null, tint = secondary, modifier = Modifier.size(15.dp))
    }
}


private data class ServiceInfo(val number: String, val title: String, val description: String)
private val serviceItems = listOf(
    ServiceInfo("01", "Website and Application Development", "Building clear, responsive websites and practical digital applications shaped for mobile and desktop screens."),
    ServiceInfo("02", "AI Powered Applications", "Developing focused AI tools and intelligent software applications with safe server side integration and clear human oversight."),
    ServiceInfo("03", "Workflow Automation", "Simplifying repetitive digital processes through reliable automated pipelines connecting tools, data and review steps."),
    ServiceInfo("04", "Database and Backend Development", "Architecting structured relational databases, clean APIs and dependable server side foundations for modern web software."),
    ServiceInfo("05", "Digital Health Solutions", "Applying pharmaceutical sciences knowledge alongside software engineering to design thoughtful tools that support medication safety and clinical workflows.")
)

@Composable
private fun TradingPanel(fg: Color, secondary: Color, surface: Color) {
    val context = LocalContext.current
    Eyebrow("TRADING & FINANCIAL MARKETS")
    Spacer(Modifier.height(8.dp))
    Heading("Market structure, disciplined risk and continuous learning.", fg)
    Spacer(Modifier.height(10.dp))
    SectionCard(surface, fg, secondary, "FOREX & GOLD (XAUUSD)",
        "Practical engagement with Forex and Gold through technical analysis, Smart Money Concepts, price structure, measured position sizing and structured post-trade review.")
    Spacer(Modifier.height(10.dp))
    BodyText("Michael's Trading Journal (PIP MINIMALIST) is a dedicated MT5 platform built to organize trading activity, document trade decisions, monitor performance and support continuous improvement.", secondary)
    Spacer(Modifier.height(12.dp))
    TextButton(onClick = { context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://trading-journal-kappa-six.vercel.app/"))) }) {
        Text("OPEN TRADING JOURNAL", color = BurntOrange, fontSize = 11.sp)
    }
}

@Composable
private fun ServicesPanel(fg: Color, secondary: Color, surface: Color) {
    Eyebrow("WHAT I DO")
    Spacer(Modifier.height(8.dp))
    Heading("Building practical digital solutions.", fg)
    Spacer(Modifier.height(10.dp))
    BodyText("Building practical digital solutions through technology and intelligent problem solving.", secondary)
    Spacer(Modifier.height(12.dp))
    serviceItems.forEach { item ->
        Column(Modifier.fillMaxWidth().padding(bottom = 9.dp).clip(RoundedCornerShape(14.dp)).background(surface).padding(15.dp)) {
            Text(item.number, color = BurntOrange, fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.4.sp)
            Spacer(Modifier.height(5.dp))
            Text(item.title, color = fg, fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
            Spacer(Modifier.height(6.dp))
            BodyText(item.description, secondary)
        }
    }
}

@Composable
private fun JourneyPanel(fg: Color, secondary: Color, surface: Color) {
    Eyebrow("MY JOURNEY")
    Spacer(Modifier.height(8.dp))
    Heading("An evolving trajectory from clinical sciences to intelligent systems.", fg)
    Spacer(Modifier.height(12.dp))
    milestones.forEach { MilestoneCard(it, fg, secondary, surface) }
}

@Composable
private fun StackPanel(fg: Color, secondary: Color, surface: Color) {
    Eyebrow("TECHNOLOGY STACK")
    Spacer(Modifier.height(8.dp))
    Heading("Core languages, frameworks and platforms.", fg)
    Spacer(Modifier.height(12.dp))
    val stack = listOf(
        "Frontend" to "HTML5 · CSS3 · JavaScript · TypeScript · React · Next.js",
        "Backend & Data" to "Python · FastAPI · PostgreSQL",
        "Systems & AI" to "LLM Integrations · AI Tooling · Workflow Automation",
        "Delivery" to "GitHub · Vercel"
    )
    stack.forEach { (category, tools) ->
        Column(Modifier.fillMaxWidth().padding(bottom = 9.dp).clip(RoundedCornerShape(13.dp)).background(surface).padding(15.dp)) {
            Text(category.uppercase(), color = BurntOrange, fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.2.sp)
            Spacer(Modifier.height(6.dp))
            Text(tools, color = fg, fontSize = 13.sp, lineHeight = 20.sp)
        }
    }
}

@Composable
private fun BeyondPanel(fg: Color, secondary: Color, surface: Color) {
    Eyebrow("BEYOND THE CODE")
    Spacer(Modifier.height(8.dp))
    Heading("Intellectual curiosity, creative craft and continuous inquiry.", fg)
    Spacer(Modifier.height(10.dp))
    BodyText("Thoughtful software shares the quiet permanence of good architecture.", secondary)
    Spacer(Modifier.height(12.dp))
    SectionCard(surface, fg, secondary, "FIRST-PRINCIPLES CURIOSITY",
        "Asking deeper questions across disciplines, whether studying drug-drug interactions in older adults or designing clean system boundaries.")
    Spacer(Modifier.height(9.dp))
    SectionCard(surface, fg, secondary, "SPATIAL & VISUAL CRAFT",
        "Studying architectural proportion, lighting and tactile interfaces to make complex digital tools calm and intuitive.")
    Spacer(Modifier.height(9.dp))
    SectionCard(surface, fg, secondary, "LIFELONG SYNTHESIS",
        "Treating every project as a disciplined practice that combines scientific rigor, creative exploration and steady iteration.")
}
