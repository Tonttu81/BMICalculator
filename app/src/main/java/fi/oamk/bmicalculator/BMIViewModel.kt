package fi.oamk.bmicalculator

import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.getValue

import androidx.compose.runtime.*
import androidx.lifecycle.ViewModel
import java.text.DecimalFormat

class BMIViewModel: ViewModel() {
    var heightInput: String by mutableStateOf("")
    var weightInput: String by mutableStateOf("")

    private val height: Float
        get() {
            return heightInput.toFloatOrNull() ?: 0.0f
        }

    private val weight: Int
        get() {
            return weightInput.toIntOrNull() ?: 0
        }

    private val bmi: Number
        get() {
            return if (weight > 0 && height > 0) weight / (height * height) else 0.0
        }

    private val formatter = DecimalFormat("0.00")

    val result: String
        get() {
            return formatter.format(bmi)
        }

    fun onHeightValueChange(value: String) {
        heightInput = value.replace(',', '.')
    }

    fun onWeightValueChange(value: String) {
        weightInput = value.replace(',', '.')
    }
}