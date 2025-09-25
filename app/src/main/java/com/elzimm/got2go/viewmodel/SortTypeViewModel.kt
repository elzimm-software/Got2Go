package com.elzimm.got2go.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

enum class SortType {
    ALPHABETICAL, CHRONOLOGICAL, COUNT
}

class SortTypeViewModel : ViewModel() {
    private val _state = MutableStateFlow(SortType.ALPHABETICAL)
    val state: StateFlow<SortType> = _state

    fun flip() {
        _state.value = when (_state.value) {
            SortType.ALPHABETICAL -> SortType.CHRONOLOGICAL
            SortType.CHRONOLOGICAL -> SortType.COUNT
            SortType.COUNT -> SortType.ALPHABETICAL
        }
    }
}