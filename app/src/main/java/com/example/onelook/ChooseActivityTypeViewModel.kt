package com.example.onelook

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class ChooseActivityTypeViewModel : ViewModel() {

    private val repository = ActivityRepository()

    private val _types = MutableStateFlow<List<ActivityType>>(emptyList())
    val types: StateFlow<List<ActivityType>> = _types.asStateFlow()

    // null - жодна категорія не вибрана
    private val _selectedTypeId = MutableStateFlow<Int?>(null)
    val selectedTypeId: StateFlow<Int?> = _selectedTypeId.asStateFlow()

    init {
        _types.value = repository.getActivityTypes()
    }

    fun selectType(id: Int) {
        _selectedTypeId.value = id
    }
}
