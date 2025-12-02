package com.playersadda.app.ui.wallet

import android.net.Uri
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.playersadda.app.model.Deposit
import com.playersadda.app.model.Withdrawal
import com.playersadda.app.repository.WalletRepository
import com.playersadda.app.utils.Resource
import kotlinx.coroutines.launch

class WalletViewModel : ViewModel() {

    private val repository = WalletRepository()

    private val _depositState = MutableLiveData<Resource<Boolean>>()
    val depositState: LiveData<Resource<Boolean>> = _depositState

    private val _withdrawState = MutableLiveData<Resource<Boolean>>()
    val withdrawState: LiveData<Resource<Boolean>> = _withdrawState

    fun requestDeposit(deposit: Deposit, imageUri: Uri) {
        _depositState.value = Resource.Loading()
        viewModelScope.launch {
            _depositState.value = repository.requestDeposit(deposit, imageUri)
        }
    }

    fun requestWithdrawal(withdrawal: Withdrawal) {
        _withdrawState.value = Resource.Loading()
        viewModelScope.launch {
            _withdrawState.value = repository.requestWithdrawal(withdrawal)
        }
    }
}
