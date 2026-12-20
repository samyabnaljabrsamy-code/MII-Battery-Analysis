
package com.mii.batteryanalysis

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.ViewModelProvider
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
import com.mii.batteryanalysis.data.MiiViewModel
import com.mii.batteryanalysis.data.TestEntity
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

private val Navy = Color(0xFF102A43)
private val Blue = Color(0xFF1976D2)
private val Green = Color(0xFF239B68)
private val LightBackground = Color(0xFFF3F6FA)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val miiViewModel =
            ViewModelProvider(this)[MiiViewModel::class.java]

        setContent {
            MIIApp(miiViewModel)
        }
    }
}

@Composable
fun MIIApp(viewModel: MiiViewModel) {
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
                    "new" -> NewTestScreen(
                        viewModel = viewModel,
                        onSaved = {
                            currentScreen = "saved"
                        }
                    )

                    "saved" -> SavedTestsScreen(viewModel)

                    "analysis" -> EmptySection(
                        "ستظهر هنا أدوات تحليل القراءات والرسوم البيانية"
                    )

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

        HomeButton("＋", "اختبار جديد", "إدخال بيانات البطارية", onNewTest)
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
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 3.dp
        ),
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
                Text(
                    title,
                    color = Navy,
                    fontWeight = FontWeight.Bold,
                    fontSize = 17.sp
                )

                Text(
                    description,
                    color = Color.Gray,
                    fontSize = 12.sp
                )
            }
        }
    }
}

@Composable
fun NewTestScreen(
    viewModel: MiiViewModel,
    onSaved: () -> Unit
) {
    var testName by remember { mutableStateOf("") }
    var batteryName by remember { mutableStateOf("") }
    var batteryNumber by remember { mutableStateOf("") }
    var stageNumber by remember { mutableStateOf("") }
    var batteryType by remember { mutableStateOf("LiFePO4") }
    var expanded by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf("") }
    var isSaving by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        Text(
            "معلومات الاختبار",
            color = Navy,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold
        )

        InputField("اسم الاختبار", testName) {
            testName = it
            errorMessage = ""
        }

        InputField("رقم البطارية", batteryNumber) {
            batteryNumber = it
        }

        InputField("اسم البطارية أو الموديل", batteryName) {
            batteryName = it
        }

        InputField("رقم المرحلة", stageNumber) {
            stageNumber = it
        }

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            "نوع البطارية",
            color = Navy,
            fontWeight = FontWeight.Bold
        )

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
                listOf(
                    "LiFePO4",
                    "Li-ion",
                    "Lead-Acid",
                    "Gel"
                ).forEach { type ->
                    DropdownMenuItem(
                        text = { Text(type) },
                        onClick = {
                            batteryType = type
                            expanded = false
                        }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(25.dp))

        if (errorMessage.isNotEmpty()) {
            Text(
                errorMessage,
                color = Color.Red,
                fontSize = 13.sp
            )

            Spacer(modifier = Modifier.height(10.dp))
        }

        Button(
            onClick = {
                val stage = stageNumber.toIntOrNull()

                if (testName.isBlank()) {
                    errorMessage = "يرجى إدخال اسم الاختبار"
                } else if (stage == null || stage < 0) {
                    errorMessage = "يرجى إدخال رقم مرحلة صحيح"
                } else if (isSaving) {
                    return@Button
                } else {
                    isSaving = true
                    errorMessage = ""

                    val test = TestEntity(
                        testName = testName.trim(),
                        testDate = System.currentTimeMillis(),
                        batteryNumber = batteryNumber.trim(),
                        batteryName = batteryName.trim(),
                        batteryType = batteryType,
                        stageNumber = stage
                    )

                    viewModel.saveTest(test) {
                        isSaving = false
                        onSaved()
                    }
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            enabled = !isSaving,
            colors = ButtonDefaults.buttonColors(
                containerColor = Green
            )
        ) {
            Text(
                if (isSaving) "جارٍ الحفظ..." else "حفظ الاختبار",
                fontSize = 16.sp
            )
        }

        Spacer(modifier = Modifier.height(20.dp))
    }
}

@Composable
fun SavedTestsScreen(viewModel: MiiViewModel) {
    val tests by viewModel.allTests.collectAsState()

    if (tests.isEmpty()) {
        EmptySection("لا توجد اختبارات محفوظة حالياً")
    } else {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {
            Text(
                "عدد الاختبارات: ${tests.size}",
                color = Navy,
                fontWeight = FontWeight.Bold,
                fontSize = 17.sp
            )

            Spacer(modifier = Modifier.height(12.dp))

            tests.forEach { test ->
                TestCard(test)
            }
        }
    }
}

@Composable
fun TestCard(test: TestEntity) {
    val date = remember(test.testDate) {
        SimpleDateFormat(
            "yyyy-MM-dd",
            Locale.getDefault()
        ).format(Date(test.testDate))
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 2.dp
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                test.testName,
                color = Navy,
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text("التاريخ: $date")
            Text("رقم البطارية: ${test.batteryNumber}")
            Text("اسم البطارية: ${test.batteryName}")
            Text("النوع: ${test.batteryType}")
            Text("رقم المرحلة: ${test.stageNumber}")
        }
    }
}

@Composable
fun InputField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit
) {
    Column(modifier = Modifier.padding(vertical = 6.dp)) {
        Text(
            label,
            color = Navy,
            fontSize = 13.sp
        )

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
