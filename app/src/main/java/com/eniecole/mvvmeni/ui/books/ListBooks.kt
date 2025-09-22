package com.eniecole.mvvmeni.ui.books

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.eniecole.mvvmeni.vm.ListBooksVM
import androidx.compose.foundation.lazy.items


@Composable
fun ListBooks(modifier: Modifier = Modifier,
              listBooksVM: ListBooksVM = hiltViewModel()) {
    val books = listBooksVM.books.collectAsState()
    LazyColumn {
        items(books.value){
            Text(text = it.title)
        }
    }
}

