package com.thoughtworks.moments.viewmodels

sealed interface MainScreenState<out T> {
    data object Loading : MainScreenState<Nothing>
    data class Error(val message : String) : MainScreenState<Nothing>
    data class Success<out T>(val data: T) : MainScreenState<T>
}