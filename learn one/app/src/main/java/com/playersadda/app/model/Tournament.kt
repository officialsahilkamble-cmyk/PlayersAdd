package com.playersadda.app.model

data class Tournament(
    val matchId: String = "",
    val gameName: String = "",
    val matchType: String = "", // Solo, Duo, Squad
    val entryFee: Int = 0,
    val prize: Int = 0,
    val maxPlayers: Int = 100,
    val joinedPlayers: List<String> = emptyList(),
    val timing: Long = 0,
    val matchRules: String = "",
    val resultImage: String = "",
    val winnerId: String = ""
) {
    fun getSlotsLeft(): Int = maxPlayers - joinedPlayers.size
}
