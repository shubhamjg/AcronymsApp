package com.shubham.acronymsapp.viewmodel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.shubham.acronymsapp.R
import com.shubham.acronymsapp.repository.AcronymRepository
import kotlinx.coroutines.*
import kotlinx.coroutines.Dispatchers.IO
import java.io.EOFException

class AcronymViewModel(private val repository: AcronymRepository) : ViewModel() {

    val acronym = MutableLiveData("")
    val error = MutableLiveData(0)
    val isLoading = MutableLiveData(false)

    private var searchJob: Job? = null

    private val exceptionHandler = CoroutineExceptionHandler { _, throwable ->
        isLoading.postValue(false)
        if (throwable is EOFException) {
            error.postValue(R.string.no_results)
        } else {
            acronym.postValue("")
            error.postValue(R.string.network_failure)
        }
    }

    fun getAcronyms(sF: String) {
        searchJob?.cancel()
        if (sF.length < 2) {
            acronym.postValue("")
            error.postValue(if (sF.isEmpty()) 0 else R.string.type_more)
            isLoading.postValue(false)
            return
        }

        searchJob = viewModelScope.launch(IO + exceptionHandler) {
            isLoading.postValue(true)
            try {
                val response = repository.getAcronyms(sF)

                if (!response.isSuccessful) {
                    error.postValue(R.string.network_failure)
                    return@launch
                }

                val body = response.body()
                val strs = body?.flatMap { it.lfs }?.joinToString("\n") { it.lf ?: "" } ?: ""

                if (strs == "") {
                    error.postValue(R.string.no_results)
                } else {
                    error.postValue(R.string.no_error)
                }

                acronym.postValue(strs)
            } finally {
                if (searchJob == coroutineContext[Job]) {
                    isLoading.postValue(false)
                }
            }
        }
    }
}