package com.example.formapplication.presentation.components
import android.net.Uri
import android.util.Log
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.example.formapplication.presentation.viewModel.FormViewModel
import com.example.formapplication.util.DateFormats
import com.example.formapplication.util.Dimens
import com.example.formapplication.util.Labels
import com.example.formapplication.util.Limits
import com.example.formapplication.util.Routes
import java.time.format.DateTimeFormatter

@RequiresApi(Build.VERSION_CODES.O)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Form(navController: NavHostController, viewModel: FormViewModel = viewModel()) {

    LaunchedEffect(Unit) {
        viewModel.resetForm()
    }

    val scroll= rememberScrollState()

    val name by viewModel.name.collectAsState()
    val email by viewModel.email.collectAsState()
    val age by viewModel.age.collectAsState()
    val gender by viewModel.gender.collectAsState()
    val pickedDate by viewModel.dob.collectAsState()

    Column(modifier = Modifier
            .fillMaxSize()
            .padding(Dimens.LARGE_PADDING)
        .verticalScroll(scroll),
        verticalArrangement =Arrangement.Top
    ) {
        Spacer(modifier = Modifier.height(Dimens.SECTION_PADDING))

        Text(Labels.DETAILS,
            style = MaterialTheme.typography.displayLarge,
            fontSize =Dimens.TITLE_FONT_SIZE,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier
            .padding(Dimens.MEDIUM_PADDING)
            .fillMaxWidth()
            .height(Dimens.DIVIDER_HEIGHT)
            .background(Color.Black))

        NameField(name=name, changedName = { viewModel.updateName(it)})

        Spacer(modifier = Modifier.height(Dimens.FIELD_SPACING))

        EmailField(email) {viewModel.updateEmail(it) }

        Spacer(modifier = Modifier.height(Dimens.FIELD_SPACING))

        Row(modifier = Modifier.fillMaxWidth())
        {
            Column(modifier = Modifier
                .weight(Dimens.AGE_FIELD_WEIGHT)
                .padding(end = Dimens.SMALL_PADDING)) {

                AgeField(age) {viewModel.updateAge(it) }
            }

            Column (modifier = Modifier
                .weight(Dimens.GENDER_FIELD_WEIGHT)
                .padding(start = Dimens.SMALL_PADDING)){

                GenderDropdown(gender) { viewModel.updateGender(it) }
            }
        }

        Spacer(modifier = Modifier.height(Dimens.FIELD_SPACING))
        DatePicker(
            pickedDate =pickedDate
        ){viewModel.updateDob(it)}

        Spacer(modifier = Modifier.height(Dimens.FIELD_SPACING))

        val isFormValid = name.isNotBlank() && email.isNotBlank() && gender.isNotBlank() && age > Limits.MIN_AGE

        Spacer(modifier = Modifier.height(Dimens.FIELD_SPACING))
        Button(
            onClick = {
                val formattedDate = DateTimeFormatter.ofPattern(DateFormats.DATE_FORMAT).format(pickedDate)
                val encodedName = Uri.encode(name)
                val encodedEmail = Uri.encode(email)
                val encodedGender = Uri.encode(gender)
                val encodedDOB = Uri.encode(formattedDate)

                val route = Routes.RESULT_ROUTE_TEMPLATE.format(
                    encodedName,
                    encodedEmail,
                    age,
                    encodedGender,
                    encodedDOB
                )
                navController.navigate(route)
            },
            enabled = true,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = Dimens.MEDIUM_PADDING)
        ) {
            Text(Labels.SUBMIT)
        }
    }
}


