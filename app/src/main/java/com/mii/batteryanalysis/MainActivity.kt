
package com.mii.batteryanalysis

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Navy = Color(0xFF102A43)
private val Blue = Color(0xFF1976D2)
private val Green = Color(0xFF239B68)
private val LightBackground = Color(0xFFF3F6FA)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MIIApp()
        }
    }
}

@Composable
fun MIIApp() {
    var currentScreen by remember { mutableStateOf("home") }

    MaterialTheme(
        colorScheme = lightColorScheme(
            primary = Navy,
            secondary = Green,
            background = LightBackground
        )
    ) {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = LightBackground
        ) {
            Column(modifier = Modifier.fillMaxSize()) {
                TopBar(
                    title = when (currentScreen) {
                        "new" -> "اختبار جديد"
                        "saved" -> "الاختبارات المحفوظة"
                        "analysis" -> "تحليل النتائج"
                        "settings" -> "الإعدادات"
                        else -> "MII – Battery Analysis"
                    },
                    onBack = { currentScreen = "home" }
                )

                when (currentScreen) {
                    "new" -> NewTestScreen()
                    "saved" -> EmptySection("لا توجد اختبارات محفوظة حالياً")
                    "analysis" -> EmptySection("ستظهر هنا أدوات تحليل القراءات والرسوم البيانية")
                    "settings" -> SettingsScreen()
                    else -> HomeScreen(
                        onNewTest = { currentScreen = "new" },
                        onSaved = { currentScreen = "saved" },
                        onAnalysis = { currentScreen = "analysis" },
                        onSettings = { currentScreen = "settings" }
                    )
                }
            }
        }
    }
}

@Composable
fun TopBar(title: String, onBack: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Navy)
            .padding(horizontal = 16.dp, vertical = 18.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = title,
            color = Color.White,
            fontSize = 19.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.weight(1f)
        )
        TextButton(onClick = onBack) {
            Text("الرئيسية", color = Color.White)
        }
    }
}

@Composable
fun HomeScreen(
    onNewTest: () -> Unit,
    onSaved: () -> Unit,
    onAnalysis: () -> Unit,
    onSettings: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(25.dp))

        Text(
            "MII",
            color = Navy,
            fontSize = 54.sp,
            fontWeight = FontWeight.ExtraBold
        )
        Text(
            "BATTERY ANALYSIS",
            color = Blue,
            fontSize = 19.sp,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text("Rizq Yahya Fadl", color = Navy, fontSize = 16.sp)

        Spacer(modifier = Modifier.height(35.dp))

        HomeButton("＋", "اختبار جديد", "إدخال قراءات البطارية", onNewTest)
        HomeButton("▣", "الاختبارات المحفوظة", "عرض الاختبارات السابقة", onSaved)
        HomeButton("▥", "تحليل النتائج", "الأخطاء والرسوم والمقارنة", onAnalysis)
        HomeButton("⚙", "الإعدادات", "أنواع البطاريات ومعاملات B", onSettings)

        Spacer(modifier = Modifier.height(30.dp))
        Text(
            "Smart Battery Analysis\nfor Better Decisions",
            color = Navy,
            fontSize = 15.sp,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(20.dp))
        Text(
            "Developed in Yemen – Independent Research",
            color = Color.Gray,
            fontSize = 11.sp,
            textAlign = TextAlign.Center
        )
    }
}

@Composable
fun HomeButton(
    symbol: String,
    title: String,
    description: String,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 7.dp),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
        onClick = onClick
    ) {
        Row(
            modifier = Modifier.padding(18.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                symbol,
                color = Green,
                fontSize = 30.sp,
                modifier = Modifier.padding(end = 16.dp)
            )
            Column {
                Text(title, color = Navy, fontWeight = FontWeight.Bold, fontSize = 17.sp)
                Text(description, color = Color.Gray, fontSize = 12.sp)
            }
        }
    }
}

@Composable
fun NewTestScreen() {
    var testName by remember { mutableStateOf("") }
    var batteryName by remember { mutableStateOf("") }
    var batteryNumber by remember { mutableStateOf("") }
    var stageNumber by remember { mutableStateOf("") }
    var v0 by remember { mutableStateOf("") }
    var r0 by remember { mutableStateOf("") }
    var current by remember { mutableStateOf("") }
    var iref by remember { mutableStateOf("") }
    var temperature by remember { mutableStateOf("25") }
    var measuredVoltage by remember { mutableStateOf("") }
    var batteryType by remember { mutableStateOf("LiFePO4") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        Text("معلومات الاختبار", color = Navy, fontSize = 18.sp, fontWeight = FontWeight.Bold)

        InputField("اسم الاختبار", testName) { testName = it }
        InputField("رقم البطارية", batteryNumber) { batteryNumber = it }
        InputField("اسم البطارية أو الموديل", batteryName) { batteryName = it }
        InputField("رقم المرحلة", stageNumber) { stageNumber = it }

        Text("نوع البطارية", color = Navy, fontWeight = FontWeight.Bold)
        var expanded by remember { mutableStateOf(false) }

        Box {
            OutlinedButton(
                onClick = { expanded = true },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(batteryType)
            }
            DropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false }
            ) {
                listOf("LiFePO4", "Li-ion", "Lead-Acid", "Gel").forEach {
                    DropdownMenuItem(
                        text = { Text(it) },
                        onClick = {
                            batteryType = it
                            expanded = false
                        }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))
        Text("بيانات نموذج MII", color = Navy, fontSize = 18.sp, fontWeight = FontWeight.Bold)

        InputField("V0 – الجهد الابتدائي (V)", v0) { v0 = it }
        InputField("R0 – المقاومة الابتدائية (Ω)", r0) { r0 = it }
        InputField("I – تيار التشغيل (A) سالب للتفريغ", current) { current = it }
        InputField("Iref – التيار المرجعي (A)", iref) { iref = it }
        InputField("درجة الحرارة (°C)", temperature) { temperature = it }
        InputField("Vmeas – الجهد المقاس (V)", measuredVoltage) { measuredVoltage = it }

        Spacer(modifier = Modifier.height(15.dp))
        Text(
            "سيتم إضافة حساب الجهد المتوقع وحفظ القراءات في المرحلة التالية.",
            color = Blue,
            fontSize = 14.sp
        )
        Spacer(modifier = Modifier.height(25.dp))
    }
}

@Composable
fun InputField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit
) {
    Column(modifier = Modifier.padding(vertical = 6.dp)) {
        Text(label, color = Navy, fontSize = 13.sp)
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )
    }
}

@Composable
fun SettingsScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {
        Text(
            "إعدادات معاملات المعايرة B",
            color = Navy,
            fontSize = 19.sp,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(15.dp))
        Text("LiFePO4: 0.50 عند 25°C")
        Text("Li-ion: 0.35 عند 25°C")
        Spacer(modifier = Modifier.height(15.dp))
        Text(
            "سيتم إضافة إمكانية تعديل المعاملات وإضافة أنواع بطاريات جديدة.",
            color = Color.Gray
        )
    }
}

@Composable
fun EmptySection(message: String) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            message,
            color = Navy,
            fontSize = 17.sp,
            textAlign = TextAlign.Center
        )
    }
}
