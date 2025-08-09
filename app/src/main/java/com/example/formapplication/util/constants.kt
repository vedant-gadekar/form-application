package com.example.formapplication.util

import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

object Labels{
    const val NAME = "Name"
    const val EMAIL = "Email"
    const val AGE = "Age"
    const val GENDER = "Gender"
    const val DOB = "Date of Birth"

    const val MALE = "Male"
    const val FEMALE = "Female"
    const val OTHER = "Other"

    const val OK = "OK"
    const val CANCEL = "cancel"

    const val SUBMIT = "Submit"
    const val SUBMISSION_SCREEN = "Submission Screen"

    const val DETAILS="Enter your details"
    const val NAME_PLACEHOLDER = "Enter your full name"
    const val EMAIL_PLACEHOLDER = "Enter your email"
    const val GENDER_PLACEHOLDER = "Select your gender"
    const val AGE_PLACEHOLDER = "Enter your age"

    const val EMPTY_STRING=""
}

object ErrorMessages{
    const val ERROR_AGE = "Please enter a valid age"
    const val ERROR_EMAIL = "Invalid email format"
}
object DateFormats {
    const val DATE_FORMAT = "dd/MM/yyyy"

}
object ToastMessages{
    const val DATE_PICKER_TOAST = "Picked: "
}
object Limits{
    const val MAX_AGE = 100
    const val MIN_AGE = 0
}
object ContentDescription{
    const val DATE_PICKER_ICON = "Calendar Icon"
    const val BACK_ICON = "Back"
}

object Routes{
    const val FORM_SCREEN = "form"
    const val ROUTE_RESULT = "submissionPage/{name}/{email}/{age}/{gender}/{dob}"
    const val RESULT_ROUTE_TEMPLATE = "submissionPage/%s/%s/%d/%s/%s"
}

object Args{
    const val NAME = "name"
    const val EMAIL = "email"
    const val AGE = "age"
    const val GENDER = "gender"
    const val DOB = "dob"
}
object Dimens {
    val SMALL_PADDING = 4.dp
    val MEDIUM_PADDING = 8.dp
    val LARGE_PADDING = 16.dp

    val SECTION_PADDING=40.dp
    val FIELD_SPACING=10.dp
    val DIVIDER_HEIGHT = 1.dp

    val TITLE_FONT_SIZE = 30.sp

    const val AGE_FIELD_WEIGHT = 0.40f
    const val GENDER_FIELD_WEIGHT = 0.60f

}







