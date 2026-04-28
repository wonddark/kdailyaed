package com.axhura.kdailyaed.screens.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.axhura.kdailyaed.data.externalRepository
import io.github.jan.supabase.auth.exception.AuthErrorCode
import io.github.jan.supabase.auth.exception.AuthRestException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class AuthState(
    val email: String = "",
    val pass: String = "",
    val isLoading: Boolean = false,
    val isWrongCredentials: Boolean = false,
    val registerEmail: String = "",
    val registerPass: String = "",
    val registerConfirmPass: String = "",
    val passDiffer: Boolean = false,
    val isCreatingAccount: Boolean = false,
    val registerSuccess: Boolean? = null,
    val registerFailed: Boolean = false,
    val accountExists: Boolean = false,
)

class AuthVM : ViewModel() {
    private val _uiState =
        MutableStateFlow(
            value = AuthState(),
        )

    val uiState: StateFlow<AuthState> = _uiState.asStateFlow()

    fun updateEmail(value: String) {
        _uiState.update { it.copy(email = value) }
    }

    fun updatePass(value: String) {
        _uiState.update { it.copy(pass = value) }
    }

    fun login() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, isWrongCredentials = false) }
            try {
                externalRepository.loginWithEmail(email = uiState.value.email, pass = uiState.value.pass)
            } catch (e: Exception) {
                println(e.message)
                _uiState.update {
                    it.copy(isWrongCredentials = true)
                }
            } finally {
                _uiState.update {
                    it.copy(isLoading = false)
                }
            }
        }
    }

    fun updateRegisterEmail(value: String) {
        _uiState.update { it.copy(registerEmail = value) }
    }

    fun updateRegisterPass(value: String) {
        _uiState.update { it.copy(registerPass = value) }
    }

    fun updateRegisterConfirmPass(value: String) {
        _uiState.update {
            it.copy(
                registerConfirmPass = value,
                passDiffer = it.registerPass != value,
            )
        }
    }

    fun register() {
        viewModelScope.launch {
            if (!uiState.value.passDiffer) {
                _uiState.update { it.copy(isCreatingAccount = true, registerFailed = false) }
                try {
                    val result =
                        externalRepository.register(
                            email = uiState.value.registerEmail,
                            pass = uiState.value.registerPass,
                        )

                    if (result !== null) {
                        _uiState.update { it.copy(registerSuccess = true) }
                    }
                } catch (e: AuthRestException) {
                    println(e)
                    _uiState.update {
                        it.copy(
                            registerFailed = true,
                            accountExists = e.errorCode == AuthErrorCode.UserAlreadyExists,
                        )
                    }
                } finally {
                    _uiState.update { it.copy(isCreatingAccount = false) }
                }
            }
        }
    }
}
