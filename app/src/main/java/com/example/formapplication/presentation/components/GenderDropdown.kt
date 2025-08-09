package com.example.formapplication.presentation.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Label
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MenuAnchorType
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.formapplication.util.Dimens
import com.example.formapplication.util.Labels

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GenderDropdown(gender: String, onGenderSelected: (String) -> Unit){

    val genderOptions = listOf(Labels.MALE, Labels.FEMALE, Labels.OTHER)
    var expandFlag by remember { mutableStateOf(false) }

    LabelText(label = Labels.GENDER)
    ExposedDropdownMenuBox(
        expanded = expandFlag,
        onExpandedChange = { expandFlag = !expandFlag }
    ) {
        TextField(
            value = gender,
            onValueChange = {},
            readOnly = true,
            placeholder = { Text(Labels.GENDER_PLACEHOLDER) },
            trailingIcon = {
                ExposedDropdownMenuDefaults.TrailingIcon(expanded = expandFlag)
            },
            colors = ExposedDropdownMenuDefaults.textFieldColors(),
            modifier = Modifier
                .menuAnchor(MenuAnchorType.PrimaryEditable, true)
                .fillMaxWidth()
                .padding(Dimens.SMALL_PADDING),
        )

        ExposedDropdownMenu(
            expanded = expandFlag,
            onDismissRequest = { expandFlag = false }
        ) {
            genderOptions.forEach { thisGender ->
                DropdownMenuItem(
                    text = { Text(thisGender) },
                    onClick = {
                        onGenderSelected(thisGender)
                        expandFlag = false
                    }
                )
            }
        }
    }
}