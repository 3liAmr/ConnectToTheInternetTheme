package com.example.connecttotheinternettheme.Data.network

import com.example.connecttotheinternettheme.Data.model.CategoryResponse
import retrofit2.http.GET

interface ApiService {
    @GET("categories.php")
    suspend fun getCategories(): CategoryResponse
}