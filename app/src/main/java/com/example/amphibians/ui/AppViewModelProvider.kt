package com.example.amphibians.ui

import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory

import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.amphibians.AmphibiansApplication

import com.example.amphibians.ui.home.HomeViewModel

object AppViewModelProvider {
    val Factory = viewModelFactory {

        initializer {
            HomeViewModel(
                amphibiansApplication().container.amphibiansRepository
            )
        }
    }
}

fun CreationExtras.amphibiansApplication(): AmphibiansApplication =
    (this[AndroidViewModelFactory.APPLICATION_KEY] as AmphibiansApplication)
