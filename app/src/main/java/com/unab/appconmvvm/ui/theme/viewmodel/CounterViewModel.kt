package com.unab.appconmvvm.ui.theme.viewmodel

import androidx.lifecycle.ViewModel
import com.unab.appconmvvm.ui.theme.data.repository.CounterRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class CounterViewModel : ViewModel() {
    private val repository = CounterRepository()

    private val _currentCount = MutableStateFlow(repository.getCurrentCount())
    val currentCount: StateFlow<Int> = _currentCount.asStateFlow()

    fun increment() {
        _currentCount.value = repository.increment()
    }

    fun decrement() {
        _currentCount.value = repository.decrement()
    }

    fun reset() {
        _currentCount.value = repository.reset()
    }
}