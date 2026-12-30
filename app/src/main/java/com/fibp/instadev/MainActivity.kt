package com.fibp.instadev

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.ui.Alignment
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.fibp.instadev.ui.theme.InstaDevTheme
import com.fibp.instadev.view.auth.login.LoginFoneNumber
import com.fibp.instadev.view.core.navigation.NavigationWrapper

// Preview function to display the Greeting composable in Android Studio's preview
class MainActivity : ComponentActivity() {
    /*private fun loginWithGoogle() {
        Toast.makeText(this, "Google login clicked", Toast.LENGTH_SHORT).show()
    }*/

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Enable edge-to-edge display for the activity
        enableEdgeToEdge()
        // Set the content of the activity using Jetpack Compose
        setContent {
            InstaDevTheme {
                LoginFoneNumber()
            }
        }
    }
}

@Composable
fun Greeting(
    name: String,
    onGoogleLoginClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    // State variables for username and password
    var username by rememberSaveable { mutableStateOf("") }
    var password by rememberSaveable { mutableStateOf("") }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Hello $name!",
            modifier = Modifier.fillMaxWidth(0.8f),
            textAlign = TextAlign.Center,
            color = Color.Red
        )

        OutlinedTextField(
            value = username,
            onValueChange = { username = it },
            label = { Text("Username") },
            modifier = Modifier.fillMaxWidth(0.8f)
        )
        // Password input field
        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text("Password") },
            modifier = Modifier.fillMaxWidth(0.8f)
        )

        Button(
            onClick = { },
            modifier = Modifier.fillMaxWidth(0.8f)
        ) {
            Text("Login")
        }

        // do button to navigate to forgot password screen
        Button(
            onClick = { },
            modifier = Modifier.fillMaxWidth(0.8f)
        ) {
            Text("Forgot Password")
        }

        // do button to log in with Google
        Button(
            onClick = onGoogleLoginClick,
            modifier = Modifier.fillMaxWidth(0.8f)
        ) {
            Text("Login with Google")
        }

        // do button to navigate to register screen
        Button(
            onClick = { },
            modifier = Modifier.fillMaxWidth(0.8f)
        ) {
            Text("Register")
        }
    }
}

// Preview function to display the Greeting composable in Android Studio's preview
/*@Preview(
    showBackground = true,
    showSystemUi = true,
    widthDp = 411,
    heightDp = 891
)*/
@Composable
fun GreetingPreview() {
    InstaDevTheme {
        Greeting(name = "Android", onGoogleLoginClick = {})
    }
}
