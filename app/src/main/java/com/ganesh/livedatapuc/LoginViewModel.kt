package com.ganesh.livedatapuc

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class LoginViewModel : ViewModel() {

    private val _username = MutableLiveData("")
    val usename : LiveData<String> = _username

    private val _password = MutableLiveData("")
    val password : LiveData<String> = _password
    private val _loginSuccess = MutableLiveData(false)
    val loginSuccess : LiveData<Boolean> = _loginSuccess
    private val _errorMessage = MutableLiveData<String?>(null)
    val errorMessage : LiveData<String?> = _errorMessage

    fun setUserName(u: String){_username.value = u}
    fun setPasswordWord(p: String){ _password.value = p}

    fun login(){
        val p = _username.value
        val u = _username.value

        if(u.isBlank() || p.isBlank()){
            _errorMessage.value = "Username or password should not be blank"
            _loginSuccess.value = false
        return
        }

        if(u == "admin" && p =="admin"){
            _loginSuccess.value = true
            _errorMessage.value = null
        }else {
            _loginSuccess.value = false
            _errorMessage.value = "Invalid username or password"
        }


    }

    fun clearLoginState(){
        _loginSuccess.value = false
        _errorMessage.value = ""
    }
}