package com.elzimm.got2go.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

enum class SortDir {
    ASCENDING, DESCENDING
}

class SortDirViewModel : ViewModel() {
    private val _state = MutableStateFlow(SortDir.ASCENDING)
    val state: StateFlow<SortDir> = _state

    fun flip() {
        _state.value = when (_state.value) {
            SortDir.ASCENDING -> SortDir.DESCENDING
            SortDir.DESCENDING -> SortDir.ASCENDING
        }
    }

    fun toArrow(): Char {
        return when (_state.value) {
            SortDir.ASCENDING -> '^'
            SortDir.DESCENDING -> 'v'
        }
    }
}