package com.example.formapplication.presentation.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.formapplication.util.Dimens
import com.example.formapplication.util.Labels

@Composable
fun NameField(name: String ,changedName: (String) -> Unit){
    LabelText(label = Labels.NAME)

    TextField(
        modifier = Modifier
            .padding(Dimens.SMALL_PADDING)
            .fillMaxWidth(),
        singleLine = true,
        value = name,
        onValueChange = changedName,
        placeholder = { Text(Labels.NAME_PLACEHOLDER) }
    )
}