package com.example.mypeepoapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mypeepoapp.model.PeepoFlavor
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class PeepoUiState(
    val selectedFlavor: PeepoFlavor = PeepoFlavor.ALL_FLAVORS[0],
    val totalPeeled: Int = 0,
    val flavorPeeledCounts: Map<String, Int> = emptyMap(),
    val isPeeling: Boolean = false,
    val isLidPeeled: Boolean = false,
    val feedbackMessage: String = "กดแกะฝาปีโป้เพื่อทาน!",
    val peelTrigger: Int = 0
)

class PeepoViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(PeepoUiState())
    val uiState: StateFlow<PeepoUiState> = _uiState.asStateFlow()

    fun selectFlavor(flavor: PeepoFlavor) {
        if (_uiState.value.isPeeling) return
        _uiState.value = _uiState.value.copy(
            selectedFlavor = flavor,
            isLidPeeled = false,
            feedbackMessage = "เลือก ${flavor.nameTh} (${flavor.emoji})"
        )
    }

    fun randomizeFlavor() {
        if (_uiState.value.isPeeling) return
        val nextFlavor = PeepoFlavor.ALL_FLAVORS.random()
        _uiState.value = _uiState.value.copy(
            selectedFlavor = nextFlavor,
            isLidPeeled = false,
            feedbackMessage = "สุ่มได้ ${nextFlavor.nameTh}! ${nextFlavor.emoji}"
        )
    }

    fun peelPeepo() {
        if (_uiState.value.isPeeling) return

        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(
                isPeeling = true,
                feedbackMessage = "กำลังแกะฝา... ด๊วบ!"
            )

            delay(300)

            val currentFlavor = _uiState.value.selectedFlavor
            val currentCounts = _uiState.value.flavorPeeledCounts.toMutableMap()
            val newFlavorCount = (currentCounts[currentFlavor.id] ?: 0) + 1
            currentCounts[currentFlavor.id] = newFlavorCount

            val newTotal = _uiState.value.totalPeeled + 1
            val newPeelTrigger = _uiState.value.peelTrigger + 1

            val funnyMessages = listOf(
                "แกะฝาสำเร็จ! หอมฟุ้งลอยมาเลย 😋",
                "อร่อยคำโต ด๊วบเข้าให้! ✨",
                "ปีโป้ ${currentFlavor.nameTh} ฟินสุดๆ 🎉",
                "สวบปีโป้เข้าปาก ชุ่มฉ่ำหวานเจี๊ยบ 💖",
                "แกะง่าย ลอกฝาสวยสมบูรณ์แบบ! 🌟"
            )

            _uiState.value = _uiState.value.copy(
                isPeeling = false,
                isLidPeeled = true,
                totalPeeled = newTotal,
                flavorPeeledCounts = currentCounts,
                feedbackMessage = funnyMessages.random(),
                peelTrigger = newPeelTrigger
            )
        }
    }

    fun resetStats() {
        _uiState.value = PeepoUiState()
    }

    fun getFavoriteFlavor(): PeepoFlavor? {
        val counts = _uiState.value.flavorPeeledCounts
        if (counts.isEmpty()) return null
        val topFlavorId = counts.maxByOrNull { it.value }?.key ?: return null
        return PeepoFlavor.ALL_FLAVORS.find { it.id == topFlavorId }
    }
}
