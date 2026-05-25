package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.animation.*
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import com.example.data.SchoolSetting
import com.example.ui.*
import com.example.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
    private val viewModel: AppViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    AppMainLayout(viewModel)
                }
            }
        }
    }
}

@Composable
fun AppMainLayout(viewModel: AppViewModel) {
    val currentScreen by viewModel.currentScreen.collectAsState()
    val activeReceipt by viewModel.activeReceipt.collectAsState()
    val activeReportData by viewModel.activeReportData.collectAsState()
    val setting by viewModel.schoolSetting.collectAsState()
    val school = setting ?: SchoolSetting()

    // Declare standard reactive navigation options
    val navigationMenus = listOf(
        NavigationMenu("Dashboard", "DASHBOARD", Icons.Default.Dashboard, Icons.Outlined.Dashboard),
        NavigationMenu("Data Nasabah", "NASABAH", Icons.Default.People, Icons.Outlined.People),
        NavigationMenu("Master Smesa", "MASTER_DATA", Icons.Default.FolderOpen, Icons.Outlined.Folder),
        NavigationMenu("Mutasi Kas", "TRANSAKSI", Icons.Default.Payments, Icons.Outlined.Payments),
        NavigationMenu("Rekap Ledger", "REKAP", Icons.Default.Assessment, Icons.Outlined.Assessment),
        NavigationMenu("Multiuser", "USERS", Icons.Default.PersonOutline, Icons.Outlined.Person),
        NavigationMenu("Logs Audit", "LOGS", Icons.Default.Terminal, Icons.Outlined.Terminal),
        NavigationMenu("Setelan Kwitansi", "SETTINGS", Icons.Default.Settings, Icons.Outlined.Settings)
    )

    if (currentScreen == "LOGIN") {
        LoginScreen(viewModel = viewModel)
    } else {
        ResponsiveAppShell(
            viewModel = viewModel,
            navigationItems = navigationMenus,
            activeScreen = currentScreen,
            onNavigate = { viewModel.navigateTo(it) }
        ) { paddingValues ->
            Box(modifier = Modifier.fillMaxSize()) {
                // Crossfade screen navigator for responsive slide reveals
                AnimatedContent(
                    targetState = currentScreen,
                    transitionSpec = {
                        (fadeIn() + scaleIn(initialScale = 0.95f)) togetherWith (fadeOut() + scaleOut(targetScale = 0.95f))
                    },
                    label = "ScreenNavigation"
                ) { screen ->
                    when (screen) {
                        "DASHBOARD" -> DashboardScreen(viewModel, paddingValues)
                        "NASABAH" -> NasabahScreen(viewModel, paddingValues)
                        "MASTER_DATA" -> MasterDataScreen(viewModel, paddingValues)
                        "TRANSAKSI" -> TransactionScreen(viewModel, paddingValues)
                        "REKAP" -> RekapScreen(viewModel, paddingValues)
                        "USERS" -> UserScreen(viewModel, paddingValues)
                        "LOGS" -> LogScreen(viewModel, paddingValues)
                        "SETTINGS" -> SettingsScreen(viewModel, paddingValues)
                        else -> DashboardScreen(viewModel, paddingValues)
                    }
                }
            }
        }
    }

    // Modal Receipt overlay (58mm Paper ticket preview)
    activeReceipt?.let { tx ->
        ThermalReceiptDialog(
            transaction = tx,
            viewModel = viewModel,
            setting = school,
            onDismiss = { viewModel.dismissReceipt() }
        )
    }

    // Modal Report PDF ledger overlay (A4 Ledger sheet preview with visual kop)
    activeReportData?.let { report ->
        A4ReportDialog(
            reportData = report,
            viewModel = viewModel,
            setting = school,
            onDismiss = { viewModel.dismissReportPrint() }
        )
    }
}
