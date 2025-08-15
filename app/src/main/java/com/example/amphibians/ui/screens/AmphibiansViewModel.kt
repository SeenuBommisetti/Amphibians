package com.example.amphibians.ui.screens

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import coil.network.HttpException
import com.example.amphibians.data.AmphibianDetailsRepository
import com.example.amphibians.network.Amphibian
import com.example.amphibians.ui.AmphibiansApplication
import kotlinx.coroutines.launch
import okio.IOException

sealed interface AmphibianUiState {
    data class Success(val details: List<Amphibian>) : AmphibianUiState
    object Loading : AmphibianUiState
    object Error : AmphibianUiState
}

class AmphibiansViewModel(private val amphibianDetailsRepository: AmphibianDetailsRepository) : ViewModel() {
    var amphibianUiState: AmphibianUiState by mutableStateOf(AmphibianUiState.Loading)
        private set

    init {
        getAmphibianDetails()
    }

    fun getAmphibianDetails() {
        viewModelScope.launch {
            amphibianUiState = AmphibianUiState.Loading
            amphibianUiState = try {
                AmphibianUiState.Success(details = amphibianDetailsRepository.getAmphibiansDetails())
            } catch (e: IOException) {
                AmphibianUiState.Error
            } catch (e: HttpException) {
                AmphibianUiState.Error
            }
        }
    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val application = (this[APPLICATION_KEY] as AmphibiansApplication)
                val amphibianDetailsRepository = application.container.amphibianDetailsRepository
                AmphibiansViewModel(amphibianDetailsRepository = amphibianDetailsRepository)
            }
        }
    }
}