package dev.ykzza.pincodeinput.pincode

import androidx.compose.runtime.Immutable
import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class PinCodeViewModel @Inject constructor() : ViewModel() {

    private val _state = MutableStateFlow(PinCodeState.DEFAULT)
    val state = _state.asStateFlow()

    fun onValueChange(newValue: String) {
        if (newValue.length <= 5) {
            _state.update {
                it.copy(
                    inputCode = newValue
                )
            }
        }
    }
}

@Immutable
data class PinCodeState(
    val inputCode: String,
) {

    companion object {

        val DEFAULT = PinCodeState("")
    }
}