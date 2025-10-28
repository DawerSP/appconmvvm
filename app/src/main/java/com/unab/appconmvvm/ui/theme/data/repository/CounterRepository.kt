package com.unab.appconmvvm.ui.theme.data.repository

class CounterRepository {
    private var count = 0

    fun getCurrentCount(): Int = count

    fun increment(): Int {
        count++
        return count
    }

    fun decrement(): Int {
        count--
        return count
    }

    fun reset(): Int {
        count = 0
        return count
    }
}