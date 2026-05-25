package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class User(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val username: String,
    val passwordHash: String, // String comparison for password
    val fullName: String,
    val role: String, // "ADMIN" or "USER"
    val isActive: Boolean = true
)

@Entity(tableName = "nasabah")
data class Nasabah(
    @PrimaryKey val id: String, // Standard ID entered or generated, e.g. "NS-001"
    val fullName: String,
    val placeOfBirth: String,
    val dateOfBirth: String,
    val studentClass: String, // Kelas
    val major: String, // Jurusan
    val balance: Double = 0.0 // Cached balance for quick queries, updated on transaction
)

@Entity(tableName = "master_items")
data class MasterItem(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val category: String, // "KELAS", "JURUSAN", "JENIS_SETORAN"
    val value: String
)

@Entity(tableName = "transactions")
data class FinanceTransaction(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val nasabahId: String,
    val amount: Double,
    val type: String, // "SETORAN" or "TARIKAN"
    val depositType: String, // E.g., "Setoran Wajib", "Tabungan Sukarela", "Penarikan"
    val timestamp: Long,
    val operatorUsername: String, // Logged in user who made it
    val isApprovedByAdmin: Boolean = false, // Approved flag for report/recap
    val remarks: String = ""
)

@Entity(tableName = "audit_logs")
data class AuditLog(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val username: String,
    val activity: String,
    val timestamp: Long = System.currentTimeMillis()
)

@Entity(tableName = "school_settings")
data class SchoolSetting(
    @PrimaryKey val id: Int = 1, // Single-row record
    val schoolName: String = "SMK NEGERI 1 SMESA",
    val address: String = "Jl. Raya Smesa No. 45, Sidoarjo",
    val logoLeftIndex: Int = 0, // Selection index for built-in visual logos
    val logoRightIndex: Int = 1  // Selection index for secondary logos
)
