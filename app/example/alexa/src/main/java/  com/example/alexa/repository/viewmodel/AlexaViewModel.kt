package com.example.alexa.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.alexa.repository.AlexaRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class AlexaViewModel(private val repository: AlexaRepository = AlexaRepository()) : ViewModel() {

    private val _response = MutableStateFlow<String?>(null)
    val response: StateFlow<String?> = _response

    fun sendPrompt(userPrompt: String) {
        viewModelScope.launch {
            val result = repository.sendPrompt(userPrompt)
            _response.value = result
        }
    }
}
