package com.example.formapplication.presentation.components

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.formapplication.util.Dimens

@Composable
fun LabelText(label: String) {
    Text(
        text = label,
        modifier = Modifier.padding(Dimens.SMALL_PADDING),
        style = MaterialTheme.typography.titleMedium,
        color = MaterialTheme.colorScheme.primary
    )
}
