package com.fibp.instadev.view.auth.login

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CornerSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.fibp.instadev.R
import com.fibp.instadev.view.core.components.InstaButton
import com.fibp.instadev.view.core.components.InstaText
import org.w3c.dom.Text

// Preview function to display the Greeting composable in Android Studio's preview
@Preview(
    showBackground = true,
    showSystemUi = true,
    widthDp = 411,
    heightDp = 891
)
@Composable
fun LoginFoneNumber(modifier: Modifier = Modifier) {

    var numberFone by rememberSaveable { mutableStateOf("") }

    Column(modifier = Modifier
        .fillMaxSize()
        .padding(horizontal = 24.dp),
    ) {
        Spacer(Modifier.size(35.dp))
        Icon(painter = painterResource(R.drawable.ic_loop),
            contentDescription = "back button",
            modifier = Modifier
                .width(45.dp)
                .padding(12.dp),
            tint = Color.Black,
        )
        Spacer(Modifier.size(10.dp))
        InstaText(text = stringResource(R.string.fone_screen_title), style = MaterialTheme.typography.titleLarge, color = Color.Black)
        InstaText(text = stringResource(R.string.fone_screen_subtitle))
        Spacer(Modifier.size(15.dp))
        OutlinedTextField(
            modifier = modifier.fillMaxWidth(),
            label = { InstaText(text = stringResource(R.string.fone_screen_textfield_label)) },
            onValueChange = { numberFone = it},
            value = numberFone,
            shape = RoundedCornerShape(30),
            colors = OutlinedTextFieldDefaults.colors(MaterialTheme.colorScheme.onPrimary),
            )
        Spacer(Modifier.size(15.dp))
        InstaText(text = stringResource(R.string.fone_screen_label_warning))
        Spacer(Modifier.size(15.dp))

        InstaButton(
            modifier = Modifier.fillMaxWidth(),
            onClick = {},
            text = stringResource(R.string.fone_screen_button_next),
            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
        )
        Spacer(Modifier.size(10.dp))
        OutlinedButton(
            modifier = Modifier.fillMaxWidth(),
            onClick = {}
        ) {
            InstaText(text = stringResource(R.string.fone_screen_outlinebutton_register_with_email))
        }
        Spacer(Modifier.size(350.dp))

        TextButton(
            onClick = {},
            modifier = Modifier.fillMaxWidth()
        ) {
            InstaText(text = stringResource(R.string.fone_screen_textbutton_search_my_account))
        }
    }
}