package com.playersadda.app.model

data class User(
    val userId: String = "",
    val name: String = "",
    val phone: String = "",
    val profileImage: String = "",
    val referralCode: String = "",
    val referredBy: String = "",
    val walletBalance: Double = 0.0,
    val winningsBalance: Double = 0.0
)
