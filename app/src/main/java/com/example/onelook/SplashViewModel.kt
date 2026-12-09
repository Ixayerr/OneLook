package com.example.onelook

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class SplashViewModel(application: Application) : AndroidViewModel(application) {

    private val userStorage = UserStorage(application)

    // null - поки триває відлік, потім екран, на який треба перейти
    private val _destination = MutableStateFlow<SplashDestination?>(null)
    val destination: StateFlow<SplashDestination?> = _destination.asStateFlow()

    init {
        viewModelScope.launch {
            delay(SPLASH_DELAY)
            _destination.value = when {
                !userStorage.isOnboardingSeen() -> SplashDestination.ONBOARDING
                userStorage.isLoggedIn() -> SplashDestination.MAIN
                else -> SplashDestination.SIGN_IN
            }
        }
    }

    companion object {
        private const val SPLASH_DELAY = 1000L
    }
}
