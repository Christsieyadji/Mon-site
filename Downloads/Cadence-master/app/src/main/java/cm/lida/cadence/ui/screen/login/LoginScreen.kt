// kotlin
package cm.lida.cadence.ui.screen.login

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cm.lida.cadence.R
import cm.lida.cadence.ui.components.Button
import cm.lida.cadence.ui.components.Divider

@Preview
@Composable
fun Login(modifier: Modifier = Modifier) {
    var email by remember { mutableStateOf("") }
    var emailError by remember { mutableStateOf(false) }
    var password by remember { mutableStateOf("") }
    var passwordError by remember { mutableStateOf(false) }

    Box(modifier = Modifier
        .fillMaxSize()
        .background(Color(0xFFECEDEF))) {
        Column(
            modifier
                .padding(dimensionResource(R.dimen.padding_normal))
                .clip(RoundedCornerShape(dimensionResource(R.dimen.size_large_radius)))
                .background(Color.White)
                .padding(dimensionResource(R.dimen.padding_normal))
                .align(Alignment.Center)
        ) {
            Icon(
                painter = painterResource(R.drawable.logo),
                contentDescription = "person icon",
                modifier = Modifier
                    .size(size = dimensionResource(R.dimen.image_size_large))
                    .align(Alignment.CenterHorizontally),
                tint = Color.Unspecified
            )
            Text(
                text = stringResource(R.string.app_name),
                fontSize = dimensionResource(R.dimen.app_name_size).value.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )

            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text("Email") },
                isError = emailError,
                supportingText = {
                    if (emailError) {
                        Text(
                            text = "Veuillez entrer l'email",
                            color = MaterialTheme.colorScheme.error
                        )
                    }
                },
                singleLine = true
            )

            OutlinedTextField(
                value = password,
                onValueChange = { password = it },
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Password") },
                isError = passwordError,
                supportingText = {
                    if (passwordError) {
                        Text(
                            text = "Veuillez entrer le mot de passe",
                            color = MaterialTheme.colorScheme.error
                        )
                    }
                },
                visualTransformation = PasswordVisualTransformation(),
                singleLine = true
            )

            TextButton(
                onClick = {},
                modifier = Modifier.align(Alignment.End)
            ) {
                Text(
                    text = "Forgot password?",
                    color = Color(0xFF3F51B5)
                )
            }
            Button(
                modifier = Modifier.fillMaxWidth(),
                text = "Login",
                onClick = {
                    passwordError = password.isBlank()
                    emailError = email.isBlank()
                },
                backgroundColor = Color(0xFF3F51B5)
            )
        }

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center,
            modifier = modifier
                .fillMaxWidth()
                .padding(dimensionResource(R.dimen.padding_normal)).align(Alignment.BottomCenter).padding(bottom = 50.dp)
        ) {
            Divider(
                color = Color.Gray,
                thickness = 1.dp,
                modifier = modifier.width(100.dp)
            )
            Spacer(
                modifier = modifier.width(5.dp)
            )
            Text(
                text = "Or",
                fontSize = 15.sp,
                color = Color.Gray,
                fontWeight = FontWeight.Light
            )
            Spacer(
                modifier = modifier.width(5.dp)
            )
            Divider(
                color = Color.Gray,
                thickness = 1.dp,
                modifier = modifier.width(100.dp)
            )
        }
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center,
            modifier = modifier
                .fillMaxWidth()
                .padding(dimensionResource(R.dimen.padding_normal)).align(Alignment.BottomCenter).padding(bottom = 10.dp)
        ) {
            Text(
                text = "Don't have Account ?",
                fontSize = 13.sp,
                fontWeight = FontWeight.W400,
            )
            TextButton(
                onClick = {}
            ) {
                Text(
                    text = "Sign Up",
                    color = Color.Red
                )
            }
        }
    }
}

@Preview
@Composable
fun LoginPreview() {
    Surface(modifier = Modifier.fillMaxSize()) {
        Login()
    }
}
