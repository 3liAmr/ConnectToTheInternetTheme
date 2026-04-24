package com.example.connecttotheinternettheme.Data.ViewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.connecttotheinternettheme.Data.network.ApiService
import com.example.connecttotheinternettheme.Data.network.RetrofitClient.apiService
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class CategoryViewModel: ViewModel() {
    private var _uiHandling = MutableStateFlow<UiStateSealedClass>(UiStateSealedClass.Loading)
    val uiHAndling = _uiHandling.asStateFlow()
    init {
        fetchCategories()
    }
    private fun fetchCategories(){
        viewModelScope.launch {
            try {
                val response = apiService.getCategories()
                _uiHandling.value = UiStateSealedClass.Success(response.categories)

            }catch (e: Exception) {
                _uiHandling.value = UiStateSealedClass.Error("Error: ${e.message}")
            }

        }
    }

    fun retryFetchingCategories() {
        _uiHandling.value = UiStateSealedClass.Loading
        fetchCategories()
    }

}