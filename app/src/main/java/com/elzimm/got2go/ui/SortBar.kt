package com.elzimm.got2go.ui

import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import com.elzimm.got2go.viewmodel.SortDirViewModel
import com.elzimm.got2go.viewmodel.SortTypeViewModel

@Composable
fun SortBar(
    sortDirViewModel: SortDirViewModel = viewModel(),
    sortTypeViewModel: SortTypeViewModel = viewModel()
) {
    val sortDir by sortDirViewModel.state.collectAsState()
    val sortType by sortTypeViewModel.state.collectAsState()

    Button(onClick = { sortDirViewModel.flip() }) {
        Text(sortDir.name)
    }
    Button(onClick = { sortTypeViewModel.flip() }) {
        Text(sortType.name)
    }
}