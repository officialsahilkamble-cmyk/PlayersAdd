package com.playersadda.app.model

data class Withdrawal(
    val withdrawId: String = "",
    val userId: String = "",
    val amount: Double = 0.0,
    val upiId: String = "",
    val status: String = "pending", // pending, approved, rejected
    val timestamp: Long = System.currentTimeMillis()
)
