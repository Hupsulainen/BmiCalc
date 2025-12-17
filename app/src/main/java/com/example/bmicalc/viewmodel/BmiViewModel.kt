package com.example.bmicalc.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import kotlin.math.roundToInt

class BmiViewModel : ViewModel() {

    var height = mutableStateOf("")
    var weight = mutableStateOf("")

    val bmi: String
        get() {
            val h = height.value.toDoubleOrNull()
            val w = weight.value.toDoubleOrNull()

            if (h == null || w == null || h <= 0) return ""

            val bmiValue = w / (h * h)
            return ((bmiValue * 10).roundToInt() / 10.0).toString()
        }
}