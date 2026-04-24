package com.example.connecttotheinternettheme.ui.theme.Screen

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Snackbar
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.example.connecttotheinternettheme.Data.ViewModel.CategoryViewModel
import com.example.connecttotheinternettheme.Data.ViewModel.UiStateSealedClass

@Composable
fun HomeScreen(
    categoryViewModel: CategoryViewModel = viewModel() )
{ val response by categoryViewModel.uiHAndling.collectAsState()
    Scaffold(
        topBar = { TopAppBarWidget() },
        content = { paddingValues ->
            when (response) {
                is UiStateSealedClass.Loading -> {
                    Box( modifier = Modifier.fillMaxSize().padding(paddingValues),
                        contentAlignment = Alignment.Center
                    ) { CircularProgressIndicator()
                    }
                }
                is UiStateSealedClass.Error -> {
                    Box( modifier = Modifier.fillMaxSize().padding(paddingValues),
                        contentAlignment = Alignment.BottomCenter
                    ) {
                        Snackbar( action = { TextButton(onClick = {
                            categoryViewModel.retryFetchingCategories()
                        }) {
                            Text("Retry") }
                        }
                        ) { Text("Failed to load data.") }
                    }
                }
                is UiStateSealedClass.Success -> {
                    val categories = (response as UiStateSealedClass.Success).categories
                    LazyColumn(
                        modifier = Modifier.padding(paddingValues)

                    ) { items(categories) { item ->
                        Text(text = item.name)
                        Text(text = item.description)
                        AsyncImage(
                            model = item.imageUrl,
                            contentDescription = null,
                            Modifier.size(90.dp)
                        )

                    } }
                }
            }
        }
    )
}