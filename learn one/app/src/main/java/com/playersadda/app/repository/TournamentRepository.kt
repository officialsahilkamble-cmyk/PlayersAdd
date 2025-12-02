package com.playersadda.app.repository

import com.google.firebase.firestore.FirebaseFirestore
import com.playersadda.app.model.Tournament
import com.playersadda.app.utils.Constants
import com.playersadda.app.utils.Resource
import kotlinx.coroutines.tasks.await

class TournamentRepository {

    private val firestore = FirebaseFirestore.getInstance()

    suspend fun getTournaments(): Resource<List<Tournament>> {
        return try {
            val snapshot = firestore.collection(Constants.TOURNAMENTS_COLLECTION)
                .get()
                .await()
            val tournaments = snapshot.toObjects(Tournament::class.java)
            Resource.Success(tournaments)
        } catch (e: Exception) {
            Resource.Error(e.message ?: "Unknown error")
        }
    }

    suspend fun joinTournament(matchId: String, userId: String, entryFee: Int): Resource<Boolean> {
        return try {
            val matchRef = firestore.collection(Constants.TOURNAMENTS_COLLECTION).document(matchId)
            val userRef = firestore.collection(Constants.USERS_COLLECTION).document(userId)

            firestore.runTransaction { transaction ->
                val match = transaction.get(matchRef).toObject(Tournament::class.java)!!
                val user = transaction.get(userRef).toObject(com.playersadda.app.model.User::class.java)!!

                if (user.walletBalance >= entryFee) {
                    val newBalance = user.walletBalance - entryFee
                    val newJoinedPlayers = match.joinedPlayers.toMutableList().apply { add(userId) }

                    transaction.update(userRef, "walletBalance", newBalance)
                    transaction.update(matchRef, "joinedPlayers", newJoinedPlayers)
                } else {
                    throw Exception("Insufficient balance")
                }
            }.await()
            Resource.Success(true)
        } catch (e: Exception) {
            Resource.Error(e.message ?: "Unknown error")
        }
    }
}
