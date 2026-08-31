package com.irfanmotors.app

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.speech.tts.TextToSpeech
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.util.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            IrfanMotorsApp()
        }
    }
}

@Composable
fun IrfanMotorsApp() {
    var currentScreen by remember { mutableStateOf("home") }
    var selectedLanguage by remember { mutableStateOf("en") }
    var tts: TextToSpeech? by remember { mutableStateOf(null) }

    LaunchedEffect(Unit) {
        tts = TextToSpeech(androidx.compose.ui.platform.LocalContext.current) { status ->
            if (status == TextToSpeech.SUCCESS) {
                tts?.language = Locale.ENGLISH
            }
        }
    }

    when (currentScreen) {
        "home" -> HomeScreen(onNavigate = { currentScreen = it }, onLanguageChange = { selectedLanguage = it }, selectedLanguage, tts)
        "services" -> ServicesScreen(onNavigate = { currentScreen = it }, selectedLanguage, tts)
        "ai_chat" -> AIChatScreen(onNavigate = { currentScreen = it }, selectedLanguage, tts)
        "contact" -> ContactScreen(onNavigate = { currentScreen = it }, selectedLanguage)
    }
}

@Composable
fun HomeScreen(onNavigate: (String) -> Unit, onLanguageChange: (String) -> Unit, language: String, tts: TextToSpeech?) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFEBF5FB))
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Language Toggle
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 20.dp),
            horizontalArrangement = Arrangement.End
        ) {
            Button(
                onClick = { onLanguageChange("en") },
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (language == "en") Color(0xFF1E40AF) else Color.LightGray
                ),
                modifier = Modifier.height(36.dp)
            ) {
                Text("EN")
            }
            Spacer(modifier = Modifier.width(8.dp))
            Button(
                onClick = { onLanguageChange("ur") },
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (language == "ur") Color(0xFF1E40AF) else Color.LightGray
                ),
                modifier = Modifier.height(36.dp)
            ) {
                Text("اردو")
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Logo
        Box(
            modifier = Modifier
                .size(100.dp)
                .clip(RoundedCornerShape(20.dp))
                .background(Color(0xFF1E40AF)),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Default.Settings,
                contentDescription = "Logo",
                modifier = Modifier.size(60.dp),
                tint = Color.White
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = if (language == "ur") "عرفان موٹرز" else "Irfan Motors",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF1E40AF)
        )

        Text(
            text = if (language == "ur") "مکینکل سروس" else "Mechanical Services",
            fontSize = 18.sp,
            color = Color.Gray
        )

        Spacer(modifier = Modifier.height(40.dp))

        // Services Button
        ServiceButton(
            title = if (language == "ur") "سروسز" else "Services",
            icon = Icons.Default.Build,
            onClick = { onNavigate("services") }
        )

        Spacer(modifier = Modifier.height(16.dp))

        // AI Chat Button
        ServiceButton(
            title = if (language == "ur") "اے ائی چیٹ" else "AI Chat",
            icon = Icons.Default.Message,
            onClick = { onNavigate("ai_chat") }
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Contact Button
        ServiceButton(
            title = if (language == "ur") "رابطہ کریں" else "Contact Us",
            icon = Icons.Default.Phone,
            onClick = { onNavigate("contact") }
        )
    }
}

@Composable
fun ServiceButton(title: String, icon: androidx.compose.material.icons.materialIcon, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .height(60.dp),
        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1E40AF)),
        shape = RoundedCornerShape(12.dp)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = title,
            modifier = Modifier.size(24.dp),
            tint = Color.White
        )
        Spacer(modifier = Modifier.width(12.dp))
        Text(title, fontSize = 18.sp, fontWeight = FontWeight.Bold)
    }
}

@Composable
fun ServicesScreen(onNavigate: (String) -> Unit, language: String, tts: TextToSpeech?) {
    val services = if (language == "ur") {
        listOf(
            "موٹر کی سروس",
            "انجن کی مرمت",
            "برک سروس",
            "ٹائر اور ہوڑ",
            "الیکٹریکل سروس",
            "پینٹنگ",
            "کاریں سے موازنہ",
            "دوہری سروس",
            "لیتھ ورک",
            "بیٹری سروس",
            "ٹیسٹنگ اور ڈائگنوسس",
            "ٹرانسمیشن سروس"
        )
    } else {
        listOf(
            "Engine Service",
            "Brake Service",
            "Tire & Wheel",
            "Electrical Work",
            "Painting",
            "Oil Change",
            "Battery Service",
            "Transmission Service",
            "Suspension Repair",
            "Car Washing",
            "Testing & Diagnosis",
            "Air Conditioning Service"
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFEBF5FB))
            .padding(16.dp)
    ) {
        Button(
            onClick = { onNavigate("home") },
            modifier = Modifier.align(Alignment.Start),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1E40AF))
        ) {
            Text(if (language == "ur") "واپس" else "Back")
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = if (language == "ur") "ہماری سروسز" else "Our Services",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF1E40AF)
        )

        Spacer(modifier = Modifier.height(20.dp))

        LazyColumn {
            items(services) { service ->
                ServiceCard(service, tts)
                Spacer(modifier = Modifier.height(12.dp))
            }
        }
    }
}

@Composable
fun ServiceCard(service: String, tts: TextToSpeech?) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp)),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = service,
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.weight(1f)
            )

            IconButton(
                onClick = { tts?.speak(service, TextToSpeech.QUEUE_FLUSH, null) }
            ) {
                Icon(
                    imageVector = Icons.Default.VolumeUp,
                    contentDescription = "Speak",
                    tint = Color(0xFF1E40AF)
                )
            }
        }
    }
}

@Composable
fun AIChatScreen(onNavigate: (String) -> Unit, language: String, tts: TextToSpeech?) {
    var chatMessages by remember { mutableStateOf(listOf<Pair<String, String>>()) }
    var userInput by remember { mutableStateOf("") }

    val aiResponses = mapOf(
        "en" to mapOf(
            "hello" to "Hello! Welcome to Irfan Motors. How can I help you today?",
            "services" to "We offer Engine Service, Brake Service, Tire & Wheel, Electrical Work, Painting, Oil Change, Battery Service, Transmission Service, Suspension Repair, and more!",
            "contact" to "You can call us at 03232545968 or message us on WhatsApp.",
            "price" to "Please contact us for pricing details on specific services.",
            "hours" to "We are available 7 days a week for your service needs.",
            "brake" to "We provide professional brake service including pads replacement and fluid check.",
            "tire" to "We offer tire replacement, wheel alignment, and wheel balancing services.",
            "engine" to "Engine service includes oil change, filter replacement, and complete engine checkup.",
            "default" to "Thank you for your message. How else can I help?"
        ),
        "ur" to mapOf(
            "السلام" to "السلام علیکم! عرفان موٹرز میں خوش آمدید۔ میں آپ کی کیسے مدد کر سکتا ہوں؟",
            "سروس" to "ہم انجن کی سروس، برک سروس، ٹائر اور ہوڑ، الیکٹریکل کام، پینٹنگ، اور بہت کچھ دیتے ہیں!",
            "رابطہ" to "آپ ہمیں 03232545968 پر کال کر سکتے ہیں یا WhatsApp پر پیغام بھیج سکتے ہیں۔",
            "قیمت" to "براہ کرم مخصوص سروسز کی قیمت کے لیے ہم سے رابطہ کریں۔",
            "وقت" to "ہم آپ کی سروس کی ضروریات کے لیے ہفتہ میں 7 دن دستیاب ہیں۔",
            "برک" to "ہم پروفیشنل برک سروس فراہم کرتے ہیں جس میں پیڈز کی تبدیلی اور فلوڈ چیک شامل ہے۔",
            "ٹائر" to "ہم ٹائر کی تبدیلی، وہیل الائنمنٹ، اور وہیل بیلنسنگ کی سروسز دیتے ہیں۔",
            "انجن" to "انجن کی سروس میں آئل تبدیلی، فلٹر کی تبدیلی، اور مکمل انجن چیک اپ شامل ہے۔",
            "ڈیفالٹ" to "آپ کے پیغام کے لیے شکریہ۔ میں اور کیسے مدد کر سکتا ہوں؟"
        )
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFEBF5FB))
    ) {
        // Header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFF1E40AF))
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Button(
                onClick = { onNavigate("home") },
                colors = ButtonDefaults.buttonColors(containerColor = Color.White)
            ) {
                Text(if (language == "ur") "واپس" else "Back", color = Color(0xFF1E40AF))
            }
            Text(
                text = if (language == "ur") "اے ائی چیٹ" else "AI Chat",
                color = Color.White,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.width(60.dp))
        }

        // Messages
        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .padding(12.dp),
            reverseLayout = true
        ) {
            items(chatMessages.reversed()) { (sender, message) ->
                ChatBubble(sender, message, tts, language)
                Spacer(modifier = Modifier.height(8.dp))
            }
        }

        // Input Area
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.White)
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            TextField(
                value = userInput,
                onValueChange = { userInput = it },
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(20.dp)),
                placeholder = { Text(if (language == "ur") "پیغام لکھیں..." else "Type message...") },
                colors = TextFieldDefaults.colors(
                    unfocusedContainerColor = Color(0xFFF0F0F0),
                    focusedContainerColor = Color(0xFFF0F0F0)
                )
            )

            Spacer(modifier = Modifier.width(8.dp))

            IconButton(
                onClick = {
                    if (userInput.isNotEmpty()) {
                        chatMessages = chatMessages + ("User" to userInput)
                        val response = aiResponses[language]?.get(userInput.lowercase())
                            ?: aiResponses[language]?.get("default")
                            ?: "Thank you!"
                        chatMessages = chatMessages + ("AI" to response)
                        userInput = ""
                        tts?.speak(response, TextToSpeech.QUEUE_FLUSH, null)
                    }
                }
            ) {
                Icon(
                    imageVector = Icons.Default.Send,
                    contentDescription = "Send",
                    tint = Color(0xFF1E40AF),
                    modifier = Modifier.size(24.dp)
                )
            }
        }
    }
}

@Composable
fun ChatBubble(sender: String, message: String, tts: TextToSpeech?, language: String) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = if (sender == "User") Alignment.End else Alignment.Start
    ) {
        Row(
            modifier = Modifier.align(
                if (sender == "User") Alignment.End else Alignment.Start
            ),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Card(
                modifier = Modifier
                    .clip(RoundedCornerShape(12.dp))
                    .widthIn(max = 250.dp),
                colors = CardDefaults.cardColors(
                    containerColor = if (sender == "User") Color(0xFF1E40AF) else Color.White
                )
            ) {
                Text(
                    text = message,
                    modifier = Modifier.padding(12.dp),
                    color = if (sender == "User") Color.White else Color.Black,
                    fontSize = 14.sp
                )
            }

            if (sender == "AI") {
                Spacer(modifier = Modifier.width(8.dp))
                IconButton(
                    onClick = { tts?.speak(message, TextToSpeech.QUEUE_FLUSH, null) },
                    modifier = Modifier.size(32.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.VolumeUp,
                        contentDescription = "Speak",
                        tint = Color(0xFF1E40AF),
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun ContactScreen(onNavigate: (String) -> Unit, language: String) {
    val context = androidx.compose.ui.platform.LocalContext.current
    val phoneNumber = "03232545968"
    val whatsappNumber = "03232545968"

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFEBF5FB))
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Button(
            onClick = { onNavigate("home") },
            modifier = Modifier.align(Alignment.Start),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1E40AF))
        ) {
            Text(if (language == "ur") "واپس" else "Back")
        }

        Spacer(modifier = Modifier.height(40.dp))

        Text(
            text = if (language == "ur") "ہمسے رابطہ کریں" else "Contact Us",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF1E40AF)
        )

        Spacer(modifier = Modifier.height(40.dp))

        // WhatsApp Button
        Button(
            onClick = {
                val intent = Intent(Intent.ACTION_VIEW).apply {
                    data = Uri.parse("https://wa.me/$whatsappNumber")
                }
                context.startActivity(intent)
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(60.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF25D366)),
            shape = RoundedCornerShape(12.dp)
        ) {
            Icon(
                imageVector = Icons.Default.Message,
                contentDescription = "WhatsApp",
                modifier = Modifier.size(24.dp),
                tint = Color.White
            )
            Spacer(modifier = Modifier.width(12.dp))
            Text(
                text = if (language == "ur") "واٹس ایپ کریں" else "WhatsApp",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Call Button
        Button(
            onClick = {
                val intent = Intent(Intent.ACTION_CALL).apply {
                    data = Uri.parse("tel:$phoneNumber")
                }
                context.startActivity(intent)
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(60.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1E40AF)),
            shape = RoundedCornerShape(12.dp)
        ) {
            Icon(
                imageVector = Icons.Default.Phone,
                contentDescription = "Call",
                modifier = Modifier.size(24.dp),
                tint = Color.White
            )
            Spacer(modifier = Modifier.width(12.dp))
            Text(
                text = if (language == "ur") "کال کریں" else "Call",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Phone Number Display
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = Color.White)
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = if (language == "ur") "فون نمبر" else "Phone Number",
                    fontSize = 14.sp,
                    color = Color.Gray
                )
                Text(
                    text = phoneNumber,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF1E40AF)
                )
            }
        }
    }
}
