package com.example.fragments.models

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import pogo.Item

class DataViewModel : ViewModel() {
    private val _dataForBinding = MutableLiveData<DataForBinding>()
    val dataForBinding: LiveData<DataForBinding> = _dataForBinding

    init {
        _dataForBinding.value = DataForBinding()
    }

    fun updateDataForBinding(data: DataForBinding) {
        _dataForBinding.value = data
    }

    fun actualDataForBinding(): DataForBinding {
        return _dataForBinding.value ?: DataForBinding()
    }
}