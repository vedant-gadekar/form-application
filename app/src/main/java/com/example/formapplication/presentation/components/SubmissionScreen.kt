package com.example.formapplication.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import com.example.formapplication.util.ContentDescription
import com.example.formapplication.util.Dimens
import com.example.formapplication.util.Labels

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ResultScreen(
    navController: NavHostController,
    name: String,
    email: String,
    age: Int,
    gender: String,
    dob: String
) {
    Scaffold (
        topBar = {
            TopAppBar(
                title = {
                    Text(Labels.SUBMISSION_SCREEN,
                        fontSize =Dimens.TITLE_FONT_SIZE,
                        fontWeight = FontWeight.Bold
                    )},
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(imageVector = Icons.AutoMirrored.Filled.ArrowBack, contentDescription = ContentDescription.BACK_ICON)
                    }
                }
            )
        }
    ){paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(Dimens.LARGE_PADDING),
            verticalArrangement = Arrangement.Top
        ) {
            Spacer(modifier = Modifier
                .fillMaxWidth()
                .height(Dimens.DIVIDER_HEIGHT)
                .background(Color.Black))

            Spacer(modifier = Modifier.height(Dimens.FIELD_SPACING))

            DetailItem(label = Labels.NAME, value = name)
            DetailItem(label = Labels.EMAIL, value = email)
            DetailItem(label = Labels.AGE, value = age.toString())
            DetailItem(label = Labels.GENDER, value = gender)
            DetailItem(label = Labels.DOB, value = dob)
        }
    }
}

@Composable
fun DetailItem(label: String, value: String) {
    Column(modifier = Modifier.padding(Dimens.MEDIUM_PADDING)) {
        Text(
            text = label,
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.primary
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyLarge
        )
    }
}
