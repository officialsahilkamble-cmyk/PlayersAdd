package com.playersadda.app.model

data class Deposit(
    val depositId: String = "",
    val userId: String = "",
    val amount: Double = 0.0,
    val trxId: String = "",
    val upiApp: String = "",
    val screenshotUrl: String = "",
    val status: String = "pending", // pending, approved, rejected
    val timestamp: Long = System.currentTimeMillis()
)
