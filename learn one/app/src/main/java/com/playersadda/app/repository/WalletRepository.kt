package com.playersadda.app.repository

import android.net.Uri
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.storage.FirebaseStorage
import com.playersadda.app.model.Deposit
import com.playersadda.app.model.Withdrawal
import com.playersadda.app.utils.Constants
import com.playersadda.app.utils.Resource
import kotlinx.coroutines.tasks.await
import java.util.UUID

class WalletRepository {

    private val firestore = FirebaseFirestore.getInstance()
    private val storage = FirebaseStorage.getInstance()

    suspend fun requestDeposit(deposit: Deposit, imageUri: Uri): Resource<Boolean> {
        return try {
            // Upload screenshot
            val ref = storage.reference.child("deposits/${UUID.randomUUID()}")
            ref.putFile(imageUri).await()
            val downloadUrl = ref.downloadUrl.await().toString()

            val finalDeposit = deposit.copy(screenshotUrl = downloadUrl)
            
            firestore.collection(Constants.DEPOSITS_COLLECTION)
                .document(finalDeposit.depositId)
                .set(finalDeposit)
                .await()
            
            Resource.Success(true)
        } catch (e: Exception) {
            Resource.Error(e.message ?: "Unknown error")
        }
    }

    suspend fun requestWithdrawal(withdrawal: Withdrawal): Resource<Boolean> {
        return try {
            firestore.collection(Constants.WITHDRAWALS_COLLECTION)
                .document(withdrawal.withdrawId)
                .set(withdrawal)
                .await()
            Resource.Success(true)
        } catch (e: Exception) {
            Resource.Error(e.message ?: "Unknown error")
        }
    }
}
