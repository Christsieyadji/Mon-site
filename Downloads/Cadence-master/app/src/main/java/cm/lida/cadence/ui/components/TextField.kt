package cm.lida.cadence.ui.components

import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import cm.lida.cadence.R

@Composable
fun TextField(
    modifier: Modifier,
    textFieldValue: String,
    placeholder: String,
    isEnable: Boolean = true,
    onValueChange: (String) -> Unit
) {
    OutlinedTextField(
        label = {
            Text(placeholder)
        },
        value = textFieldValue,
        onValueChange = { it -> onValueChange(it) },
        modifier = modifier
            .widthIn(max = 56.dp),
        shape = RoundedCornerShape(size = dimensionResource(R.dimen.size_normal_radius)),
        enabled = isEnable
    )
}

@Composable
fun TextFieldSearch(
    modifier: Modifier,
    textFieldValue: String,
    placeholder: String,
    isEnable: Boolean = true,
    onValueChange: (String) -> Unit
) {
    OutlinedTextField(
        label = {
            Text(placeholder)
        },
        value = textFieldValue,
        onValueChange = { it -> onValueChange(it) },
        modifier = modifier
            .widthIn(max = 56.dp),
        shape = RoundedCornerShape(size = dimensionResource(R.dimen.size_normal_radius)),
        leadingIcon = {
            Icon(
                imageVector = Icons.Outlined.Search,
                contentDescription = "search icon"
            )
        },
        enabled = isEnable
    )
}

@Composable
fun TextFieldEmail(
    modifier: Modifier,
    textFieldValue: String,
    placeholder: String,
    isEnable: Boolean = true,
    onValueChange: (String) -> Unit,
    isError: Boolean
) {
    OutlinedTextField(
        label = {
            Text(placeholder)
        },
        value = textFieldValue,
        onValueChange = { it -> onValueChange(it) },
        modifier = modifier
            .widthIn(max = 56.dp),
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
        shape = RoundedCornerShape(size = dimensionResource(R.dimen.size_normal_radius)),
        enabled = isEnable
    )
}

@Composable
fun TextFieldPhoneNumber(
    modifier: Modifier,
    textFieldValue: String,
    placeholder: String,
    isEnable: Boolean = true,
    onValueChange: (String) -> Unit
) {
    OutlinedTextField(
        label = {
            Text(placeholder)
        },
        value = textFieldValue,
        onValueChange = { it -> onValueChange(it) },
        modifier = modifier
            .widthIn(max = 56.dp),
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
        shape = RoundedCornerShape(size = dimensionResource(R.dimen.size_normal_radius)),
        enabled = isEnable
    )
}

@Composable
fun TextFieldPassword(
    modifier: Modifier,
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    isEnable: Boolean = true,
) {
    var passwordVisible by rememberSaveable { mutableStateOf(false) }
    val icon =
        if (passwordVisible) painterResource(id = R.drawable.ic_invisible_eye) else painterResource(
            id = R.drawable.ic_visible_eye
        )
    OutlinedTextField(
        label = {
            Text(label)
        },
        visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
        value = value,
        onValueChange = { it -> onValueChange(it) },
        modifier = modifier
            .widthIn(max = 56.dp),
        enabled = isEnable,
        trailingIcon = {
            IconButton(
                onClick = { passwordVisible = !passwordVisible },
                modifier = Modifier.size(24.dp)
            ) {
                Icon(
                    painter = icon,
                    contentDescription = "show password image"
                )
            }
        },
        shape = RoundedCornerShape(size = dimensionResource(R.dimen.size_normal_radius))
    )
}