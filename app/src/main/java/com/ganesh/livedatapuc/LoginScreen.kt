package com.ganesh.livedatapuc

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun LoginScreen(navController: NavController,viewModel: LoginViewModel){

    val username by viewModel.usename.observeAsState("")
    val password by viewModel.password.observeAsState("")
    val loginSuccess by viewModel.loginSuccess.observeAsState(false)
    val errorMessage by viewModel.errorMessage.observeAsState()




    LaunchedEffect(loginSuccess) {
        if (loginSuccess){
            navController.navigate(Screen.Success.route)
            viewModel.clearLoginState()
        }
    }

    Scaffold { paddingValues ->
        Box(modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues)){
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text(text = "Login", style = MaterialTheme.typography.headlineMedium)
                Spacer(modifier = Modifier.height(16.dp))
                OutlinedTextField(
                    value = username,
                    onValueChange = { viewModel.setUserName(it)},
                    label = {Text("User Name")},
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(
                    value = password,
                    onValueChange = { viewModel.setPasswordWord(it)},
                    label = {Text("Password")},
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(8.dp))
                Button(onClick = {viewModel.login()},
                    modifier = Modifier.fillMaxWidth()) {
                    Text("Login")
                }
                errorMessage?.let { msg->
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(msg, color = MaterialTheme.colorScheme.error)
                }
            }
        }
    }
}