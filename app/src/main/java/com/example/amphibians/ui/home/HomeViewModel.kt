package com.example.amphibians.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.example.amphibians.data.Amphibian
import com.example.amphibians.data.AmphibiansRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import retrofit2.HttpException
import java.io.IOException

class HomeViewModel(
    private val amphibiansRepository: AmphibiansRepository
) : ViewModel() {
    var homeUiState by mutableStateOf(HomeUiState(isLoading = true))
        private set

    init {
        getAmphibians()
    }

    fun getAmphibians() {
        viewModelScope.launch {
            homeUiState = HomeUiState(isLoading = true)
            homeUiState = try {
                val amphibians = withContext(Dispatchers.IO) {
                    amphibiansRepository.getAmphibians()
                }
                HomeUiState(amphibianList = amphibians)
            } catch (exception: CancellationException) {
                throw exception
            } catch (exception: IOException) {
                HomeUiState(errorMessage = "Couldn't connect. Check your internet connection and try again.")
            } catch (exception: HttpException) {
                HomeUiState(errorMessage = "The server couldn't load the amphibians. Please try again.")
            } catch (exception: Exception) {
                HomeUiState(errorMessage = "Something went wrong. Please try again.")
            }
        }
    }
}

data class HomeUiState(
    val amphibianList: List<Amphibian> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)
