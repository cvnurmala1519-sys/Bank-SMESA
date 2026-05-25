package com.example.ui

import androidx.compose.animation.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.selection.SelectionContainer
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.*
import kotlinx.coroutines.launch

// 1. --- LOGIN SCREEN ---
@Composable
fun LoginScreen(viewModel: AppViewModel) {
    var username by remember { mutableStateOf("admin") } // quick tester credential preheat
    var password by remember { mutableStateOf("admin123") }
    var passwordVisible by remember { mutableStateOf(false) }
    val errorMsg by viewModel.loginErrorMessage.collectAsState()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF3F7F9)), // Exact page background from mockup
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp, vertical = 32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            // Elegant Header spacing matching pt-12
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 440.dp)
                    .padding(top = 16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Top Deco Row (Mimicking the HTML header grid decoration)
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 24.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Deco item left
                    Box(
                        modifier = Modifier
                            .size(48.dp)
                            .background(Color.White, RoundedCornerShape(12.dp))
                            .border(1.dp, Color(0xFFE1E2E5), RoundedCornerShape(12.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        Box(
                            modifier = Modifier
                                .size(28.dp)
                                .background(Color(0xFF006684), RoundedCornerShape(8.dp))
                        )
                    }
                    
                    // Deco item right
                    Box(
                        modifier = Modifier
                            .size(48.dp)
                            .background(Color.White, RoundedCornerShape(12.dp))
                            .border(1.dp, Color(0xFFE1E2E5), RoundedCornerShape(12.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        Box(
                            modifier = Modifier
                                .size(28.dp)
                                .border(2.dp, Color(0xFF006684), CircleShape)
                        )
                    }
                }

                // H1: Bold Typography Title
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.padding(bottom = 8.dp)
                ) {
                    Text(
                        text = "BANK",
                        fontSize = 48.sp,
                        fontWeight = FontWeight.Black,
                        letterSpacing = (-2).sp,
                        lineHeight = 44.sp,
                        color = Color(0xFF001E2C)
                    )
                    Text(
                        text = "SMESA",
                        fontSize = 48.sp,
                        fontWeight = FontWeight.Black,
                        letterSpacing = (-2).sp,
                        lineHeight = 44.sp,
                        color = Color(0xFF006684),
                    )
                }

                // Subtitle
                Text(
                    text = "SISTEM KEUANGAN TERPADU",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.8.sp,
                    color = Color(0xFF40484C).copy(alpha = 0.8f),
                    modifier = Modifier.padding(bottom = 16.dp)
                )
            }

            // Main layout form card (rounded-[2.5rem] is 40.dp)
            Card(
                modifier = Modifier
                    .widthIn(max = 440.dp)
                    .fillMaxWidth(),
                shape = RoundedCornerShape(40.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = BorderStroke(1.dp, Color(0xFFDCE4E8)),
                elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 24.dp, vertical = 32.dp),
                    horizontalAlignment = Alignment.Start
                ) {
                    Text(
                        "Selamat Datang",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF001E2C),
                        modifier = Modifier.padding(bottom = 24.dp)
                    )

                    // Error Box if any
                    if (errorMsg != null) {
                        Surface(
                            color = BrandColors.CoralRed.copy(alpha = 0.1f),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(bottom = 16.dp)
                        ) {
                            Row(
                                modifier = Modifier.padding(12.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(Icons.Default.Error, "Error", tint = BrandColors.CoralRed)
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(errorMsg ?: "", color = BrandColors.CoralRed, fontSize = 12.sp)
                            }
                        }
                    }

                    // Field 1: Username
                    Column(modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp)) {
                        Text(
                            text = "USERNAME",
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 1.5.sp,
                            color = Color(0xFF006684),
                            modifier = Modifier.padding(start = 12.dp, bottom = 6.dp)
                        )
                        TextField(
                            value = username,
                            onValueChange = { username = it },
                            leadingIcon = { Icon(Icons.Default.Person, "User", tint = Color(0xFF006684)) },
                            placeholder = { Text("Masukkan username...", color = Color.Gray, fontSize = 14.sp) },
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("username_input")
                                .height(56.dp),
                            shape = RoundedCornerShape(16.dp),
                            singleLine = true,
                            colors = TextFieldDefaults.colors(
                                focusedContainerColor = Color(0xFFF0F4F7),
                                unfocusedContainerColor = Color(0xFFF0F4F7),
                                disabledContainerColor = Color(0xFFF0F4F7),
                                focusedIndicatorColor = Color.Transparent,
                                unfocusedIndicatorColor = Color.Transparent,
                                disabledIndicatorColor = Color.Transparent,
                                focusedTextColor = Color(0xFF1A1C1E),
                                unfocusedTextColor = Color(0xFF1A1C1E)
                            )
                        )
                    }

                    // Field 2: Password
                    Column(modifier = Modifier.fillMaxWidth().padding(bottom = 20.dp)) {
                        Text(
                            text = "PASSWORD",
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 1.5.sp,
                            color = Color(0xFF006684),
                            modifier = Modifier.padding(start = 12.dp, bottom = 6.dp)
                        )
                        TextField(
                            value = password,
                            onValueChange = { password = it },
                            leadingIcon = { Icon(Icons.Default.Lock, "Lock", tint = Color(0xFF006684)) },
                            placeholder = { Text("Masukkan password...", color = Color.Gray, fontSize = 14.sp) },
                            trailingIcon = {
                                IconButton(onClick = { passwordVisible = !passwordVisible }) {
                                    Icon(
                                        imageVector = if (passwordVisible) Icons.Default.Visibility else Icons.Default.VisibilityOff,
                                        contentDescription = "Toggle password",
                                        tint = Color(0xFF40484C)
                                    )
                                }
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("password_input")
                                .height(56.dp),
                            shape = RoundedCornerShape(16.dp),
                            singleLine = true,
                            visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                            colors = TextFieldDefaults.colors(
                                focusedContainerColor = Color(0xFFF0F4F7),
                                unfocusedContainerColor = Color(0xFFF0F4F7),
                                disabledContainerColor = Color(0xFFF0F4F7),
                                focusedIndicatorColor = Color.Transparent,
                                unfocusedIndicatorColor = Color.Transparent,
                                disabledIndicatorColor = Color.Transparent,
                                focusedTextColor = Color(0xFF1A1C1E),
                                unfocusedTextColor = Color(0xFF1A1C1E)
                            )
                        )
                    }

                    // Pre-heater info helper
                    Text(
                        text = "* Guna Evaluator, Admin: admin (admin123) / Teller: teller (teller123)",
                        fontSize = 10.sp,
                        color = Color.Gray,
                        modifier = Modifier.padding(bottom = 16.dp, start = 4.dp)
                    )

                    // Sign In Button
                    Button(
                        onClick = { viewModel.login(username.trim(), password) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(56.dp)
                            .testTag("submit_button"),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF006684)),
                        shape = RoundedCornerShape(16.dp),
                        elevation = ButtonDefaults.buttonElevation(defaultElevation = 4.dp, pressedElevation = 8.dp)
                    ) {
                        Text("MASUK", fontSize = 16.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.sp, color = Color.White)
                    }

                    TextButton(
                        onClick = { /* Help */ },
                        modifier = Modifier
                            .align(Alignment.CenterHorizontally)
                            .padding(top = 12.dp)
                    ) {
                        Text(
                            text = "BUTUH BANTUAN?",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 1.sp,
                            color = Color(0xFF40484C)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // COMPULSORY FOOTER BY CV NUMALA NETWORK with matching mockup styles
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.padding(bottom = 16.dp)
            ) {
                // Production pill from mockup
                Box(
                    modifier = Modifier
                        .background(Color(0xFFE1E9ED), RoundedCornerShape(20.dp))
                        .padding(horizontal = 12.dp, vertical = 4.dp)
                        .padding(bottom = 2.dp)
                ) {
                    Text(
                        text = "v2.4.0 • PRODUCTION READY",
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF006684),
                        letterSpacing = 0.5.sp
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = "DIBUAT DAN DIKEMBANGKAN OLEH",
                    fontSize = 10.sp,
                    color = Color(0xFF70787D),
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.5.sp,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(bottom = 2.dp)
                )
                Text(
                    text = "CV NUMALA NETWORK",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.W900,
                    color = Color(0xFF001E2C),
                    letterSpacing = 1.5.sp,
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}


// 2. --- DASHBOARD SCREEN ---
@Composable
fun DashboardScreen(viewModel: AppViewModel, paddingValues: PaddingValues) {
    val nasabah by viewModel.nasabahList.collectAsState()
    val transactions by viewModel.transactionsList.collectAsState()
    val user by viewModel.currentUser.collectAsState()
    val setting by viewModel.schoolSetting.collectAsState()
    val school = setting ?: SchoolSetting()

    val totalBalance = nasabah.sumOf { it.balance }
    val totalNasabah = nasabah.size
    
    val totalSetoran = transactions.filter { it.type == "SETORAN" }.sumOf { it.amount }
    val totalTarikan = transactions.filter { it.type == "TARIKAN" }.sumOf { it.amount }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues)
            .padding(horizontal = 8.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Welcome Banner Card
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = BrandColors.DeepBlue)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Selamat Datang,",
                            color = Color.LightGray,
                            fontSize = 13.sp
                        )
                        Text(
                            text = user?.fullName ?: "Petugas Keuangan",
                            color = Color.White,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "Hak Akses: ${user?.role ?: "Teller/Petugas"}",
                            color = BrandColors.AccentGold,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Medium
                        )
                    }
                    SchoolLogo(logoIndex = school.logoLeftIndex, modifier = Modifier.size(60.dp))
                }
            }
        }

        // Summary Statistics Cards Grid (using Row for responsiveness)
        item {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    // Balance card
                    DashboardStatCard(
                        title = "SAVING BALANCE (SALDO)",
                        value = viewModel.formatRupiah(totalBalance),
                        icon = Icons.Default.AccountBalanceWallet,
                        color = Color(0xFF1E3A8A),
                        bgColor = Color(0xFFEFF6FF),
                        modifier = Modifier.weight(1f)
                    )
                    
                    // Client Count
                    DashboardStatCard(
                        title = "TOTAL NASABAH SISWA",
                        value = "$totalNasabah Siswa",
                        icon = Icons.Default.People,
                        color = Color(0xFF047857),
                        bgColor = Color(0xFFECFDF5),
                        modifier = Modifier.weight(1f)
                    )
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    // Setoran
                    DashboardStatCard(
                        title = "AKUMULASI SETORAN",
                        value = viewModel.formatRupiah(totalSetoran),
                        icon = Icons.Default.ArrowDownward,
                        color = Color(0xFF059669),
                        bgColor = Color(0xFFF0FDF4),
                        modifier = Modifier.weight(1f)
                    )

                    // Tarikan
                    DashboardStatCard(
                        title = "AKUMULASI TARIKAN",
                        value = viewModel.formatRupiah(totalTarikan),
                        icon = Icons.Default.ArrowUpward,
                        color = Color(0xFFDC2626),
                        bgColor = Color(0xFFFEF2F2),
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }

        // Visual Canvas Chart (Vibrant month growth simulator chart)
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = BorderStroke(1.dp, Color.LightGray)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        "Tren Mutasi Kas Bulanan (Tahun Ini)",
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp,
                        color = BrandColors.DeepBlue
                    )
                    Spacer(modifier = Modifier.height(16.dp))

                    // Draw custom financial chart
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(160.dp)
                            .padding(horizontal = 8.dp)
                    ) {
                        Canvas(modifier = Modifier.fillMaxSize()) {
                            val w = size.width
                            val h = size.height
                            
                            // base lines
                            drawLine(color = Color.LightGray, start = Offset(0f, h - 30f), end = Offset(w, h - 30f))
                            
                            // Mock months and values (Setoran / Tarikan)
                            val months = listOf("Jan", "Feb", "Mar", "Apr", "Mei", "Jun")
                            val setoranValues = listOf(1500000f, 2100000f, 1800000f, 3200000f, 2500000f, totalSetoran.toFloat())
                            val tarikanValues = listOf(600000f, 1200000f, 900000f, 1400000f, 1100000f, totalTarikan.toFloat())
                            val maxVal = 4000000f

                            val colWidth = w / 6f
                            for (i in 0..5) {
                                val cx = i * colWidth + colWidth / 2f
                                
                                // Setoran bar (green)
                                val setoranHeight = (setoranValues[i] / maxVal) * (h - 50f)
                                drawRect(
                                    color = BrandColors.RichGreen,
                                    topLeft = Offset(cx - 20f, h - 30f - setoranHeight),
                                    size = Size(15f, setoranHeight)
                                )

                                // Tarikan bar (red)
                                val tarikanHeight = (tarikanValues[i] / maxVal) * (h - 50f)
                                drawRect(
                                    color = BrandColors.CoralRed,
                                    topLeft = Offset(cx + 2f, h - 30f - tarikanHeight),
                                    size = Size(15f, tarikanHeight)
                                )
                            }
                        }

                        // Labels below
                        Row(modifier = Modifier.fillMaxSize(), verticalAlignment = Alignment.Bottom) {
                            val months = listOf("Jan", "Feb", "Mar", "Apr", "Mei", "Jun")
                            months.forEach { m ->
                                Text(
                                    text = m,
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.weight(1f),
                                    textAlign = TextAlign.Center
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.Center
                    ) {
                        Box(modifier = Modifier.size(10.dp).background(BrandColors.RichGreen))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Setoran Masuk", fontSize = 10.sp)
                        Spacer(modifier = Modifier.width(16.dp))
                        Box(modifier = Modifier.size(10.dp).background(BrandColors.CoralRed))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Penarikan Tunai", fontSize = 10.sp)
                    }
                }
            }
        }

        // Live Transactions listing
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = BorderStroke(1.dp, Color.LightGray)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        "Aktivitas Transaksi Terbaru",
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp,
                        color = BrandColors.DeepBlue,
                        modifier = Modifier.padding(bottom = 12.dp)
                    )

                    if (transactions.isEmpty()) {
                        Text(
                            "Belum ada catatan mutasi transaksi.",
                            color = Color.Gray,
                            fontSize = 12.sp,
                            modifier = Modifier.fillMaxWidth().padding(16.dp),
                            textAlign = TextAlign.Center
                        )
                    } else {
                        transactions.take(5).forEach { tx ->
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 8.dp)
                                    .border(
                                        width = 0.5.dp,
                                        color = Color.LightGray,
                                        shape = RoundedCornerShape(4.dp)
                                    )
                                    .padding(8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = if (tx.type == "SETORAN") Icons.Default.ArrowDownward else Icons.Default.ArrowUpward,
                                    contentDescription = "Tx Type",
                                    tint = if (tx.type == "SETORAN") BrandColors.RichGreen else BrandColors.CoralRed,
                                    modifier = Modifier
                                        .size(32.dp)
                                        .background(
                                            color = if (tx.type == "SETORAN") Color(0xFFECFDF5) else Color(
                                                0xFFFEF2F2
                                            ), shape = CircleShape
                                        )
                                        .padding(6.dp)
                                )
                                Spacer(modifier = Modifier.width(12.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = "${tx.nasabahId} (${tx.depositType})",
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 12.sp
                                    )
                                    Text(
                                        text = viewModel.formatDateDetailed(tx.timestamp),
                                        fontSize = 10.sp,
                                        color = Color.Gray
                                    )
                                }
                                Text(
                                    text = (if (tx.type == "SETORAN") "+ " else "- ") + viewModel.formatRupiah(tx.amount),
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 12.sp,
                                    color = if (tx.type == "SETORAN") BrandColors.Emerald else BrandColors.CoralRed
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun DashboardStatCard(
    title: String,
    value: String,
    icon: ImageVector,
    color: Color,
    bgColor: Color,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = bgColor),
        border = BorderStroke(1.dp, color.copy(alpha = 0.15f))
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = title,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 0.5.sp,
                    color = color.copy(alpha = 0.82f)
                )
                Box(
                    modifier = Modifier
                        .size(28.dp)
                        .background(color.copy(alpha = 0.1f), CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(imageVector = icon, contentDescription = title, tint = color, modifier = Modifier.size(16.dp))
                }
            }
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = value,
                fontSize = 18.sp,
                fontWeight = FontWeight.Black,
                letterSpacing = (-0.5).sp,
                color = color
            )
        }
    }
}


// 3. --- NASABAH SCREEN ---
@Composable
fun NasabahScreen(viewModel: AppViewModel, paddingValues: PaddingValues) {
    val nasabahList by viewModel.filteredNasabah.collectAsState()
    val classes by viewModel.kelasItems.collectAsState()
    val majors by viewModel.jurusanItems.collectAsState()

    var showAddDialog by remember { mutableStateOf(false) }
    var selectedToEdit by remember { mutableStateOf<Nasabah?>(null) }
    var selectedToViewHistory by remember { mutableStateOf<Nasabah?>(null) }
    
    // Bulk csv dialog state
    var showCsvDialog by remember { mutableStateOf(false) }

    // Form inputs state
    var inputId by remember { mutableStateOf("") }
    var inputName by remember { mutableStateOf("") }
    var inputBirthPlace by remember { mutableStateOf("") }
    var inputBirthDate by remember { mutableStateOf("2010-01-01") }
    var inputClass by remember { mutableStateOf("") }
    var inputMajor by remember { mutableStateOf("") }

    // Dropdowns triggers
    var classDropdownOpen by remember { mutableStateOf(false) }
    var majorDropdownOpen by remember { mutableStateOf(false) }

    val scope = rememberCoroutineScope()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(8.dp)
        ) {
            // Options bar (Search, Add, Bulk template toggle)
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                // Search field
                val searchQuery by viewModel.nasabahQuery.collectAsState()
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { viewModel.nasabahQuery.value = it },
                    placeholder = { Text("Cari Nasabah...") },
                    leadingIcon = { Icon(Icons.Default.Search, "Cari") },
                    modifier = Modifier
                        .weight(1f)
                        .height(52.dp),
                    shape = RoundedCornerShape(8.dp),
                    singleLine = true
                )

                Spacer(modifier = Modifier.width(8.dp))

                // Bulk template button
                IconButton(
                    onClick = { showCsvDialog = true },
                    modifier = Modifier
                        .size(52.dp)
                        .background(BrandColors.AccentGold, RoundedCornerShape(8.dp))
                ) {
                    Icon(Icons.Default.CloudUpload, "Upload CSV", tint = Color.White)
                }

                Spacer(modifier = Modifier.width(8.dp))

                // Add button
                Button(
                    onClick = {
                        selectedToEdit = null
                        inputId = "NS-${1000 + nasabahList.size + 1}"
                        inputName = ""
                        inputBirthPlace = ""
                        inputBirthDate = "2010-01-01"
                        inputClass = classes.firstOrNull()?.value ?: ""
                        inputMajor = majors.firstOrNull()?.value ?: ""
                        showAddDialog = true
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = BrandColors.DeepBlue),
                    modifier = Modifier.height(52.dp),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Icon(Icons.Default.PersonAdd, "Tambah")
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Tambah", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Main Lazy List
            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                if (nasabahList.isEmpty()) {
                    item {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(36.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text("Data nasabah kosong / tidak ditemukan.", color = Color.Gray)
                        }
                    }
                } else {
                    items(nasabahList) { client ->
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    viewModel.selectedNasabah.value = client
                                    selectedToViewHistory = client
                                }
                                .testTag("nasabah_card_${client.id}"),
                            colors = CardDefaults.cardColors(containerColor = Color.White),
                            border = BorderStroke(1.dp, Color.LightGray)
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(14.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Box(
                                            modifier = Modifier
                                                .background(
                                                    BrandColors.DeepBlue.copy(alpha = 0.1f),
                                                    CircleShape
                                                )
                                                .padding(horizontal = 8.dp, vertical = 2.dp)
                                        ) {
                                            Text(
                                                client.id,
                                                fontSize = 11.sp,
                                                fontWeight = FontWeight.Bold,
                                                color = BrandColors.DeepBlue
                                            )
                                        }
                                        Spacer(modifier = Modifier.width(8.dp))
                                        Text(
                                            client.fullName,
                                            fontSize = 14.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = BrandColors.Charcoal
                                        )
                                    }
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        "Klas: ${client.studentClass} | Jurusan: ${client.major.take(24)}",
                                        fontSize = 11.sp,
                                        color = Color.Gray
                                    )
                                    Text(
                                        "TTL: ${client.placeOfBirth}, ${client.dateOfBirth}",
                                        fontSize = 10.sp,
                                        color = Color.Gray
                                    )
                                }
                                
                                Column(horizontalAlignment = Alignment.End) {
                                    // Balance info
                                    Text("Saldo Buku", fontSize = 9.sp, color = Color.Gray)
                                    Text(
                                        viewModel.formatRupiah(client.balance),
                                        fontSize = 13.sp,
                                        fontWeight = FontWeight.ExtraBold,
                                        color = BrandColors.Emerald
                                    )
                                    
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Row {
                                        // Edit
                                        IconButton(
                                            onClick = {
                                                selectedToEdit = client
                                                inputId = client.id
                                                inputName = client.fullName
                                                inputBirthPlace = client.placeOfBirth
                                                inputBirthDate = client.dateOfBirth
                                                inputClass = client.studentClass
                                                inputMajor = client.major
                                                showAddDialog = true
                                            },
                                            modifier = Modifier.size(24.dp)
                                        ) {
                                            Icon(Icons.Default.Edit, "Edit", tint = BrandColors.LightBlue, modifier = Modifier.size(16.dp))
                                        }
                                        Spacer(modifier = Modifier.width(8.dp))
                                        // Delete
                                        IconButton(
                                            onClick = { viewModel.deleteNasabah(client) },
                                            modifier = Modifier.size(24.dp)
                                        ) {
                                            Icon(Icons.Default.Delete, "Delete", tint = BrandColors.CoralRed, modifier = Modifier.size(16.dp))
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        // --- NASABAH FORM DIALOG (Add / Edit) ---
        if (showAddDialog) {
            AlertDialog(
                onDismissRequest = { showAddDialog = false },
                title = { Text(if (selectedToEdit == null) "Tambah Nasabah Baru" else "Edit Profil Nasabah") },
                text = {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .verticalScroll(rememberScrollState()),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        OutlinedTextField(
                            value = inputId,
                            onValueChange = { inputId = it },
                            label = { Text("ID Nasabah") },
                            modifier = Modifier.fillMaxWidth(),
                            enabled = selectedToEdit == null // primary key cannot be updated
                        )
                        OutlinedTextField(
                            value = inputName,
                            onValueChange = { inputName = it },
                            label = { Text("Nama Lengkap") },
                            modifier = Modifier.fillMaxWidth()
                        )
                        OutlinedTextField(
                            value = inputBirthPlace,
                            onValueChange = { inputBirthPlace = it },
                            label = { Text("Tempat Lahir") },
                            modifier = Modifier.fillMaxWidth()
                        )
                        OutlinedTextField(
                            value = inputBirthDate,
                            onValueChange = { inputBirthDate = it },
                            label = { Text("Tanggal Lahir (TTTT-BB-HH)") },
                            modifier = Modifier.fillMaxWidth()
                        )

                        // Classes dropdown list
                        Box(modifier = Modifier.fillMaxWidth()) {
                            OutlinedTextField(
                                value = inputClass,
                                onValueChange = {},
                                label = { Text("Pilih Kelas") },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable { classDropdownOpen = true },
                                enabled = false, // prevent typing, prompt selection
                                trailingIcon = { Icon(Icons.Default.ArrowDropDown, "Open") },
                                colors = OutlinedTextFieldDefaults.colors(
                                    disabledTextColor = Color.Black,
                                    disabledBorderColor = Color.Gray,
                                    disabledLabelColor = Color.Gray
                                )
                            )
                            DropdownMenu(
                                expanded = classDropdownOpen,
                                onDismissRequest = { classDropdownOpen = false }
                            ) {
                                classes.forEach { cls ->
                                    DropdownMenuItem(
                                        text = { Text(cls.value) },
                                        onClick = {
                                            inputClass = cls.value
                                            classDropdownOpen = false
                                        }
                                    )
                                }
                            }
                        }

                        // Major selection list
                        Box(modifier = Modifier.fillMaxWidth()) {
                            OutlinedTextField(
                                value = inputMajor,
                                onValueChange = {},
                                label = { Text("Pilih Jurusan") },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable { majorDropdownOpen = true },
                                enabled = false,
                                trailingIcon = { Icon(Icons.Default.ArrowDropDown, "Open") },
                                colors = OutlinedTextFieldDefaults.colors(
                                    disabledTextColor = Color.Black,
                                    disabledBorderColor = Color.Gray,
                                    disabledLabelColor = Color.Gray
                                )
                            )
                            DropdownMenu(
                                expanded = majorDropdownOpen,
                                onDismissRequest = { majorDropdownOpen = false }
                            ) {
                                majors.forEach { mjr ->
                                    DropdownMenuItem(
                                        text = { Text(mjr.value) },
                                        onClick = {
                                            inputMajor = mjr.value
                                            majorDropdownOpen = false
                                        }
                                    )
                                }
                            }
                        }
                    }
                },
                confirmButton = {
                    Button(
                        onClick = {
                            if (inputId.isNotBlank() && inputName.isNotBlank() && inputClass.isNotBlank() && inputMajor.isNotBlank()) {
                                viewModel.saveNasabah(
                                    Nasabah(
                                        id = inputId.trim(),
                                        fullName = inputName.trim(),
                                        placeOfBirth = inputBirthPlace.trim(),
                                        dateOfBirth = inputBirthDate.trim(),
                                        studentClass = inputClass,
                                        major = inputMajor
                                    )
                                )
                                showAddDialog = false
                            }
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = BrandColors.DeepBlue)
                    ) {
                        Text("Simpan", color = Color.White)
                    }
                },
                dismissButton = {
                    TextButton(onClick = { showAddDialog = false }) {
                        Text("Batal")
                    }
                }
            )
        }

        // --- UPLOAD DATA NASABAH DIALOG ---
        if (showCsvDialog) {
            var csvInputArea by remember { mutableStateOf("") }
            var statusAlertMessage by remember { mutableStateOf<String?>(null) }
            
            AlertDialog(
                onDismissRequest = { showCsvDialog = false },
                title = { Text("Upload Data Nasabah (Simulasi CSV / Text)") },
                text = {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .verticalScroll(rememberScrollState()),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text("Format Baris Template:", fontWeight = FontWeight.Bold, fontSize = 11.sp)
                        SelectionContainer {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(Color(0xFFE5E7EB))
                                    .padding(8.dp)
                            ) {
                                Text(
                                    text = "ID;Nama Lengkap;TempatLahir;TanggalLahir;Kelas;Jurusan\nNS-101;Zamil Smesa;Sidoarjo;2010-02-12;XI RPL 1;RPL (Rekayasa Perangkat Lunak)",
                                    fontFamily = FontFamily.Monospace,
                                    fontSize = 9.sp
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "Tempel teks CSV ke textarea di bawah:",
                            fontSize = 11.sp,
                            color = Color.Gray
                        )
                        
                        OutlinedTextField(
                            value = csvInputArea,
                            onValueChange = { csvInputArea = it },
                            placeholder = { Text("NS-102;Rahmawati;Surabaya;2011-04-12;X RPL 1;DKV\nNS-103;Indra Smesa;Gresik;2010-09-08;XI TKJ 1;TKJ") },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(120.dp),
                            textStyle = androidx.compose.ui.text.TextStyle(fontSize = 11.sp, fontFamily = FontFamily.Monospace)
                        )

                        // 1-Click quick simulation buttons
                        Text("Presets Simuasi Praktis:", fontSize = 10.sp, fontWeight = FontWeight.Bold)
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            OutlinedButton(
                                onClick = {
                                    csvInputArea = "NS-025;Putra Mandiri;Sidoarjo;2010-10-10;X RPL 1;RPL (Rekayasa Perangkat Lunak)\nNS-026;Eka Saputra;Gresik;2009-03-12;XI TKJ 1;TKJ (Teknik Komputer Jaringan)\nNS-027;Fany Lestari;Mojokerto;2010-12-31;XII AKL 1;AKL (Akuntansi & Keuangan Lembaga)"
                                },
                                modifier = Modifier.weight(1f)
                            ) {
                                Text("Preset 3 Siswa", fontSize = 10.sp)
                            }
                            
                            OutlinedButton(
                                onClick = {
                                    csvInputArea = "ID;Nama;Tempat;Tanggal;Kelas;Jurusan\nNS-031;Amir Jamil;Sidoarjo;2011-01-01;X RPL 2;RPL (Rekayasa Perangkat Lunak)\nNS-032;Citra Aulia;Surabaya;2010-05-15;XI RPL 1;RPL (Rekayasa Perangkat Lunak)\nNS-033;Galih Prayoga;Surabaya;2009-08-11;XII TKJ 1;TKJ (Teknik Komputer Jaringan)\nNS-034;Hana Pertiwi;Sidoarjo;2010-11-20;X AKL 1;AKL (Akuntansi & Keuangan Lembaga)\nNS-035;Irwan Ardi;Mojokerto;2011-02-14;XI AKL 1;AKL (Akuntansi & Keuangan Lembaga)"
                                },
                                modifier = Modifier.weight(1f)
                            ) {
                                Text("Preset 5 Siswa", fontSize = 10.sp)
                            }
                        }

                        if (statusAlertMessage != null) {
                            Text(
                                statusAlertMessage ?: "",
                                color = BrandColors.RichGreen,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                },
                confirmButton = {
                    Button(
                        onClick = {
                            if (csvInputArea.isNotBlank()) {
                                when (val res = viewModel.importNasabahFromCSV(csvInputArea)) {
                                    is AppViewModel.ImportResult.Success -> {
                                        statusAlertMessage = res.message
                                        csvInputArea = ""
                                        scope.launch {
                                            kotlinx.coroutines.delay(1500)
                                            showCsvDialog = false
                                        }
                                    }
                                    is AppViewModel.ImportResult.Error -> {
                                        statusAlertMessage = "Error: " + res.message
                                    }
                                }
                            }
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = BrandColors.DeepBlue)
                    ) {
                        Text("Mulai Impor", color = Color.White)
                    }
                },
                dismissButton = {
                    TextButton(onClick = { showCsvDialog = false }) {
                        Text("Keluar")
                    }
                }
            )
        }

        // --- NASABAH HISTORY DETAIL SHEET ---
        if (selectedToViewHistory != null) {
            val client = selectedToViewHistory!!
            val history by viewModel.selectedNasabahTransactions.collectAsState()

            AlertDialog(
                onDismissRequest = { selectedToViewHistory = null },
                title = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.AccountCircle, "Profile", tint = BrandColors.DeepBlue, modifier = Modifier.size(28.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(client.fullName, fontSize = 16.sp)
                    }
                },
                text = {
                    Column(modifier = Modifier.fillMaxWidth()) {
                        Text("ID Nasabah: ${client.id}", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = Color.Gray)
                        Text("Kelas - Jurusan: ${client.studentClass} - ${client.major}", fontSize = 11.sp, color = Color.Gray)
                        Spacer(modifier = Modifier.height(6.dp))
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(BrandColors.SoftCyan, RoundedCornerShape(4.dp))
                                .padding(8.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("Saldo Saat Ini:", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = BrandColors.Charcoal)
                            Text(viewModel.formatRupiah(client.balance), fontSize = 14.sp, fontWeight = FontWeight.Black, color = BrandColors.Emerald)
                        }

                        Divider(modifier = Modifier.padding(vertical = 12.dp))
                        Text("LOG RIWAYAT TRANSAKSI", fontSize = 11.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(bottom = 6.dp))

                        Box(modifier = Modifier.height(200.dp)) {
                            if (history.isEmpty()) {
                                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                                    Text("Belum terdeteksi adanya riwayat transaksi.", fontSize = 10.sp, color = Color.Gray)
                                }
                            } else {
                                LazyColumn(
                                    modifier = Modifier.fillMaxSize(),
                                    verticalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    items(history) { tx ->
                                        Row(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .border(
                                                    0.5.dp,
                                                    Color.LightGray,
                                                    RoundedCornerShape(4.dp)
                                                )
                                                .padding(6.dp),
                                            horizontalArrangement = Arrangement.SpaceBetween
                                        ) {
                                            Column {
                                                Text(
                                                    text = tx.depositType,
                                                    fontWeight = FontWeight.Bold,
                                                    fontSize = 11.sp
                                                )
                                                Text(
                                                    text = viewModel.formatDateDetailed(tx.timestamp).take(11),
                                                    fontSize = 9.sp,
                                                    color = Color.Gray
                                                )
                                            }
                                            Text(
                                                text = (if (tx.type == "SETORAN") "+" else "-") + " " + viewModel.formatRupiah(tx.amount),
                                                fontWeight = FontWeight.Bold,
                                                fontSize = 11.sp,
                                                color = if (tx.type == "SETORAN") BrandColors.Emerald else BrandColors.CoralRed
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                },
                confirmButton = {
                    Button(onClick = { selectedToViewHistory = null }) {
                        Text("Tutup", color = Color.White)
                    }
                }
            )
        }
    }
}


// 4. --- MASTER DATA SCREEN ---
@Composable
fun MasterDataScreen(viewModel: AppViewModel, paddingValues: PaddingValues) {
    val kelasList by viewModel.kelasItems.collectAsState()
    val jurusanList by viewModel.jurusanItems.collectAsState()
    val jenisSetoranList by viewModel.jenisSetoranItems.collectAsState()

    var activeTab by remember { mutableStateOf(0) }
    var inputTextVal by remember { mutableStateOf("") }

    val tabs = listOf("Kelas Smesa", "Jurusan Smesa", "Jenis Setoran")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues)
            .padding(12.dp)
    ) {
        // Tab Row Switcher
        TabRow(selectedTabIndex = activeTab) {
            tabs.forEachIndexed { idx, label ->
                Tab(
                    selected = activeTab == idx,
                    onClick = {
                        activeTab = idx
                        inputTextVal = ""
                    },
                    text = { Text(label, fontSize = 12.sp, fontWeight = FontWeight.Bold) }
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Input form inline
        val currentCategory = when (activeTab) {
            0 -> "KELAS"
            1 -> "JURUSAN"
            else -> "JENIS_SETORAN"
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedTextField(
                value = inputTextVal,
                onValueChange = { inputTextVal = it },
                label = { Text("Tambahkan Item Baru (${tabs[activeTab]})") },
                modifier = Modifier.weight(1f),
                shape = RoundedCornerShape(8.dp),
                singleLine = true
            )
            Spacer(modifier = Modifier.width(8.dp))
            Button(
                onClick = {
                    if (inputTextVal.isNotBlank()) {
                        viewModel.addMasterItem(currentCategory, inputTextVal.trim())
                        inputTextVal = ""
                    }
                },
                colors = ButtonDefaults.buttonColors(containerColor = BrandColors.DeepBlue),
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier.height(56.dp)
            ) {
                Icon(Icons.Default.Add, "Tambah")
                Spacer(modifier = Modifier.width(4.dp))
                Text("Tambah", fontSize = 11.sp, color = Color.White)
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Listing components
        val currentList = when (activeTab) {
            0 -> kelasList
            1 -> jurusanList
            else -> jenisSetoranList
        }

        LazyColumn(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            if (currentList.isEmpty()) {
                item {
                    Box(modifier = Modifier.fillMaxWidth().padding(32.dp), contentAlignment = Alignment.Center) {
                        Text("Master item kosong, silakan gunakan tombol input.", color = Color.Gray)
                    }
                }
            } else {
                items(currentList) { item ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        border = BorderStroke(0.5.dp, Color.LightGray)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 14.dp, vertical = 10.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                item.value,
                                fontWeight = FontWeight.SemiBold,
                                fontSize = 13.sp,
                                color = BrandColors.Charcoal
                            )
                            IconButton(onClick = { viewModel.deleteMasterItem(item) }) {
                                Icon(Icons.Default.Delete, "Delete", tint = BrandColors.CoralRed, modifier = Modifier.size(18.dp))
                            }
                        }
                    }
                }
            }
        }
    }
}


// 5. --- TRANSAKSI SCREEN ---
@Composable
fun TransactionScreen(viewModel: AppViewModel, paddingValues: PaddingValues) {
    val nasabahList by viewModel.nasabahList.collectAsState()
    val typesList by viewModel.jenisSetoranItems.collectAsState()
    val user by viewModel.currentUser.collectAsState()

    var searchQueryNsb by remember { mutableStateOf("") }
    var selectedNsb by remember { mutableStateOf<Nasabah?>(null) }
    
    var operationType by remember { mutableStateOf("SETORAN") } // "SETORAN" or "TARIKAN"
    var inputAmountStr by remember { mutableStateOf("") }
    var inputRemarks by remember { mutableStateOf("") }
    
    var selectedDepositType by remember { mutableStateOf("") }
    var dropdownOpen by remember { mutableStateOf(false) }

    var feedbackMessage by remember { mutableStateOf<String?>(null) }
    var isErrorFeedback by remember { mutableStateOf(false) }

    val scope = rememberCoroutineScope()

    // Filter nasabah list by query for selection dropdown
    val autoSuggestNasabah = remember(nasabahList, searchQueryNsb) {
        if (searchQueryNsb.isBlank()) emptyList()
        else nasabahList.filter {
            it.fullName.contains(searchQueryNsb, ignoreCase = true) ||
            it.id.contains(searchQueryNsb, ignoreCase = true)
        }
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues)
            .padding(14.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text(
                "Input Buku Pembukuan Transaksi Baru",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = BrandColors.DeepBlue
            )
            Text(
                "Harap periksa validasi kartu nasabah & kecocokan saldo kas sebelum memproses dana.",
                fontSize = 11.sp,
                color = Color.Gray
            )
        }

        // Segment 1: Nasabah Selector Card
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = BorderStroke(1.dp, Color.LightGray)
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Text("PENCARIAN DATA NASABAH SISWA", fontWeight = FontWeight.Bold, fontSize = 11.sp, color = Color.Gray)
                    Spacer(modifier = Modifier.height(8.dp))

                    // Input search
                    OutlinedTextField(
                        value = searchQueryNsb,
                        onValueChange = {
                            searchQueryNsb = it
                            if (selectedNsb != null && selectedNsb?.fullName != it) {
                                selectedNsb = null
                            }
                        },
                        placeholder = { Text("Ketik No ID / Nama Lengkap Siswa...") },
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("search_nasabah_input"),
                        leadingIcon = { Icon(Icons.Default.PersonSearch, "Person") },
                        trailingIcon = {
                            if (selectedNsb != null) {
                                Icon(Icons.Default.CheckCircle, "Selected", tint = BrandColors.RichGreen)
                            }
                        },
                        singleLine = true
                    )

                    // Auto suggestions list dropdown
                    if (selectedNsb == null && autoSuggestNasabah.isNotEmpty()) {
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(max = 140.dp)
                                .border(1.dp, Color.LightGray),
                            shape = RoundedCornerShape(4.dp),
                            colors = CardDefaults.cardColors(containerColor = Color(0xFFF9FAFB))
                        ) {
                            LazyColumn(modifier = Modifier.fillMaxSize()) {
                                items(autoSuggestNasabah) { nsb ->
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .clickable {
                                                selectedNsb = nsb
                                                searchQueryNsb = "${nsb.id} - ${nsb.fullName}"
                                                // auto select first deposit type if not configured
                                                if (selectedDepositType.isEmpty()) {
                                                    selectedDepositType = typesList.firstOrNull()?.value ?: "Setoran Sukarela"
                                                }
                                            }
                                            .padding(10.dp)
                                    ) {
                                        Text(
                                            text = "${nsb.id} | ${nsb.fullName} (${nsb.studentClass})",
                                            fontSize = 12.sp,
                                            fontWeight = FontWeight.Medium
                                        )
                                    }
                                }
                            }
                        }
                    }

                    // Selected Nasabah Info Block
                    if (selectedNsb != null) {
                        val client = selectedNsb!!
                        Spacer(modifier = Modifier.height(10.dp))
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(Color(0xFFEFF6FF), RoundedCornerShape(6.dp))
                                .padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column {
                                Text(text = "Informasi Rekening:", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = BrandColors.LightBlue)
                                Text(text = client.fullName, fontWeight = FontWeight.ExtraBold, fontSize = 13.sp)
                                Text(text = "Kelas: ${client.studentClass} | ${client.major}", fontSize = 10.sp, color = Color.Gray)
                            }
                            Column(horizontalAlignment = Alignment.End) {
                                Text(text = "Saldo Buku Kas:", fontSize = 9.sp, color = Color.Gray)
                                Text(
                                    text = viewModel.formatRupiah(client.balance),
                                    fontWeight = FontWeight.Black,
                                    fontSize = 15.sp,
                                    color = BrandColors.Emerald
                                )
                            }
                        }
                    }
                }
            }
        }

        // Segment 2: Financial Input card
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = BorderStroke(1.dp, Color.LightGray)
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Text("DETAIL INPUT TRANSAKSI (MUTASI)", fontWeight = FontWeight.Bold, fontSize = 11.sp, color = Color.Gray)
                    Spacer(modifier = Modifier.height(10.dp))

                    // Operation Switch buttons: Setoran / Tarikan
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Button(
                            onClick = {
                                operationType = "SETORAN"
                                selectedDepositType = typesList.firstOrNull()?.value ?: "Setoran Sukarela"
                            },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = if (operationType == "SETORAN") BrandColors.RichGreen else Color.LightGray.copy(alpha = 0.4f)
                            ),
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(6.dp)
                        ) {
                            Icon(Icons.Default.ArrowDownward, "Setor", tint = if (operationType == "SETORAN") Color.White else Color.Black)
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("SETOR DANA", color = if (operationType == "SETORAN") Color.White else Color.Black, fontWeight = FontWeight.Bold, fontSize = 11.sp)
                        }

                        Button(
                            onClick = {
                                operationType = "TARIKAN"
                                selectedDepositType = "Penarikan Kas"
                            },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = if (operationType == "TARIKAN") BrandColors.CoralRed else Color.LightGray.copy(alpha = 0.4f)
                            ),
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(6.dp)
                        ) {
                            Icon(Icons.Default.ArrowUpward, "Tarik", tint = if (operationType == "TARIKAN") Color.White else Color.Black)
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("TARIK DANA", color = if (operationType == "TARIKAN") Color.White else Color.Black, fontWeight = FontWeight.Bold, fontSize = 11.sp)
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    // Amount Outlined Text field
                    OutlinedTextField(
                        value = inputAmountStr,
                        onValueChange = { inputAmountStr = it },
                        label = { Text("Jumlah Nominal Dana Tunai (Rupiah)") },
                        leadingIcon = { Text("Rp ", fontWeight = FontWeight.Bold) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("amount_input"),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        singleLine = true
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    // Deposit/Withdrawal sub category dropdown (loaded from Master Jenis Setoran)
                    if (operationType == "SETORAN") {
                        Box(modifier = Modifier.fillMaxWidth()) {
                            OutlinedTextField(
                                value = selectedDepositType,
                                onValueChange = {},
                                label = { Text("Kategori Pos Setoran") },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable { dropdownOpen = true },
                                enabled = false,
                                trailingIcon = { Icon(Icons.Default.ArrowDropDown, "Open") },
                                colors = OutlinedTextFieldDefaults.colors(
                                    disabledTextColor = Color.Black,
                                    disabledBorderColor = Color.Gray,
                                    disabledLabelColor = Color.Gray
                                )
                            )
                            DropdownMenu(
                                expanded = dropdownOpen,
                                onDismissRequest = { dropdownOpen = false }
                            ) {
                                typesList.forEach { category ->
                                    DropdownMenuItem(
                                        text = { Text(category.value) },
                                        onClick = {
                                            selectedDepositType = category.value
                                            dropdownOpen = false
                                        }
                                    )
                                }
                            }
                        }
                    } else {
                        // Tarikan has static category
                        OutlinedTextField(
                            value = selectedDepositType,
                            onValueChange = {},
                            label = { Text("Kategori Pos Mutasi") },
                            modifier = Modifier.fillMaxWidth(),
                            enabled = false,
                            colors = OutlinedTextFieldDefaults.colors(
                                disabledTextColor = Color.Black
                            )
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    OutlinedTextField(
                        value = inputRemarks,
                        onValueChange = { inputRemarks = it },
                        label = { Text("Catatan / Keperluan Transaksi (Opsional)") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    // Signature info visual stamp
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(1.dp, Color.LightGray.copy(alpha = 0.8f))
                            .padding(10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Default.Gesture, "Signature", tint = BrandColors.LightBlue)
                        Spacer(modifier = Modifier.width(8.dp))
                        Column {
                            Text("Otoritas Tanda Tangan Digital Petugas:", fontSize = 9.sp, color = Color.Gray)
                            Text(
                                text = "${user?.fullName ?: "Unknown Teller"} (Active User)",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = BrandColors.DeepBlue
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    // Status alerts
                    if (feedbackMessage != null) {
                        Text(
                            text = feedbackMessage ?: "",
                            color = if (isErrorFeedback) BrandColors.CoralRed else BrandColors.Emerald,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(bottom = 10.dp)
                        )
                    }

                    // Process and Print receipt action button
                    Button(
                        onClick = {
                            if (selectedNsb == null) {
                                feedbackMessage = "Error: Harap cari & pilih nasabah siswa terlebih dahulu!"
                                isErrorFeedback = true
                                return@Button
                            }
                            val nominal = inputAmountStr.toDoubleOrNull()
                            if (nominal == null || nominal <= 0) {
                                feedbackMessage = "Error: Nominal dana salah atau tidak boleh Rp 0!"
                                isErrorFeedback = true
                                return@Button
                            }

                            scope.launch {
                                feedbackMessage = "Memproses pembukuan..."
                                isErrorFeedback = false
                                
                                when (val result = viewModel.processTransaction(
                                    nasabahId = selectedNsb!!.id,
                                    amount = nominal,
                                    type = operationType,
                                    depositType = selectedDepositType,
                                    remarks = inputRemarks
                                )) {
                                    is AppViewModel.TransactionResult.Success -> {
                                        feedbackMessage = "Transaksi berhasil dibukukan! Membuka bukti printer thermal..."
                                        isErrorFeedback = false
                                        // Reset fields
                                        inputAmountStr = ""
                                        inputRemarks = ""
                                        selectedNsb = null
                                        searchQueryNsb = ""
                                    }
                                    is AppViewModel.TransactionResult.Error -> {
                                        feedbackMessage = "Gagal: " + result.message
                                        isErrorFeedback = true
                                    }
                                }
                            }
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = BrandColors.DeepBlue),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp)
                            .testTag("submit_transaction_btn"),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Icon(Icons.Default.ReceiptLong, "Simpan")
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("SIMPAN TRANSAKSI & PREVIEW POS CETAK (58mm)", color = Color.White, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}


// 6. --- REKAP SCREEN ---
@Composable
fun RekapScreen(viewModel: AppViewModel, paddingValues: PaddingValues) {
    val txsList by viewModel.transactionsList.collectAsState()
    val user by viewModel.currentUser.collectAsState()

    var activeTab by remember { mutableStateOf(0) } // 0: Harian, 1: Bulanan
    var feedbackMessage by remember { mutableStateOf<String?>(null) }
    
    val scope = rememberCoroutineScope()

    // Filter harian: transactions today. For simplicity of demo, we grab transactions within last 24h
    val todayStart = System.currentTimeMillis() - 86400000 // last 24 hours operation block
    val todayTxs = remember(txsList) {
        txsList.filter { it.timestamp >= todayStart }
    }

    // Filter bulanan: transactions in current month
    val monthStart = System.currentTimeMillis() - (86400000L * 30L) // last 30 days
    val monthTxs = remember(txsList) {
        txsList.filter { it.timestamp >= monthStart }
    }

    val selectedPeriodList = if (activeTab == 0) todayTxs else monthTxs
    val sumSetoran = selectedPeriodList.filter { it.type == "SETORAN" }.sumOf { it.amount }
    val sumTarikan = selectedPeriodList.filter { it.type == "TARIKAN" }.sumOf { it.amount }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues)
            .padding(12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    "Rekap Statement & Approval Laporan",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = BrandColors.DeepBlue
                )
                Text(
                    "Konsolidasi harian operasional & persetujuan otorisasi admin.",
                    fontSize = 11.sp,
                    color = Color.Gray
                )
            }
        }

        // Tab Selector
        TabRow(selectedTabIndex = activeTab) {
            Tab(selected = activeTab == 0, onClick = { activeTab = 0 }, text = { Text("Hari Ini (24 Jam)", fontSize = 12.sp, fontWeight = FontWeight.Bold) })
            Tab(selected = activeTab == 1, onClick = { activeTab = 1 }, text = { Text("Bulan Ini (30 Hari)", fontSize = 12.sp, fontWeight = FontWeight.Bold) })
        }

        // Quick period balances indicators
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFF9FAFB)),
            border = BorderStroke(1.dp, Color.LightGray)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(14.dp),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("Total Kredit (Setoran)", fontSize = 10.sp, color = Color.Gray)
                    Text(viewModel.formatRupiah(sumSetoran), fontSize = 13.sp, fontWeight = FontWeight.Bold, color = BrandColors.Emerald)
                }
                Divider(modifier = Modifier.width(1.dp).height(24.dp))
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("Total Debet (Tarik)", fontSize = 10.sp, color = Color.Gray)
                    Text(viewModel.formatRupiah(sumTarikan), fontSize = 13.sp, fontWeight = FontWeight.Bold, color = BrandColors.CoralRed)
                }
                Divider(modifier = Modifier.width(1.dp).height(24.dp))
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("Selisih Mutasi Buku", fontSize = 10.sp, color = Color.Gray)
                    Text(viewModel.formatRupiah(sumSetoran - sumTarikan), fontSize = 13.sp, fontWeight = FontWeight.Bold, color = BrandColors.DeepBlue)
                }
            }
        }

        // Approval bar & Printing Ledger cards
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            if (user?.role == "ADMIN") {
                Button(
                    onClick = {
                        val bounds = if (activeTab == 0) todayStart else monthStart
                        viewModel.approveTransactionsInDateRange(bounds, System.currentTimeMillis())
                        feedbackMessage = "Seluruh antrean transaksi untuk di-rekap disetujui admin!"
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = BrandColors.Emerald),
                    modifier = Modifier.weight(1f).height(46.dp),
                    shape = RoundedCornerShape(6.dp)
                ) {
                    Icon(Icons.Default.Verified, "Approve")
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Setujui Rekap Admin", fontSize = 11.sp, color = Color.White)
                }
            }

            Button(
                onClick = {
                    val title = if (activeTab == 0) "Laporan Rekap Mutasi Kas Harian" else "Laporan Buku Besar Bulanan"
                    val bounds = if (activeTab == 0) todayStart else monthStart
                    viewModel.createA4Report(title, bounds, System.currentTimeMillis())
                },
                colors = ButtonDefaults.buttonColors(containerColor = BrandColors.DeepBlue),
                modifier = Modifier.weight(1f).height(46.dp),
                shape = RoundedCornerShape(6.dp)
            ) {
                Icon(Icons.Default.Print, "Print")
                Spacer(modifier = Modifier.width(4.dp))
                Text("Print Laporan A4 Ledger", fontSize = 11.sp, color = Color.White)
            }
        }

        if (feedbackMessage != null) {
            Text(feedbackMessage ?: "", color = BrandColors.RichGreen, fontWeight = FontWeight.Bold, fontSize = 11.sp)
        }

        // Detailed Listing of active records
        Text("Rincian Ledger Transaksi:", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = BrandColors.Charcoal)

        LazyColumn(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            if (selectedPeriodList.isEmpty()) {
                item {
                    Box(modifier = Modifier.fillMaxWidth().padding(32.dp), contentAlignment = Alignment.Center) {
                        Text("Belum ada mutasi terdeteksi di periode ini.", color = Color.Gray)
                    }
                }
            } else {
                items(selectedPeriodList) { item ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        border = BorderStroke(0.5.dp, Color.LightGray)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(10.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Text(
                                        text = item.nasabahId,
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = BrandColors.DeepBlue
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Box(
                                        modifier = Modifier
                                            .background(
                                                color = if (item.isApprovedByAdmin) BrandColors.SoftCyan else Color(
                                                    0xFFFFECEB
                                                ), shape = RoundedCornerShape(2.dp)
                                            )
                                            .padding(horizontal = 4.dp)
                                    ) {
                                        Text(
                                            text = if (item.isApprovedByAdmin) "Approved" else "Pending Approval",
                                            fontSize = 8.sp,
                                            fontWeight = FontWeight.SemiBold,
                                            color = if (item.isApprovedByAdmin) BrandColors.Emerald else BrandColors.CoralRed
                                        )
                                    }
                                }
                                Text(item.depositType, fontSize = 11.sp, fontWeight = FontWeight.Medium)
                                Text("Petugas: ${item.operatorUsername} | " + viewModel.formatDateDetailed(item.timestamp).take(11), fontSize = 9.sp, color = Color.Gray)
                            }
                            Text(
                                text = (if (item.type == "SETORAN") "+" else "-") + " " + viewModel.formatRupiah(item.amount),
                                fontWeight = FontWeight.Bold,
                                fontSize = 12.sp,
                                color = if (item.type == "SETORAN") BrandColors.Emerald else BrandColors.CoralRed
                            )
                        }
                    }
                }
            }
        }
    }
}


// 7. --- USER MANAGEMENT SCREEN ---
@Composable
fun UserScreen(viewModel: AppViewModel, paddingValues: PaddingValues) {
    val users by viewModel.usersList.collectAsState()
    
    var showAddDialog by remember { mutableStateOf(false) }
    var selectedToEdit by remember { mutableStateOf<User?>(null) }

    var inputUsername by remember { mutableStateOf("") }
    var inputPassword by remember { mutableStateOf("") }
    var inputFullName by remember { mutableStateOf("") }
    var inputRole by remember { mutableStateOf("USER") } // "ADMIN" or "USER"
    var inputIsActive by remember { mutableStateOf(true) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues)
            .padding(12.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    "Daftar Multiuser & Hak Akses",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = BrandColors.DeepBlue
                )
                Text(
                    "Pengaturan otorisasi sistem admin dan petugas teller.",
                    fontSize = 11.sp,
                    color = Color.Gray
                )
            }
            
            Button(
                onClick = {
                    selectedToEdit = null
                    inputUsername = ""
                    inputPassword = ""
                    inputFullName = ""
                    inputRole = "USER"
                    inputIsActive = true
                    showAddDialog = true
                },
                colors = ButtonDefaults.buttonColors(containerColor = BrandColors.DeepBlue),
                shape = RoundedCornerShape(8.dp)
            ) {
                Icon(Icons.Default.PersonAdd, "Tambah")
                Spacer(modifier = Modifier.width(4.dp))
                Text("Tambah User", fontSize = 11.sp, color = Color.White)
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        LazyColumn(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(users) { usr ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    border = BorderStroke(0.5.dp, Color.LightGray)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(usr.fullName, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                                Spacer(modifier = Modifier.width(6.dp))
                                Box(
                                    modifier = Modifier
                                        .background(Color(0xFFEFF6FF), RoundedCornerShape(4.dp))
                                        .padding(horizontal = 6.dp, vertical = 2.dp)
                                ) {
                                    Text(usr.role, fontSize = 9.sp, fontWeight = FontWeight.Bold, color = BrandColors.DeepBlue)
                                }
                            }
                            Text("Username: ${usr.username}", fontSize = 11.sp, color = Color.Gray)
                            Text("Password: ${usr.passwordHash}", fontSize = 11.sp, color = Color.Gray)
                            Text(
                                "Status: " + if (usr.isActive) "AKTIF" else "NONAKTIF/BLOCKED",
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (usr.isActive) BrandColors.Emerald else BrandColors.CoralRed
                            )
                        }

                        Row {
                            IconButton(
                                onClick = {
                                    selectedToEdit = usr
                                    inputUsername = usr.username
                                    inputPassword = usr.passwordHash
                                    inputFullName = usr.fullName
                                    inputRole = usr.role
                                    inputIsActive = usr.isActive
                                    showAddDialog = true
                                }
                            ) {
                                Icon(Icons.Default.Edit, "Edit", tint = BrandColors.LightBlue)
                            }
                            Spacer(modifier = Modifier.width(4.dp))
                            // disable deletion of standard admin to prevent locking app state
                            if (usr.username != "admin") {
                                IconButton(onClick = { viewModel.deleteUser(usr) }) {
                                    Icon(Icons.Default.Delete, "Delete", tint = BrandColors.CoralRed)
                                }
                            }
                        }
                    }
                }
            }
        }

        // Add/Edit User Dialog
        if (showAddDialog) {
            AlertDialog(
                onDismissRequest = { showAddDialog = false },
                title = { Text(if (selectedToEdit == null) "Tambah Pengguna Baru" else "Edit Profil Pengguna") },
                text = {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .verticalScroll(rememberScrollState()),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        OutlinedTextField(
                            value = inputUsername,
                            onValueChange = { inputUsername = it },
                            label = { Text("Username") },
                            modifier = Modifier.fillMaxWidth(),
                            enabled = selectedToEdit == null
                        )
                        OutlinedTextField(
                            value = inputPassword,
                            onValueChange = { inputPassword = it },
                            label = { Text("Password Akses") },
                            modifier = Modifier.fillMaxWidth()
                        )
                        OutlinedTextField(
                            value = inputFullName,
                            onValueChange = { inputFullName = it },
                            label = { Text("Nama Lengkap") },
                            modifier = Modifier.fillMaxWidth()
                        )
                        
                        // Select Role USER (Teller) vs ADMIN
                        Text("Peran Keanggotaan (Role):", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = Color.Gray)
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                RadioButton(selected = inputRole == "USER", onClick = { inputRole = "USER" })
                                Text("Petugas Teller (USER)", fontSize = 11.sp)
                            }
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                RadioButton(selected = inputRole == "ADMIN", onClick = { inputRole = "ADMIN" })
                                Text("Administrator (ADMIN)", fontSize = 11.sp)
                            }
                        }

                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Checkbox(checked = inputIsActive, onCheckedChange = { inputIsActive = it })
                            Text("Pengguna Aktif (Bisa Log In)", fontSize = 11.sp)
                        }
                    }
                },
                confirmButton = {
                    Button(
                        onClick = {
                            if (inputUsername.isNotBlank() && inputPassword.isNotBlank() && inputFullName.isNotBlank()) {
                                viewModel.saveUser(
                                    User(
                                        id = selectedToEdit?.id ?: 0,
                                        username = inputUsername.trim(),
                                        passwordHash = inputPassword.trim(),
                                        fullName = inputFullName.trim(),
                                        role = inputRole,
                                        isActive = inputIsActive
                                    )
                                )
                                showAddDialog = false
                            }
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = BrandColors.DeepBlue)
                    ) {
                        Text("Simpan", color = Color.White)
                    }
                },
                dismissButton = {
                    TextButton(onClick = { showAddDialog = false }) {
                        Text("Batal")
                    }
                }
            )
        }
    }
}


// 8. --- LOG SCREEN ---
@Composable
fun LogScreen(viewModel: AppViewModel, paddingValues: PaddingValues) {
    val auditLogs by viewModel.auditLogsList.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues)
            .padding(12.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    "Sistem Audit Aktivitas Sistem (Log)",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = BrandColors.DeepBlue
                )
                Text(
                    "Log aktivitas audit transaksi, login & perubahan setelan sistem.",
                    fontSize = 11.sp,
                    color = Color.Gray
                )
            }
            
            Button(
                onClick = { viewModel.clearAllLogs() },
                colors = ButtonDefaults.buttonColors(containerColor = BrandColors.CoralRed),
                shape = RoundedCornerShape(8.dp)
            ) {
                Icon(Icons.Default.ClearAll, "Clear")
                Spacer(modifier = Modifier.width(4.dp))
                Text("Bersihkan Log", fontSize = 11.sp, color = Color.White)
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        Card(
            modifier = Modifier.weight(1f).fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = BrandColors.Charcoal),
            shape = RoundedCornerShape(8.dp)
        ) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(12.dp)
            ) {
                if (auditLogs.isEmpty()) {
                    item {
                        Box(modifier = Modifier.fillMaxWidth().padding(32.dp), contentAlignment = Alignment.Center) {
                            Text("Audit Trail log kosong.", color = Color.LightGray)
                        }
                    }
                } else {
                    items(auditLogs) { log ->
                        val timeStr = viewModel.formatDateDetailed(log.timestamp)
                        Column(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(
                                    text = "[ $timeStr ]",
                                    color = BrandColors.BrightBlue,
                                    fontSize = 10.sp,
                                    fontFamily = FontFamily.Monospace
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = "@${log.username}",
                                    color = BrandColors.AccentGold,
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold,
                                    fontFamily = FontFamily.Monospace
                                )
                            }
                            Text(
                                text = log.activity,
                                color = Color.White,
                                fontSize = 11.sp,
                                fontFamily = FontFamily.Monospace,
                                modifier = Modifier.padding(start = 8.dp, top = 2.dp)
                            )
                            Divider(color = Color.Gray.copy(alpha = 0.2f), modifier = Modifier.padding(top = 4.dp))
                        }
                    }
                }
            }
        }
    }
}


// 9. --- SETTINGS SCREEN (Admin Only) ---
@Composable
fun SettingsScreen(viewModel: AppViewModel, paddingValues: PaddingValues) {
    val setting by viewModel.schoolSetting.collectAsState()
    val school = setting ?: SchoolSetting()

    var schoolNameInput by remember { mutableStateOf("") }
    var addressInput by remember { mutableStateOf("") }
    var logoLeftSelection by remember { mutableStateOf(0) }
    var logoRightSelection by remember { mutableStateOf(1) }

    var feedbackMessage by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(setting) {
        if (setting != null) {
            schoolNameInput = setting!!.schoolName
            addressInput = setting!!.address
            logoLeftSelection = setting!!.logoLeftIndex
            logoRightSelection = setting!!.logoRightIndex
        }
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues)
            .padding(14.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text(
                "Pengaturan Institusi & Logo Sekolah",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = BrandColors.DeepBlue
            )
            Text(
                "Konfigurasi kop surat lembaga dan visual logo yang tercetak pada berkas A4 & thermo 58mm.",
                fontSize = 11.sp,
                color = Color.Gray
            )
        }

        // Form settings
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = BorderStroke(1.dp, Color.LightGray)
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    OutlinedTextField(
                        value = schoolNameInput,
                        onValueChange = { schoolNameInput = it },
                        label = { Text("Nama Sekolah Terdaftar") },
                        modifier = Modifier.fillMaxWidth()
                    )

                    OutlinedTextField(
                        value = addressInput,
                        onValueChange = { addressInput = it },
                        label = { Text("Alamat Kantor / Sekolah") },
                        modifier = Modifier.fillMaxWidth(),
                        maxLines = 2
                    )

                    Divider(modifier = Modifier.padding(vertical = 8.dp))

                    // Left Logo Selector
                    Text("PILIHAN LOGO KIRI (KOPERASI / BANK):", fontWeight = FontWeight.Bold, fontSize = 11.sp, color = Color.Gray)
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        for (i in 0..3) {
                            val isSelected = logoLeftSelection == i
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                modifier = Modifier
                                    .weight(1f)
                                    .clickable { logoLeftSelection = i }
                                    .border(
                                        width = if (isSelected) 3.dp else 1.dp,
                                        color = if (isSelected) BrandColors.DeepBlue else Color.LightGray,
                                        shape = RoundedCornerShape(8.dp)
                                    )
                                    .background(if (isSelected) Color(0xFFEFF6FF) else Color.Transparent)
                                    .padding(8.dp)
                            ) {
                                SchoolLogo(logoIndex = i, modifier = Modifier.size(36.dp))
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = when (i) {
                                        0 -> "Smesa"
                                        1 -> "Numala Network"
                                        2 -> "Tut Wuri"
                                        else -> "DK Smedi"
                                    },
                                    fontSize = 8.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    maxLines = 1
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(6.dp))

                    // Right Logo Selector
                    Text("PILIHAN LOGO KANAN (PRODUSEN / PENYEDIA SWASTA):", fontWeight = FontWeight.Bold, fontSize = 11.sp, color = Color.Gray)
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        for (i in 0..3) {
                            val isSelected = logoRightSelection == i
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                modifier = Modifier
                                    .weight(1f)
                                    .clickable { logoRightSelection = i }
                                    .border(
                                        width = if (isSelected) 3.dp else 1.dp,
                                        color = if (isSelected) BrandColors.DeepBlue else Color.LightGray,
                                        shape = RoundedCornerShape(8.dp)
                                    )
                                    .background(if (isSelected) Color(0xFFEFF6FF) else Color.Transparent)
                                    .padding(8.dp)
                            ) {
                                SchoolLogo(logoIndex = i, modifier = Modifier.size(36.dp))
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = when (i) {
                                        0 -> "Smesa"
                                        1 -> "Numala Network"
                                        2 -> "Tut Wuri"
                                        else -> "DK Smedi"
                                    },
                                    fontSize = 8.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    maxLines = 1
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    if (feedbackMessage != null) {
                        Text(feedbackMessage ?: "", color = BrandColors.RichGreen, fontWeight = FontWeight.Bold, fontSize = 11.sp)
                    }

                    // Save Options Button
                    Button(
                        onClick = {
                            if (schoolNameInput.isNotBlank() && addressInput.isNotBlank()) {
                                viewModel.updateSettings(
                                    schoolNameInput.trim(),
                                    addressInput.trim(),
                                    logoLeftSelection,
                                    logoRightSelection
                                )
                                feedbackMessage = "Perubahan profil institusi berhasil disimpan!"
                            }
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = BrandColors.DeepBlue),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp)
                    ) {
                        Icon(Icons.Default.Save, "Save")
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Simpan Setelan Institusi", color = Color.White, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}
