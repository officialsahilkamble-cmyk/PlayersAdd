package com.playersadda.app.ui.home

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.playersadda.app.model.Tournament
import com.playersadda.app.repository.TournamentRepository
import com.playersadda.app.utils.Resource
import kotlinx.coroutines.launch

class HomeViewModel : ViewModel() {

    private val repository = TournamentRepository()

    private val _tournaments = MutableLiveData<Resource<List<Tournament>>>()
    val tournaments: LiveData<Resource<List<Tournament>>> = _tournaments

    init {
        getTournaments()
    }

    fun getTournaments() {
        _tournaments.value = Resource.Loading()
        viewModelScope.launch {
            _tournaments.value = repository.getTournaments()
        }
    }
}
