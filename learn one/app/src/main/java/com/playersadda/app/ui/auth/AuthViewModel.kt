package com.playersadda.app.ui.auth

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.playersadda.app.model.User
import com.playersadda.app.repository.AuthRepository
import com.playersadda.app.utils.Resource
import kotlinx.coroutines.launch

class AuthViewModel : ViewModel() {

    private val repository = AuthRepository()

    private val _userState = MutableLiveData<Resource<User>>()
    val userState: LiveData<Resource<User>> = _userState

    private val _createUserState = MutableLiveData<Resource<Boolean>>()
    val createUserState: LiveData<Resource<Boolean>> = _createUserState

    fun checkUserExists(userId: String) {
        _userState.value = Resource.Loading()
        viewModelScope.launch {
            _userState.value = repository.getUserProfile(userId)
        }
    }

    fun createUser(user: User) {
        _createUserState.value = Resource.Loading()
        viewModelScope.launch {
            _createUserState.value = repository.createUser(user)
        }
    }
}
