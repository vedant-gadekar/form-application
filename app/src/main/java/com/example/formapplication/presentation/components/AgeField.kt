package com.example.formapplication.presentation.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.formapplication.util.Dimens
import com.example.formapplication.util.ErrorMessages
import com.example.formapplication.util.Labels
import com.example.formapplication.util.Limits

@Composable
fun AgeField(age: Int, onValueChange: (Int) -> Unit) {
    var showError by remember { mutableStateOf(false) }

    LabelText(label = Labels.AGE)

    TextField(
        value = if (age == Limits.MIN_AGE) Labels.EMPTY_STRING else age.toString(),
        onValueChange = { newValue ->
            val numericValue = newValue.toIntOrNull()
            if (newValue.isEmpty()) {
                showError = false
                onValueChange(Limits.MIN_AGE)
            } else if (numericValue != null && numericValue in Limits.MIN_AGE..Limits.MAX_AGE) {
                showError = false
                onValueChange(numericValue)
            } else {
                showError = true
            }
        },
        modifier = Modifier
            .fillMaxWidth()
            .padding(Dimens.SMALL_PADDING),
        placeholder = { Text(Labels.AGE_PLACEHOLDER) },
        isError = showError,
        keyboardOptions = KeyboardOptions.Default.copy(
            keyboardType = KeyboardType.Number
        ),
        singleLine = true
    )

    if (showError) {
        Text(
            text = ErrorMessages.ERROR_AGE,
            color = MaterialTheme.colorScheme.error,
            style = MaterialTheme.typography.bodySmall,
            modifier = Modifier.padding(start = Dimens.LARGE_PADDING, top = Dimens.SMALL_PADDING)
        )
    }
}
