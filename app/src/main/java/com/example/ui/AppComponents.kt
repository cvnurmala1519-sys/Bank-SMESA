package com.example.ui

import androidx.compose.animation.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.data.FinanceTransaction
import com.example.data.SchoolSetting
import androidx.compose.ui.text.style.TextDecoration
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

// Colors config
object BrandColors {
    val DeepBlue = Color(0xFF006684) // Main Bold Teal-Blue Primary
    val LightBlue = Color(0xFF001E2C) // Dark Contrast Slate/Black
    val BrightBlue = Color(0xFF008AB0) // Vibrant Teal accent
    val RichGreen = Color(0xFF047857) // Solid Emerald Green
    val Emerald = Color(0xFF004E65) // Dark Teal Button active state
    val AccentGold = Color(0xFFDDA15E) // Gold/Copper accent
    val CoralRed = Color(0xFFBA1A1A) // High contrast red
    val SoftCyan = Color(0xFFE1E9ED) // Soft branding grey/blue
    val Charcoal = Color(0xFF1A1C1E) // Standard charcoal text
    val CardBg = Color(0xFFF0F4F7) // Core item card background
}

// Built-in Dynamic Logo Canvas Drawings
@Composable
fun SchoolLogo(logoIndex: Int, modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        val cx = w / 2
        val cy = h / 2
        val r = w.coerceAtMost(h) / 2

        when (logoIndex) {
            0 -> { // Option 0: SMESA Golden Banking Shield (Bank Smesa)
                // Background Shield
                val path = Path().apply {
                    moveTo(cx, cy - r)
                    lineTo(cx + r * 0.8f, cy - r * 0.5f)
                    lineTo(cx + r * 0.8f, cy + r * 0.3f)
                    quadraticTo(cx + r * 0.8f, cy + r * 0.8f, cx, cy + r)
                    quadraticTo(cx - r * 0.8f, cy + r * 0.8f, cx - r * 0.8f, cy + r * 0.3f)
                    lineTo(cx - r * 0.8f, cy - r * 0.5f)
                    close()
                }
                drawPath(path = path, color = BrandColors.DeepBlue)
                drawPath(path = path, color = BrandColors.AccentGold, style = Stroke(width = r * 0.1f))

                // Vault vault lines inside
                drawCircle(color = BrandColors.LightBlue, radius = r * 0.5f, center = Offset(cx, cy))
                drawCircle(color = BrandColors.AccentGold, radius = r * 0.25f, center = Offset(cx, cy), style = Stroke(width = r * 0.05f))
                
                // Outer star emblem
                drawCircle(color = Color.White, radius = r * 0.12f, center = Offset(cx, cy))
            }
            1 -> { // Option 1: CV NUMALA NETWORK Green Emerald Node Mesh
                // Outer circle container
                drawCircle(color = BrandColors.Charcoal, radius = r)
                drawCircle(color = BrandColors.RichGreen, radius = r, style = Stroke(width = r * 0.08f))

                // Draw network lattice lines
                drawLine(color = BrandColors.RichGreen.copy(alpha = 0.5f), start = Offset(cx - r*0.5f, cy - r*0.5f), end = Offset(cx, cy + r*0.6f), strokeWidth = r*0.06f)
                drawLine(color = BrandColors.RichGreen.copy(alpha = 0.5f), start = Offset(cx + r*0.5f, cy - r*0.5f), end = Offset(cx, cy + r*0.6f), strokeWidth = r*0.06f)
                drawLine(color = BrandColors.RichGreen.copy(alpha = 0.5f), start = Offset(cx - r*0.5f, cy - r*0.5f), end = Offset(cx + r*0.5f, cy - r*0.5f), strokeWidth = r*0.06f)
                drawLine(color = BrandColors.RichGreen.copy(alpha = 0.5f), start = Offset(cx - r*0.5f, cy - r*0.5f), end = Offset(cx + r*0.6f, cy + r*0.2f), strokeWidth = r*0.04f)
                
                // Nodes
                drawCircle(color = BrandColors.RichGreen, radius = r * 0.2f, center = Offset(cx - r*0.5f, cy - r*0.5f))
                drawCircle(color = BrandColors.AccentGold, radius = r * 0.2f, center = Offset(cx + r*0.5f, cy - r*0.5f))
                drawCircle(color = BrandColors.LightBlue, radius = r * 0.22f, center = Offset(cx, cy + r*0.6f))
                drawCircle(color = Color.White, radius = r * 0.15f, center = Offset(cx + r*0.6f, cy + r*0.2f))
            }
            2 -> { // Option 2: Tut Wuri Handayani (Torch Icon)
                drawCircle(color = BrandColors.LightBlue, radius = r)
                
                // Triangular core logo
                val tri = Path().apply {
                    moveTo(cx, cy - r * 0.8f)
                    lineTo(cx + r * 0.7f, cy + r * 0.6f)
                    lineTo(cx - r * 0.7f, cy + r * 0.6f)
                    close()
                }
                drawPath(path = tri, color = Color.White)
                
                // Golden flame
                drawCircle(color = BrandColors.AccentGold, radius = r * 0.35f, center = Offset(cx, cy))
                drawCircle(color = BrandColors.CoralRed, radius = r * 0.18f, center = Offset(cx, cy))
            }
            else -> { // Option 3+: Geometrical Smesa Emblem (SMK Smesa Sidoarjo)
                // Rounded Hexagon
                val hex = Path().apply {
                    moveTo(cx, cy - r)
                    lineTo(cx + r * 0.86f, cy - r * 0.5f)
                    lineTo(cx + r * 0.86f, cy + r * 0.5f)
                    lineTo(cx, cy + r)
                    lineTo(cx - r * 0.86f, cy + r * 0.5f)
                    lineTo(cx - r * 0.86f, cy - r * 0.5f)
                    close()
                }
                drawPath(path = hex, color = Color(0xFF0369A1))
                drawPath(path = hex, color = Color.White, style = Stroke(width = r * 0.08f))

                // Dynamic interlocking rings
                drawCircle(color = BrandColors.RichGreen, radius = r * 0.4f, center = Offset(cx, cy), style = Stroke(width = r * 0.1f))
                drawCircle(color = BrandColors.AccentGold, radius = r * 0.25f, center = Offset(cx, cy), style = Stroke(width = r * 0.06f))
            }
        }
    }
}

// Full screen adaptive wrapper container
@Composable
fun ResponsiveAppShell(
    viewModel: AppViewModel,
    modifier: Modifier = Modifier,
    navigationItems: List<NavigationMenu>,
    activeScreen: String,
    onNavigate: (String) -> Unit,
    content: @Composable (PaddingValues) -> Unit
) {
    val configuration = LocalConfiguration.current
    val isTabletOrPC = configuration.screenWidthDp >= 720
    val isPortrait = configuration.screenHeightDp > configuration.screenWidthDp
    
    val user by viewModel.currentUser.collectAsState()
    val setting by viewModel.schoolSetting.collectAsState()
    val school = setting ?: SchoolSetting()

    if (isTabletOrPC) {
        // WIDESCREEN TABLET / PC (Adaptive Side Panel Navigation Rail + Contents side-by-side)
        Row(modifier = modifier.fillMaxSize().background(Color(0xFFF3F7F9))) {
            // Elegant Sidebar Menu
            Surface(
                modifier = Modifier
                    .width(260.dp)
                    .fillMaxHeight(),
                color = BrandColors.Charcoal,
                tonalElevation = 8.dp
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp),
                    verticalArrangement = Arrangement.SpaceBetween
                ) {
                    Column {
                        // Title Info Card
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(bottom = 24.dp)
                        ) {
                            SchoolLogo(
                                logoIndex = school.logoLeftIndex,
                                modifier = Modifier.size(50.dp).clip(CircleShape)
                            )
                            Spacer(modifier = Modifier.width(12.dp))
                            Column {
                                Text(
                                    text = "BANK SMESA",
                                    color = Color.White,
                                    fontSize = 18.sp,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "System Admin",
                                    color = BrandColors.RichGreen,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Medium
                                )
                            }
                        }

                        Divider(color = Color.White.copy(alpha = 0.1f), modifier = Modifier.padding(bottom = 16.dp))

                        // Navigation List
                        navigationItems.forEach { item ->
                            val isSelected = activeScreen == item.screenKey
                            val hasAccess = when (item.screenKey) {
                                "USERS", "SETTINGS" -> user?.role == "ADMIN"
                                else -> true
                            }

                            if (hasAccess) {
                                NavigationRow(
                                    item = item,
                                    isSelected = isSelected,
                                    onClick = { onNavigate(item.screenKey) }
                                )
                                Spacer(modifier = Modifier.height(6.dp))
                            }
                        }
                    }

                    // Bottom info (User info & Logout Button)
                    Column {
                        Divider(color = Color.White.copy(alpha = 0.1f), modifier = Modifier.padding(bottom = 16.dp))
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(36.dp)
                                    .clip(CircleShape)
                                    .background(BrandColors.RichGreen),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = user?.fullName?.take(2)?.uppercase() ?: "US",
                                    color = Color.White,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 13.sp
                                )
                            }
                            Spacer(modifier = Modifier.width(10.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = user?.fullName ?: "Petugas Smesa",
                                    color = Color.White,
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    maxLines = 1
                                )
                                Text(
                                    text = user?.role ?: "USER",
                                    color = Color.LightGray,
                                    fontSize = 11.sp
                                )
                            }
                        }
                        
                        Button(
                            onClick = { viewModel.logout() },
                            colors = ButtonDefaults.buttonColors(containerColor = BrandColors.CoralRed),
                            modifier = Modifier.fillMaxWidth().height(40.dp),
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Icon(Icons.Default.Logout, contentDescription = "Log Out", modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Keluar Aplikasi", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }

            // Central Area Viewport
            Box(modifier = Modifier.weight(1f).fillMaxHeight()) {
                content(PaddingValues(16.dp))
            }
        }
    } else {
        // MOBILE PORTRAIT (Bottom Navigation Tabs + Top Floating AppBar)
        Scaffold(
            topBar = {
                OptInAppBar(
                    schoolName = school.schoolName,
                    subTitle = school.address,
                    leftLogoIndex = school.logoLeftIndex,
                    rightLogoIndex = school.logoRightIndex,
                    userRole = user?.role ?: "Petugas",
                    onLogout = { viewModel.logout() }
                )
            },
            bottomBar = {
                NavigationBar(
                    containerColor = BrandColors.Charcoal,
                    contentColor = Color.White
                ) {
                    navigationItems.take(5).forEach { item ->
                        val isSelected = activeScreen == item.screenKey
                        NavigationBarItem(
                            selected = isSelected,
                            onClick = { onNavigate(item.screenKey) },
                            icon = {
                                Icon(
                                    imageVector = if (isSelected) item.activeIcon else item.inactiveIcon,
                                    contentDescription = item.title
                                )
                            },
                            label = { Text(item.title, fontSize = 10.sp, color = if (isSelected) BrandColors.BrightBlue else Color.LightGray) },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = BrandColors.DeepBlue,
                                selectedTextColor = BrandColors.BrightBlue,
                                indicatorColor = BrandColors.BrightBlue,
                                unselectedIconColor = Color.LightGray,
                                unselectedTextColor = Color.LightGray
                            )
                        )
                    }
                    
                    // Extra trigger dashboard toggle drawer for other pages (logs, settings, users)
                    if (user?.role == "ADMIN") {
                        val isMoreSelected = activeScreen in listOf("USERS", "LOGS", "SETTINGS")
                        NavigationBarItem(
                            selected = isMoreSelected,
                            onClick = {
                                if (activeScreen == "SETTINGS") onNavigate("USERS")
                                else if (activeScreen == "USERS") onNavigate("LOGS")
                                else onNavigate("SETTINGS")
                            },
                            icon = { Icon(Icons.Default.MoreHoriz, "Lainnya") },
                            label = { Text("Lainnya", fontSize = 10.sp) },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = BrandColors.DeepBlue,
                                indicatorColor = BrandColors.AccentGold
                            )
                        )
                    }
                }
            },
            modifier = modifier.fillMaxSize()
        ) { innerPadding ->
            content(innerPadding)
        }
    }
}

@Composable
fun NavigationRow(
    item: NavigationMenu,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .height(48.dp)
            .clip(RoundedCornerShape(8.dp))
            .clickable { onClick() }
            .testTag("nav_${item.screenKey.lowercase()}"),
        color = if (isSelected) BrandColors.DeepBlue else Color.Transparent
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(horizontal = 16.dp)
        ) {
            Icon(
                imageVector = if (isSelected) item.activeIcon else item.inactiveIcon,
                contentDescription = item.title,
                tint = if (isSelected) BrandColors.AccentGold else Color.LightGray,
                modifier = Modifier.size(20.dp)
            )
            Spacer(modifier = Modifier.width(16.dp))
            Text(
                text = item.title,
                color = if (isSelected) Color.White else Color.LightGray,
                fontSize = 14.sp,
                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OptInAppBar(
    schoolName: String,
    subTitle: String,
    leftLogoIndex: Int,
    rightLogoIndex: Int,
    userRole: String,
    onLogout: () -> Unit
) {
    TopAppBar(
        title = {
            Row(verticalAlignment = Alignment.CenterVertically) {
                SchoolLogo(logoIndex = leftLogoIndex, modifier = Modifier.size(36.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Column {
                    Text(text = "BANK SMESA", fontSize = 15.sp, fontWeight = FontWeight.Bold, color = Color.White)
                    Text(text = schoolName, fontSize = 10.sp, color = BrandColors.AccentGold)
                }
            }
        },
        actions = {
            SchoolLogo(logoIndex = rightLogoIndex, modifier = Modifier.size(36.dp))
            Spacer(modifier = Modifier.width(8.dp))
            IconButton(onClick = onLogout) {
                Icon(Icons.Default.Logout, "Keluar", tint = Color.White)
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = BrandColors.Charcoal
        )
    )
}

// Navigation schema description
data class NavigationMenu(
    val title: String,
    val screenKey: String,
    val activeIcon: ImageVector,
    val inactiveIcon: ImageVector
)

// --- 58mm Thermal Receipt Dialog component ---
@Composable
fun ThermalReceiptDialog(
    transaction: FinanceTransaction,
    viewModel: AppViewModel,
    setting: SchoolSetting,
    onDismiss: () -> Unit
) {
    val clientState = viewModel.nasabahList.collectAsState().value
    val nasabah = clientState.find { it.id == transaction.nasabahId }
    val timeStr = viewModel.formatDateDetailed(transaction.timestamp)

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Card(
            modifier = Modifier
                .width(360.dp)
                .padding(16.dp)
                .testTag("receipt_dialog"),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
                    .verticalScroll(rememberScrollState())
            ) {
                // simulated thermal printer head slot styling
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(12.dp)
                        .background(Color.DarkGray, RoundedCornerShape(4.dp))
                )
                Spacer(modifier = Modifier.height(14.dp))

                // Receipt Content in 58mm style
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(1.dp, Color.LightGray)
                        .background(Color(0xFFFCFDFE))
                        .padding(12.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    
                    // Thermal Header Dual Logo Layout
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        SchoolLogo(logoIndex = setting.logoLeftIndex, modifier = Modifier.size(32.dp))
                        Text(
                            text = "BUKTI TRANSAKSI",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = BrandColors.DeepBlue
                        )
                        SchoolLogo(logoIndex = setting.logoRightIndex, modifier = Modifier.size(32.dp))
                    }

                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "BANK MINI " + setting.schoolName,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.ExtraBold,
                        textAlign = TextAlign.Center
                    )
                    Text(
                        text = setting.address,
                        fontSize = 9.sp,
                        textAlign = TextAlign.Center,
                        color = Color.Gray
                    )
                    
                    Spacer(modifier = Modifier.height(4.dp))
                    Text("-".repeat(32), color = Color.Gray)

                    // Transaction type badge
                    val isSetoran = transaction.type == "SETORAN"
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(4.dp))
                            .background(if (isSetoran) BrandColors.RichGreen else BrandColors.CoralRed)
                            .padding(horizontal = 12.dp, vertical = 2.dp)
                    ) {
                        Text(
                            text = if (isSetoran) "SETORAN MASUK" else "PENARIKAN TUNAI",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    // Detail items
                    ReceiptRow(label = "Tipe Dana:", value = transaction.depositType)
                    ReceiptRow(label = "No Transaksi:", value = "TX-${10000 + transaction.id}")
                    ReceiptRow(label = "No Nasabah:", value = transaction.nasabahId)
                    ReceiptRow(label = "Nama Lengkap:", value = nasabah?.fullName ?: "Tidak Ditemukan")
                    ReceiptRow(label = "Kelas/Jurusan:", value = "${nasabah?.studentClass} - ${nasabah?.major?.take(10)}")
                    ReceiptRow(label = "Tanggal Jam:", value = timeStr)
                    
                    Text("-".repeat(32), color = Color.Gray)

                    Spacer(modifier = Modifier.height(4.dp))
                    Text(text = "NOMINAL TRANSAKSI", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = Color.Gray)
                    Text(
                        text = viewModel.formatRupiah(transaction.amount),
                        fontSize = 18.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = if (isSetoran) BrandColors.Emerald else BrandColors.CoralRed
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Saldo Akhir: " + viewModel.formatRupiah(nasabah?.balance ?: 0.0),
                        fontSize = 11.sp,
                        fontWeight = FontWeight.SemiBold
                    )

                    Text("-".repeat(32), color = Color.Gray)

                    Spacer(modifier = Modifier.height(12.dp))

                    // Teller signatures
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text("Nasabah", fontSize = 9.sp, color = Color.Gray)
                            Spacer(modifier = Modifier.height(28.dp))
                            Text(
                                text = "(${nasabah?.fullName?.take(10)})",
                                fontSize = 9.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text("Teller / Petugas", fontSize = 9.sp, color = Color.Gray)
                            Spacer(modifier = Modifier.height(14.dp))
                            // simulated teller digital signature stamp
                            Box(
                                modifier = Modifier
                                    .border(1.dp, BrandColors.LightBlue, RoundedCornerShape(2.dp))
                                    .background(BrandColors.LightBlue.copy(alpha = 0.05f))
                                    .padding(horizontal = 4.dp, vertical = 2.dp)
                            ) {
                                Text("VALID - SMESA", fontSize = 7.sp, color = BrandColors.LightBlue, fontWeight = FontWeight.SemiBold)
                            }
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "(${transaction.operatorUsername})",
                                fontSize = 9.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))
                    Text(text = "TERIMA KASIH", fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 2.sp)
                    Text(text = "Harap simpan bukti cetak ini.", fontSize = 8.sp, color = Color.Gray)
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Action buttons
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    OutlinedButton(
                        onClick = onDismiss,
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("Tutup", fontSize = 12.sp)
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Button(
                        onClick = {
                            // Simulate print operation using a Material Toast or visual feedback
                            viewModel.viewModelScope.launch {
                                viewModel.repository.logActivity(transaction.operatorUsername, "Mencetak bukti transaksi ID: ${transaction.id} ukuran 58mm.")
                            }
                            onDismiss()
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = BrandColors.DeepBlue),
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(Icons.Default.Print, "Print", modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Print 58mm", fontSize = 12.sp, color = Color.White)
                    }
                }
            }
        }
    }
}

@Composable
fun ReceiptRow(label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 2.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(text = label, fontSize = 10.sp, color = Color.Gray)
        Text(text = value, fontSize = 10.sp, fontWeight = FontWeight.SemiBold)
    }
}

// --- A4 PDF Report Ledger Dialog component ---
@Composable
fun A4ReportDialog(
    reportData: ReportPrintData,
    viewModel: AppViewModel,
    setting: SchoolSetting,
    onDismiss: () -> Unit
) {
    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false) // support maximum screen width for A4 presentation
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth(0.95f)
                .fillMaxHeight(0.9f)
                .padding(16.dp)
                .testTag("a4_report_dialog"),
            shape = RoundedCornerShape(8.dp),
            colors = CardDefaults.cardColors(containerColor = Color.LightGray.copy(alpha = 0.2f)),
            elevation = CardDefaults.cardElevation(defaultElevation = 12.dp)
        ) {
            Column(modifier = Modifier.fillMaxSize()) {
                // PDF Options Header Bar
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(BrandColors.Charcoal)
                        .padding(horizontal = 16.dp, vertical = 12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Visual Laporan Output A4 Ledger",
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp
                    )
                    Row {
                        Button(
                            onClick = {
                                viewModel.viewModelScope.launch {
                                    viewModel.repository.logActivity(viewModel.currentUser.value?.username ?: "ADMIN", "Mengekspor & Mencetak Laporan A4: ${reportData.reportTitle}.")
                                }
                                onDismiss()
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = BrandColors.RichGreen),
                            shape = RoundedCornerShape(4.dp),
                            modifier = Modifier.height(36.dp)
                        ) {
                            Icon(Icons.Default.PictureAsPdf, "PDF", modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Ekspor & Print A4", fontSize = 11.sp, color = Color.White)
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                        IconButton(onClick = onDismiss) {
                            Icon(Icons.Default.Close, "Close", tint = Color.White)
                        }
                    }
                }

                // Simulated A4 Canvas Scrollable Frame
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth()
                        .padding(16.dp),
                    contentAlignment = Alignment.TopCenter
                ) {
                    // white clean A4 page aspect ratio simulation sheet
                    Column(
                        modifier = Modifier
                            .width(800.dp)
                            .fillMaxHeight()
                            .border(1.dp, Color.Gray)
                            .background(Color.White)
                            .verticalScroll(rememberScrollState())
                            .padding(24.dp)
                    ) {
                        // Letterhead (Kop Surat)
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            SchoolLogo(logoIndex = setting.logoLeftIndex, modifier = Modifier.size(56.dp))
                            Spacer(modifier = Modifier.width(16.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "YAYASAN SMESA PEDULI SOSIAL",
                                    fontWeight = FontWeight.ExtraBold,
                                    fontSize = 14.sp,
                                    letterSpacing = 1.sp
                                )
                                Text(
                                    text = "LEMBAGA KEUANGAN MIKRO - " + setting.schoolName,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 13.sp,
                                    color = BrandColors.DeepBlue
                                )
                                Text(
                                    text = setting.address + " | Email: info@smesa.sch.id",
                                    fontSize = 9.sp,
                                    color = Color.Gray
                                )
                            }
                            Spacer(modifier = Modifier.width(16.dp))
                            SchoolLogo(logoIndex = setting.logoRightIndex, modifier = Modifier.size(56.dp))
                        }

                        // Divider Double line simulation
                        Spacer(modifier = Modifier.height(8.dp))
                        Divider(thickness = 3.dp, color = Color.Black)
                        Spacer(modifier = Modifier.height(12.dp))

                        // Title Report
                        Text(
                            text = reportData.reportTitle.uppercase(),
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.fillMaxWidth()
                        )
                        Text(
                            text = "Periode generate: ${reportData.generatedAt}",
                            fontSize = 10.sp,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.fillMaxWidth(),
                            color = Color.Gray
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        // Table Headers
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(Color.LightGray.copy(alpha = 0.4f))
                                .border(1.dp, Color.Black)
                                .padding(6.dp)
                        ) {
                            Text("TX ID", modifier = Modifier.width(60.dp), fontWeight = FontWeight.Bold, fontSize = 10.sp)
                            Text("Nasabah", modifier = Modifier.width(120.dp), fontWeight = FontWeight.Bold, fontSize = 10.sp)
                            Text("Kelas", modifier = Modifier.width(70.dp), fontWeight = FontWeight.Bold, fontSize = 10.sp)
                            Text("Waktu", modifier = Modifier.width(120.dp), fontWeight = FontWeight.Bold, fontSize = 10.sp)
                            Text("Jenis Dana", modifier = Modifier.weight(1f), fontWeight = FontWeight.Bold, fontSize = 10.sp)
                            Text("Kredit (Setor)", modifier = Modifier.width(90.dp), fontWeight = FontWeight.Bold, fontSize = 10.sp, textAlign = TextAlign.End)
                            Text("Debet (Tarik)", modifier = Modifier.width(90.dp), fontWeight = FontWeight.Bold, fontSize = 10.sp, textAlign = TextAlign.End)
                            Text("Status", modifier = Modifier.width(60.dp), fontWeight = FontWeight.Bold, fontSize = 10.sp, textAlign = TextAlign.Center)
                        }

                        // Table rows
                        if (reportData.items.isEmpty()) {
                            Box(modifier = Modifier.fillMaxWidth().padding(32.dp), contentAlignment = Alignment.Center) {
                                Text("Tidak ada transaksi untuk dicatat pada laporan rekap ini.", color = Color.Gray)
                            }
                        } else {
                            reportData.items.forEach { row ->
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .border(
                                            width = 0.5.dp,
                                            color = Color.LightGray,
                                            shape = RoundedCornerShape(0.dp)
                                        )
                                        .padding(vertical = 6.dp, horizontal = 4.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text("TX-${row.txId}", modifier = Modifier.width(60.dp), fontSize = 9.sp)
                                    Text(row.nasabahName, modifier = Modifier.width(120.dp), fontSize = 9.sp, fontWeight = FontWeight.SemiBold)
                                    Text(row.nasabahClass, modifier = Modifier.width(70.dp), fontSize = 9.sp)
                                    Text(row.formattedDate.take(11), modifier = Modifier.width(120.dp), fontSize = 9.sp)
                                    Text(row.depositType, modifier = Modifier.weight(1f), fontSize = 9.sp)
                                    
                                    val isSetor = row.type == "SETORAN"
                                    Text(
                                        text = if (isSetor) viewModel.formatRupiah(row.amount) else "-",
                                        modifier = Modifier.width(90.dp),
                                        fontSize = 9.sp,
                                        textAlign = TextAlign.End,
                                        color = if (isSetor) BrandColors.Emerald else Color.Black
                                    )
                                    Text(
                                        text = if (!isSetor) viewModel.formatRupiah(row.amount) else "-",
                                        modifier = Modifier.width(90.dp),
                                        fontSize = 9.sp,
                                        textAlign = TextAlign.End,
                                        color = if (!isSetor) BrandColors.CoralRed else Color.Black
                                    )
                                    
                                    Box(
                                        modifier = Modifier.width(60.dp),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(
                                            text = if (row.approved) "Disetujui" else "Dipending",
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 8.sp,
                                            color = if (row.approved) BrandColors.Emerald else BrandColors.CoralRed
                                        )
                                    }
                                }
                            }
                        }

                        // Summaries
                        Spacer(modifier = Modifier.height(12.dp))
                        Divider(color = Color.Black)
                        Spacer(modifier = Modifier.height(4.dp))
                        
                        A4SummaryRow(label = "TOTAL KREDIT (SETORAN DANA MASUK):", valStr = viewModel.formatRupiah(reportData.totalCredit), viewModel)
                        A4SummaryRow(label = "TOTAL DEBET (PENARIKAN KELUAR):", valStr = viewModel.formatRupiah(reportData.totalDebit), viewModel)
                        A4SummaryRow(label = "NET MUTASI SALDO BUKU:", valStr = viewModel.formatRupiah(reportData.netBalance), viewModel, isBold = true)

                        Spacer(modifier = Modifier.height(28.dp))

                        // A4 Double Signature block
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.width(200.dp)) {
                                Text("Diketahui Oleh,", fontSize = 10.sp)
                                Text("Kepala Sekolah / Ketua Koperasi", fontSize = 10.sp, fontWeight = FontWeight.Bold)
                                Spacer(modifier = Modifier.height(56.dp))
                                Text("Drs. H. Mulyono, M.Pd", fontSize = 10.sp, fontWeight = FontWeight.Bold, textDecoration = TextDecoration.Underline)
                                Text("NIP: 19741210 200312 1 002", fontSize = 9.sp, color = Color.Gray)
                            }
                            Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.width(200.dp)) {
                                Text("Sidoarjo, Smesa Sesi Hari Ini.", fontSize = 10.sp)
                                Text("Disetujui Admin Keuangan,", fontSize = 10.sp, fontWeight = FontWeight.Bold)
                                Spacer(modifier = Modifier.height(56.dp))
                                Text(reportData.recapApprovedBy, fontSize = 10.sp, fontWeight = FontWeight.Bold, textDecoration = TextDecoration.Underline)
                                Text("ID Kepegawaian Bank Smesa", fontSize = 9.sp, color = Color.Gray)
                            }
                        }

                        Spacer(modifier = Modifier.height(42.dp))
                        Text(
                            text = "Laporan valid dibuat & ditanggungjawabkan secara digital dan legalitas terdaftar.",
                            fontSize = 8.sp,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.fillMaxWidth(),
                            color = Color.LightGray
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun A4SummaryRow(label: String, valStr: String, viewModel: AppViewModel, isBold: Boolean = false) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 2.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(text = label, fontSize = 10.sp, fontWeight = if (isBold) FontWeight.Bold else FontWeight.Normal)
        Text(text = valStr, fontSize = 10.sp, fontWeight = FontWeight.Bold, color = if (isBold) BrandColors.DeepBlue else Color.Black)
    }
}
