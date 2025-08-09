package com.example.formapplication.presentation.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.text.input.KeyboardType
import com.example.formapplication.util.Dimens
import com.example.formapplication.util.ErrorMessages
import com.example.formapplication.util.Labels
import androidx.compose.material3.Text as MaterialText

@Composable
fun EmailField(email: String, onValueChange: (String) -> Unit) {
    var showError by remember { mutableStateOf(false) }

    val isValidEmail: (String) -> Boolean = { input ->
        android.util.Patterns.EMAIL_ADDRESS.matcher(input).matches()
    }

    LabelText(label = Labels.EMAIL)

    TextField(
        value = email,
        onValueChange = {
            onValueChange(it)
            showError = it.isNotEmpty() && !isValidEmail(it)
        },
        placeholder = { Text(Labels.EMAIL_PLACEHOLDER) },
        isError = showError,
        keyboardOptions = KeyboardOptions.Default.copy(keyboardType = KeyboardType.Email),
        modifier = Modifier
            .padding(Dimens.SMALL_PADDING)
            .fillMaxWidth(),
        colors = TextFieldDefaults.colors()
    )

    if (showError) {
        MaterialText(
            text = ErrorMessages.ERROR_EMAIL,
            color = MaterialTheme.colorScheme.error,
            style = MaterialTheme.typography.bodySmall,
            modifier = Modifier.padding(start = Dimens.LARGE_PADDING, top = Dimens.SMALL_PADDING)
        )
    }
}
