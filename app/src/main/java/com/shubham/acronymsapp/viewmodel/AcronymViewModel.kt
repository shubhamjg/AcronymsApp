package com.shubham.acronymsapp.viewmodel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.shubham.acronymsapp.R
import com.shubham.acronymsapp.repository.AcronymRepository
import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.Dispatchers.IO
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import java.io.EOFException

class AcronymViewModel(private val repository: AcronymRepository) : ViewModel() {

    val acronym = MutableLiveData("")
    val error = MutableLiveData(0)
    val loading = MutableLiveData(false)

    private var searchJob: Job? = null

    private val exceptionHandler = CoroutineExceptionHandler { _, throwable ->
        loading.postValue(false)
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
            loading.postValue(false)
            return
        }

        searchJob = viewModelScope.launch(IO + exceptionHandler) {
            delay(300)
            loading.postValue(true)
            val response = repository.getAcronyms(sF)
            loading.postValue(false)

            if (!response.isSuccessful) {
                error.postValue(R.string.network_failure)
                return@launch
            }

            val strs = response.body()?.flatMap { it.lfs }?.joinToString("\n") { it.lf } ?: ""

            error.postValue(if (strs.isEmpty()) R.string.no_results else R.string.no_error)
            acronym.postValue(strs)
        }
    }
}
