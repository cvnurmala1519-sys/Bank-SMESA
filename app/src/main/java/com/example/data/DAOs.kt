package com.example.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface UserDao {
    @Query("SELECT * FROM users ORDER BY username ASC")
    fun getAllUsersFlow(): Flow<List<User>>

    @Query("SELECT * FROM users WHERE username = :username LIMIT 1")
    suspend fun getUserByUsername(username: String): User?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUser(user: User)

    @Update
    suspend fun updateUser(user: User)

    @Delete
    suspend fun deleteUser(user: User)

    @Query("SELECT COUNT(*) FROM users")
    suspend fun countUsers(): Int
}

@Dao
interface NasabahDao {
    @Query("SELECT * FROM nasabah ORDER BY fullName ASC")
    fun getAllNasabahFlow(): Flow<List<Nasabah>>

    @Query("SELECT * FROM nasabah ORDER BY fullName ASC")
    suspend fun getAllNasabahList(): List<Nasabah>

    @Query("SELECT * FROM nasabah WHERE id = :id LIMIT 1")
    suspend fun getNasabahById(id: String): Nasabah?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertNasabah(nasabah: Nasabah)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertNasabahList(nasabahList: List<Nasabah>)

    @Update
    suspend fun updateNasabah(nasabah: Nasabah)

    @Delete
    suspend fun deleteNasabah(nasabah: Nasabah)
}

@Dao
interface MasterItemDao {
    @Query("SELECT * FROM master_items ORDER BY category ASC, value ASC")
    fun getAllMasterItemsFlow(): Flow<List<MasterItem>>

    @Query("SELECT * FROM master_items WHERE category = :category ORDER BY value ASC")
    fun getMasterItemsByCategoryFlow(category: String): Flow<List<MasterItem>>

    @Query("SELECT * FROM master_items WHERE category = :category ORDER BY value ASC")
    suspend fun getMasterItemsByCategory(category: String): List<MasterItem>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMasterItem(item: MasterItem)

    @Delete
    suspend fun deleteMasterItem(item: MasterItem)

    @Query("SELECT COUNT(*) FROM master_items")
    suspend fun countMasterItems(): Int
}

@Dao
interface FinanceTransactionDao {
    @Query("SELECT * FROM transactions ORDER BY timestamp DESC")
    fun getAllTransactionsFlow(): Flow<List<FinanceTransaction>>

    @Query("SELECT * FROM transactions ORDER BY timestamp DESC")
    suspend fun getAllTransactionsList(): List<FinanceTransaction>

    @Query("SELECT * FROM transactions WHERE nasabahId = :nasabahId ORDER BY timestamp DESC")
    fun getTransactionsByNasabahFlow(nasabahId: String): Flow<List<FinanceTransaction>>

    @Query("SELECT * FROM transactions WHERE nasabahId = :nasabahId ORDER BY timestamp DESC")
    suspend fun getTransactionsByNasabah(nasabahId: String): List<FinanceTransaction>

    @Query("SELECT * FROM transactions WHERE timestamp >= :startTime AND timestamp <= :endTime ORDER BY timestamp DESC")
    fun getTransactionsByDateRangeFlow(startTime: Long, endTime: Long): Flow<List<FinanceTransaction>>

    @Query("SELECT * FROM transactions WHERE timestamp >= :startTime AND timestamp <= :endTime ORDER BY timestamp DESC")
    suspend fun getTransactionsByDateRange(startTime: Long, endTime: Long): List<FinanceTransaction>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTransaction(transaction: FinanceTransaction): Long

    @Delete
    suspend fun deleteTransaction(transaction: FinanceTransaction)

    @Query("UPDATE transactions SET isApprovedByAdmin = :approved WHERE id = :transactionId")
    suspend fun updateApproval(transactionId: Int, approved: Boolean)

    @Query("UPDATE transactions SET isApprovedByAdmin = :approved WHERE timestamp >= :startTime AND timestamp <= :endTime")
    suspend fun approveTransactionsInDateRange(startTime: Long, endTime: Long, approved: Boolean)
}

@Dao
interface AuditLogDao {
    @Query("SELECT * FROM audit_logs ORDER BY timestamp DESC LIMIT 500")
    fun getAllLogsFlow(): Flow<List<AuditLog>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertLog(log: AuditLog)

    @Query("DELETE FROM audit_logs")
    suspend fun clearLogs()
}

@Dao
interface SchoolSettingDao {
    @Query("SELECT * FROM school_settings WHERE id = 1 LIMIT 1")
    fun getSettingFlow(): Flow<SchoolSetting?>

    @Query("SELECT * FROM school_settings WHERE id = 1 LIMIT 1")
    suspend fun getSettingDirect(): SchoolSetting?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun saveSetting(setting: SchoolSetting)
}
