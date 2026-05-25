package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.*
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.text.NumberFormat
import java.text.SimpleDateFormat
import java.util.*

class AppViewModel(application: Application) : AndroidViewModel(application) {
    private val database = AppDatabase.getDatabase(application)
    val repository = AppRepository(database)

    // Current Screen Navigation state: "LOGIN", "DASHBOARD", "NASABAH", "MASTER_DATA", "TRANSAKSI", "REKAP", "USERS", "LOGS", "SETTINGS"
    private val _currentScreen = MutableStateFlow("LOGIN")
    val currentScreen: StateFlow<String> = _currentScreen

    // Current Logged-in User
    private val _currentUser = MutableStateFlow<User?>(null)
    val currentUser: StateFlow<User?> = _currentUser

    // Master list flows
    val usersList = repository.allUsersFlow.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
    val nasabahList = repository.allNasabahFlow.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
    val masterItemsList = repository.allMasterItemsFlow.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
    val transactionsList = repository.allTransactionsFlow.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
    val auditLogsList = repository.allLogsFlow.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
    val schoolSetting = repository.schoolSettingFlow.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)

    // Derived category flows for master items
    val kelasItems = masterItemsList.map { items -> items.filter { it.category == "KELAS" } }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
    val jurusanItems = masterItemsList.map { items -> items.filter { it.category == "JURUSAN" } }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
    val jenisSetoranItems = masterItemsList.map { items -> items.filter { it.category == "JENIS_SETORAN" } }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // Active Selection State for detail views or editing
    val selectedNasabah = MutableStateFlow<Nasabah?>(null)
    val selectedNasabahTransactions = selectedNasabah.flatMapLatest { nasabah ->
        if (nasabah == null) flowOf(emptyList())
        else repository.getTransactionsByNasabahFlow(nasabah.id)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // Active Transaction Receipt state for simulated 58mm Thermal Receipt dialog
    private val _activeReceipt = MutableStateFlow<FinanceTransaction?>(null)
    val activeReceipt: StateFlow<FinanceTransaction?> = _activeReceipt

    // Active A4 Report state for simulated A4 PDF print
    private val _activeReportData = MutableStateFlow<ReportPrintData?>(null)
    val activeReportData: StateFlow<ReportPrintData?> = _activeReportData

    // Search and filters
    val nasabahQuery = MutableStateFlow("")
    val filteredNasabah = combine(nasabahList, nasabahQuery) { list, query ->
        if (query.isBlank()) list
        else list.filter {
            it.fullName.contains(query, ignoreCase = true) ||
            it.id.contains(query, ignoreCase = true) ||
            it.studentClass.contains(query, ignoreCase = true) ||
            it.major.contains(query, ignoreCase = true)
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // Transaction screening parameters
    val transactionQuery = MutableStateFlow("")
    val filteredTransactions = combine(transactionsList, transactionQuery) { list, query ->
        if (query.isBlank()) list
        else list.filter {
            it.nasabahId.contains(query, ignoreCase = true) ||
            it.depositType.contains(query, ignoreCase = true) ||
            it.type.contains(query, ignoreCase = true)
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // Login status message
    private val _loginErrorMessage = MutableStateFlow<String?>(null)
    val loginErrorMessage: StateFlow<String?> = _loginErrorMessage

    // Initialization block
    init {
        viewModelScope.launch {
            repository.initializeDatabaseIfEmpty()
        }
    }

    // Action Methods

    fun login(username: String, passwordEntered: String) {
        viewModelScope.launch {
            _loginErrorMessage.value = null
            val user = repository.userDao.getUserByUsername(username)
            if (user == null) {
                _loginErrorMessage.value = "Username tidak terdaftar!"
            } else if (!user.isActive) {
                _loginErrorMessage.value = "Akun tidak aktif, hubungi Admin!"
            } else if (user.passwordHash != passwordEntered) {
                _loginErrorMessage.value = "Password salah!"
            } else {
                _currentUser.value = user
                _currentScreen.value = "DASHBOARD"
                repository.logActivity(username, "Pengguna berhasil masuk ke sistem.")
            }
        }
    }

    fun logout() {
        val user = _currentUser.value
        if (user != null) {
            viewModelScope.launch {
                repository.logActivity(user.username, "Pengguna keluar dari sistem.")
                _currentUser.value = null
                _currentScreen.value = "LOGIN"
            }
        }
    }

    fun navigateTo(screenName: String) {
        _currentScreen.value = screenName
    }

    // --- CRUD User (Admin Only) ---
    fun saveUser(user: User) {
        viewModelScope.launch {
            repository.userDao.insertUser(user)
            repository.logActivity(_currentUser.value?.username ?: "ADMIN", "Menyimpan/Mengedit user: ${user.username}")
        }
    }

    fun deleteUser(user: User) {
        viewModelScope.launch {
            repository.userDao.deleteUser(user)
            repository.logActivity(_currentUser.value?.username ?: "ADMIN", "Menghapus user: ${user.username}")
        }
    }

    // --- CRUD Nasabah ---
    fun saveNasabah(nasabah: Nasabah) {
        viewModelScope.launch {
            val existing = repository.nasabahDao.getNasabahById(nasabah.id)
            val updated = if (existing != null) {
                // Keep the existing balance unless updated dynamically
                nasabah.copy(balance = existing.balance)
            } else {
                nasabah.copy(balance = 0.0)
            }
            repository.nasabahDao.insertNasabah(updated)
            repository.logActivity(_currentUser.value?.username ?: "TELE", "Menyimpan/Mengedit nasabah: ${nasabah.fullName} (${nasabah.id})")
        }
    }

    fun deleteNasabah(nasabah: Nasabah) {
        viewModelScope.launch {
            repository.nasabahDao.deleteNasabah(nasabah)
            repository.logActivity(_currentUser.value?.username ?: "TELE", "Menghapus nasabah: ${nasabah.fullName} (${nasabah.id})")
            if (selectedNasabah.value?.id == nasabah.id) {
                selectedNasabah.value = null
            }
        }
    }

    // --- CRUD Master Items ---
    fun addMasterItem(category: String, value: String) {
        if (value.isBlank()) return
        viewModelScope.launch {
            repository.masterItemDao.insertMasterItem(MasterItem(category = category, value = value))
            repository.logActivity(_currentUser.value?.username ?: "ADMIN", "Menambah data master $category: $value")
        }
    }

    fun deleteMasterItem(item: MasterItem) {
        viewModelScope.launch {
            repository.masterItemDao.deleteMasterItem(item)
            repository.logActivity(_currentUser.value?.username ?: "ADMIN", "Menghapus data master ${item.category}: ${item.value}")
        }
    }

    // --- Financial Transactions ---
    // Returns transaction success status or error string
    suspend fun processTransaction(
        nasabahId: String,
        amount: Double,
        type: String, // "SETORAN" or "TARIKAN"
        depositType: String,
        remarks: String
    ): TransactionResult {
        if (amount <= 0.0) return TransactionResult.Error("Jumlah transaksi harus lebih dari Rp 0")
        
        val nasabah = repository.nasabahDao.getNasabahById(nasabahId)
            ?: return TransactionResult.Error("Nasabah dengan ID $nasabahId tidak ditemukan!")

        if (type == "TARIKAN" && nasabah.balance < amount) {
            return TransactionResult.Error("Saldo tidak mencukupi untuk penarikan! Saldo saat ini: " + formatRupiah(nasabah.balance))
        }

        val operator = _currentUser.value?.username ?: "Unknown"
        val newBalance = if (type == "SETORAN") nasabah.balance + amount else nasabah.balance - amount

        val transaction = FinanceTransaction(
            nasabahId = nasabahId,
            amount = amount,
            type = type,
            depositType = depositType,
            timestamp = System.currentTimeMillis(),
            operatorUsername = operator,
            remarks = remarks
        )

        // DB Operations
        val txId = repository.transactionDao.insertTransaction(transaction)
        val savedTx = transaction.copy(id = txId.toInt())

        // Update nasabah balance
        repository.nasabahDao.insertNasabah(nasabah.copy(balance = newBalance))
        
        // Log auditing info
        repository.logActivity(operator, "Input Transaksi $type Nasabah: ${nasabah.fullName} senilai " + formatRupiah(amount))

        // Trigger Receipt Preview
        _activeReceipt.value = savedTx

        return TransactionResult.Success(savedTx)
    }

    fun dismissReceipt() {
        _activeReceipt.value = null
    }

    // --- Rekap / Approval Functions ---
    fun approveTransactionsInDateRange(startTime: Long, endTime: Long) {
        viewModelScope.launch {
            repository.transactionDao.approveTransactionsInDateRange(startTime, endTime, true)
            repository.logActivity(_currentUser.value?.username ?: "ADMIN", "Menyetujui rekap transaksi periode harian/bulanan.")
        }
    }

    fun createA4Report(title: String, startTime: Long, endTime: Long) {
        viewModelScope.launch {
            val txs = repository.transactionDao.getTransactionsByDateRange(startTime, endTime)
            // Fetch all nasabah keys to construct maps for display
            val allNsb = repository.nasabahDao.getAllNasabahList().associateBy { it.id }
            
            var totalSetoran = 0.0
            var totalTarikan = 0.0
            val items = txs.map { tx ->
                val ns = allNsb[tx.nasabahId]
                if (tx.type == "SETORAN") totalSetoran += tx.amount else totalTarikan += tx.amount
                ReportRowItem(
                    txId = tx.id.toString(),
                    nasabahId = tx.nasabahId,
                    nasabahName = ns?.fullName ?: "Tidak Diketahui",
                    nasabahClass = ns?.studentClass ?: "-",
                    type = tx.type,
                    depositType = tx.depositType,
                    amount = tx.amount,
                    formattedDate = formatDateDetailed(tx.timestamp),
                    officer = tx.operatorUsername,
                    approved = tx.isApprovedByAdmin
                )
            }

            _activeReportData.value = ReportPrintData(
                reportTitle = title,
                items = items,
                totalDebit = totalTarikan, // Debet: Petugas mengeluarkan uang (Penarikan)
                totalCredit = totalSetoran, // Kredit: Petugas menerima uang (Setoran)
                netBalance = totalSetoran - totalTarikan,
                generatedAt = formatDateDetailed(System.currentTimeMillis()),
                recapApprovedBy = _currentUser.value?.fullName ?: "Administrator"
            )
        }
    }

    fun dismissReportPrint() {
        _activeReportData.value = null
    }

    // --- Bulk Import / Simulated CSV Upload ---
    fun importNasabahFromCSV(csvText: String): ImportResult {
        try {
            val lines = csvText.lines()
                .map { it.trim() }
                .filter { it.isNotEmpty() && !it.startsWith("ID,") && !it.startsWith("ID Nasabah") } // remove headers
            
            if (lines.isEmpty()) {
                return ImportResult.Error("Format kosong atau tidak valid!")
            }

            val importedNasabah = mutableListOf<Nasabah>()
            var successCount = 0
            var failCount = 0

            for (line in lines) {
                // split by comma or semicolon
                val parts = if (line.contains(";")) line.split(";") else line.split(",")
                if (parts.size >= 5) {
                    val id = parts[0].trim().removeSurrounding("\"")
                    val nama = parts[1].trim().removeSurrounding("\"")
                    val tempatLahir = parts[2].trim().removeSurrounding("\"")
                    val tglLahir = parts[3].trim().removeSurrounding("\"")
                    val kelas = parts[4].trim().removeSurrounding("\"")
                    val jurusan = if (parts.size > 5) parts[5].trim().removeSurrounding("\"") else "-"
                    
                    if (id.isNotEmpty() && nama.isNotEmpty()) {
                        importedNasabah.add(
                            Nasabah(
                                id = id,
                                fullName = nama,
                                placeOfBirth = tempatLahir,
                                dateOfBirth = tglLahir,
                                studentClass = kelas,
                                major = jurusan,
                                balance = 0.0 // new uploads start with 0 balance
                            )
                        )
                        successCount++
                    } else {
                        failCount++
                    }
                } else {
                    failCount++
                }
            }

            if (importedNasabah.isNotEmpty()) {
                viewModelScope.launch {
                    repository.nasabahDao.insertNasabahList(importedNasabah)
                    repository.logActivity(_currentUser.value?.username ?: "SYSTEM", "Mengupload file template nasabah: $successCount diimpor.")
                }
                return ImportResult.Success("Berhasil mengimpor $successCount nasabah." + (if (failCount > 0) " $failCount baris gagal diproses." else ""))
            }

            return ImportResult.Error("Tidak ada baris data valid yang terdeteksi.")
        } catch (e: Exception) {
            return ImportResult.Error("Error parsing: ${e.localizedMessage}")
        }
    }

    // --- Settings Update (Admin Only) ---
    fun updateSettings(name: String, addr: String, logoLeftIdx: Int, logoRightIdx: Int) {
        viewModelScope.launch {
            val update = SchoolSetting(
                id = 1,
                schoolName = name,
                address = addr,
                logoLeftIndex = logoLeftIdx,
                logoRightIndex = logoRightIdx
            )
            repository.settingDao.saveSetting(update)
            repository.logActivity(_currentUser.value?.username ?: "ADMIN", "Mengubah pengaturan nama sekolah & logo: $name.")
        }
    }

    fun clearAllLogs() {
        viewModelScope.launch {
            repository.auditLogDao.clearLogs()
            repository.logActivity(_currentUser.value?.username ?: "ADMIN", "Membersihkan seluruh log aktivitas.")
        }
    }

    // Formatting utilities
    fun formatRupiah(value: Double): String {
        return try {
            val format = NumberFormat.getCurrencyInstance(Locale("id", "ID"))
            format.format(value)
        } catch (e: Exception) {
            "Rp " + String.format(Locale.US, "%,.2f", value)
        }
    }

    fun formatDateDetailed(timestamp: Long): String {
        val sdf = SimpleDateFormat("dd MMM yyyy HH:mm:ss", Locale("id", "ID"))
        return sdf.format(Date(timestamp))
    }

    sealed interface TransactionResult {
        data class Success(val transaction: FinanceTransaction) : TransactionResult
        data class Error(val message: String) : TransactionResult
    }

    sealed interface ImportResult {
        data class Success(val message: String) : ImportResult
        data class Error(val message: String) : ImportResult
    }
}

// Helper models for report mapping
data class ReportRowItem(
    val txId: String,
    val nasabahId: String,
    val nasabahName: String,
    val nasabahClass: String,
    val type: String, // "SETORAN" or "TARIKAN"
    val depositType: String,
    val amount: Double,
    val formattedDate: String,
    val officer: String,
    val approved: Boolean
)

data class ReportPrintData(
    val reportTitle: String,
    val items: List<ReportRowItem>,
    val totalDebit: Double,
    val totalCredit: Double,
    val netBalance: Double,
    val generatedAt: String,
    val recapApprovedBy: String
)
