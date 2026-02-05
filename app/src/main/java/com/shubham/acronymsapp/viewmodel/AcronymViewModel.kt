package com.shubham.acronymsapp.viewmodel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.shubham.acronymsapp.R
import com.shubham.acronymsapp.repository.AcronymRepository
import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch
import java.io.EOFException

class AcronymViewModel(private val repository: AcronymRepository) : ViewModel() {
    val acronym = MutableLiveData("")
    val error = MutableLiveData(0)
    val isLoading = MutableLiveData(false)
    private var searchJob: Job? = null

    private val exceptionHandler = CoroutineExceptionHandler { _, t ->
        isLoading.postValue(false)
        acronym.postValue("")
        error.postValue(if (t is EOFException) R.string.no_results else R.string.network_failure)
    }

    fun getAcronyms(sF: String) {
        searchJob?.cancel()
        if (sF.length < 2) {
            acronym.value = ""
            error.value = if (sF.isEmpty()) 0 else R.string.type_more
            isLoading.value = false
            return
        }
        isLoading.value = true
        searchJob = viewModelScope.launch(Dispatchers.IO + exceptionHandler) {
            val response = repository.getAcronyms(sF)
            if (response.isSuccessful) {
                val strs = response.body()?.flatMap { it.lfs }?.joinToString("\n") { it.lf ?: "" } ?: ""
                acronym.postValue(strs)
                error.postValue(if (strs.isEmpty()) R.string.no_results else 0)
            } else {
                acronym.postValue("")
                error.postValue(R.string.network_failure)
            }
            isLoading.postValue(false)
        }
    }
}
