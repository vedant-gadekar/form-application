package com.example.formapplication.presentation.components

import android.os.Build
import android.widget.Toast
import androidx.annotation.RequiresApi
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.formapplication.util.ContentDescription
import com.example.formapplication.util.DateFormats
import com.example.formapplication.util.Dimens
import com.example.formapplication.util.Labels
import com.example.formapplication.util.ToastMessages
import com.vanpra.composematerialdialogs.MaterialDialog
import com.vanpra.composematerialdialogs.datetime.date.datepicker
import com.vanpra.composematerialdialogs.rememberMaterialDialogState
import java.time.LocalDate
import java.time.format.DateTimeFormatter

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun DatePicker(
    pickedDate: LocalDate,
    onDatePicked: (LocalDate) -> Unit){

    val formattedDate by remember(pickedDate) {
        derivedStateOf {
            DateTimeFormatter.ofPattern(DateFormats.DATE_FORMAT).format(pickedDate)
        }
    }

    val dateDialogState = rememberMaterialDialogState()

    LabelText(label = Labels.DOB)

    TextField(
        modifier = Modifier
            .padding(Dimens.SMALL_PADDING)
            .fillMaxWidth()
            .clickable{dateDialogState.show()},
        singleLine = true,
        value = formattedDate,
        onValueChange = {},
        readOnly = true,
        enabled = false,
        trailingIcon = {
            Icon(
                imageVector = Icons.Default.DateRange,
                contentDescription = ContentDescription.DATE_PICKER_ICON
            )
        }
    )

    val context = LocalContext.current

    MaterialDialog(
        dialogState = dateDialogState,
        buttons = {
            positiveButton(Labels.OK)
            negativeButton(Labels.CANCEL)
        }
    ) {
        datepicker(
            initialDate = LocalDate.now(),
            allowedDateValidator = {date->
                date<=LocalDate.now()
            }
        ) { selectedDate->
            onDatePicked(selectedDate)

            val formatted = DateTimeFormatter.ofPattern(DateFormats.DATE_FORMAT).format(selectedDate)
            Toast.makeText(context, ToastMessages.DATE_PICKER_TOAST + formatted, Toast.LENGTH_SHORT).show()

        }
    }
}