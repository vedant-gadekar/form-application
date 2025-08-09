package com.example.formapplication.presentation.viewModel

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.lifecycle.ViewModel
import com.example.formapplication.util.Labels
import com.example.formapplication.util.Limits
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import java.time.LocalDate

@RequiresApi(Build.VERSION_CODES.O)
class FormViewModel : ViewModel() {

    private val _name = MutableStateFlow(Labels.EMPTY_STRING)
    val name: StateFlow<String> = _name

    private val _email = MutableStateFlow(Labels.EMPTY_STRING)
    val email: StateFlow<String> = _email

    private val _age = MutableStateFlow(Limits.MIN_AGE)
    val age: StateFlow<Int> = _age

    private val _gender = MutableStateFlow(Labels.EMPTY_STRING)
    val gender: StateFlow<String> = _gender

    private val _dob = MutableStateFlow(LocalDate.now())
    val dob: StateFlow<LocalDate> = _dob

    fun updateName(value: String) {
        _name.value = value
    }

    fun updateEmail(value: String) {
        _email.value = value
    }

    fun updateAge(value: Int) {
        _age.value = value
    }

    fun updateGender(value: String) {
        _gender.value = value
    }

    fun updateDob(value: LocalDate) {
        _dob.value = value
    }
    fun resetForm() {
        _name.value = Labels.EMPTY_STRING
        _email.value = Labels.EMPTY_STRING
        _age.value = Limits.MIN_AGE
        _gender.value = Labels.EMPTY_STRING
        _dob.value = LocalDate.now()
    }

}