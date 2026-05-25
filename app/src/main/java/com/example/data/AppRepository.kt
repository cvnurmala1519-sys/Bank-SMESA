package com.example.data

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.firstOrNull

class AppRepository(private val db: AppDatabase) {
    val userDao = db.userDao()
    val nasabahDao = db.nasabahDao()
    val masterItemDao = db.masterItemDao()
    val transactionDao = db.transactionDao()
    val auditLogDao = db.auditLogDao()
    val settingDao = db.settingDao()

    // Flows
    val allUsersFlow: Flow<List<User>> = userDao.getAllUsersFlow()
    val allNasabahFlow: Flow<List<Nasabah>> = nasabahDao.getAllNasabahFlow()
    val allMasterItemsFlow: Flow<List<MasterItem>> = masterItemDao.getAllMasterItemsFlow()
    val allTransactionsFlow: Flow<List<FinanceTransaction>> = transactionDao.getAllTransactionsFlow()
    val allLogsFlow: Flow<List<AuditLog>> = auditLogDao.getAllLogsFlow()
    val schoolSettingFlow: Flow<SchoolSetting?> = settingDao.getSettingFlow()

    fun getMasterItemsByCategoryFlow(category: String): Flow<List<MasterItem>> =
        masterItemDao.getMasterItemsByCategoryFlow(category)

    fun getTransactionsByNasabahFlow(nasabahId: String): Flow<List<FinanceTransaction>> =
        transactionDao.getTransactionsByNasabahFlow(nasabahId)

    // Log Activity helper
    suspend fun logActivity(username: String, activity: String) {
        auditLogDao.insertLog(AuditLog(username = username, activity = activity))
    }

    // Initialize/Seed standard data if empty
    suspend fun initializeDatabaseIfEmpty() {
        // 1. Seed default user if empty
        val userCount = userDao.countUsers()
        if (userCount == 0) {
            val defaultAdmin = User(
                username = "admin",
                passwordHash = "admin123", // plaintext password as requested
                fullName = "Admin Bank Smesa",
                role = "ADMIN",
                isActive = true
            )
            val defaultUser = User(
                username = "teller",
                passwordHash = "teller123",
                fullName = "Siti Rahma (Teller)",
                role = "USER",
                isActive = true
            )
            userDao.insertUser(defaultAdmin)
            userDao.insertUser(defaultUser)
            logActivity("SYSTEM", "Default users 'admin' and 'teller' initialized.")
        }

        // 2. Seed master items if empty
        val itemCount = masterItemDao.countMasterItems()
        if (itemCount == 0) {
            val classes = listOf("X RPL 1", "X RPL 2", "XI RPL 1", "XI RPL 2", "XII RPL 1", "XII RPL 2", "X TKJ 1", "XI TKJ 1", "XII TKJ 1", "X AKL 1", "XI AKL 1", "XII AKL 1")
            val majors = listOf("RPL (Rekayasa Perangkat Lunak)", "TKJ (Teknik Komputer Jaringan)", "AKL (Akuntansi & Keuangan Lembaga)", "DKV (Desain Komunikasi Visual)")
            val depositTypes = listOf("Setoran Wajib", "Setoran Sukarela", "Tabungan Kemanusiaan", "Tabungan Kegiatan Mandiri", "Tabungan Kurban")

            classes.forEach { masterItemDao.insertMasterItem(MasterItem(category = "KELAS", value = it)) }
            majors.forEach { masterItemDao.insertMasterItem(MasterItem(category = "JURUSAN", value = it)) }
            depositTypes.forEach { masterItemDao.insertMasterItem(MasterItem(category = "JENIS_SETORAN", value = it)) }

            logActivity("SYSTEM", "Default master items (classes, majors, types) initialized.")
        }

        // 3. Seed school settings if empty
        val currentSetting = settingDao.getSettingDirect()
        if (currentSetting == null) {
            settingDao.saveSetting(
                SchoolSetting(
                    id = 1,
                    schoolName = "SMK NEGERI 1 SMESA",
                    address = "Jl. Raya Smesa No. 45, Sidoarjo",
                    logoLeftIndex = 0, // Blue school bank logo
                    logoRightIndex = 1 // Green networking network logo
                )
            )
            logActivity("SYSTEM", "Default school settings initialized.")
        }

        // 4. Seed a few starter clients (Nasabah) to avoid blank screens if none exist
        val currentNasabah = nasabahDao.getAllNasabahList()
        if (currentNasabah.isEmpty()) {
            val sampleNasabahList = listOf(
                Nasabah("NS-001", "Ahmad Fauzi", "Sidoarjo", "2010-04-12", "XI RPL 1", "RPL (Rekayasa Perangkat Lunak)", 150000.0),
                Nasabah("NS-002", "Budi Hermawan", "Surabaya", "2009-08-22", "XI TKJ 1", "TKJ (Teknik Komputer Jaringan)", 250000.0),
                Nasabah("NS-003", "Citra Kirana", "Sidoarjo", "2010-12-05", "X RPL 1", "RPL (Rekayasa Perangkat Lunak)", 500000.0),
                Nasabah("NS-004", "Dina Lestari", "Gresik", "2009-01-18", "XII AKL 1", "AKL (Akuntansi & Keuangan Lembaga)", 50000.0)
            )
            nasabahDao.insertNasabahList(sampleNasabahList)

            // Add corresponding initial transactions
            val transactions = listOf(
                FinanceTransaction(nasabahId = "NS-001", amount = 150000.0, type = "SETORAN", depositType = "Setoran Wajib", timestamp = System.currentTimeMillis() - 86400000 * 3, operatorUsername = "admin", isApprovedByAdmin = true),
                FinanceTransaction(nasabahId = "NS-002", amount = 300000.0, type = "SETORAN", depositType = "Setoran Sukarela", timestamp = System.currentTimeMillis() - 86400000 * 2, operatorUsername = "teller", isApprovedByAdmin = true),
                FinanceTransaction(nasabahId = "NS-002", amount = 50000.0, type = "TARIKAN", depositType = "Penarikan", timestamp = System.currentTimeMillis() - 86400000 * 1, operatorUsername = "teller", isApprovedByAdmin = true),
                FinanceTransaction(nasabahId = "NS-003", amount = 500000.0, type = "SETORAN", depositType = "Tabungan Kurban", timestamp = System.currentTimeMillis() - 86400000 * 4, operatorUsername = "admin", isApprovedByAdmin = true),
                FinanceTransaction(nasabahId = "NS-004", amount = 50000.0, type = "SETORAN", depositType = "Setoran Wajib", timestamp = System.currentTimeMillis() - 3600000 * 2, operatorUsername = "teller", isApprovedByAdmin = false)
            )

            for (tx in transactions) {
                transactionDao.insertTransaction(tx)
            }
            logActivity("SYSTEM", "Sample Client and Transactions seeded.")
        }
    }
}
