package com.example.connecttotheinternettheme.Data.ViewModel

import android.os.Message
import com.example.connecttotheinternettheme.Data.model.Category

sealed class UiStateSealedClass {
    object Loading : UiStateSealedClass()
    data class Success(val categories : List<Category>): UiStateSealedClass()
    data class  Error (val message: String) : UiStateSealedClass()

}