package cm.lida.cadence.ui.components

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import cm.lida.cadence.R

@Composable
fun TopBar(
    title: String = "Title",
    onBackAction: () -> Unit = {}
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        IconButton(
            onClick = onBackAction
        ) {
            Icon(
                painter = painterResource(R.drawable.ic_outline_keyboard_arrow_back),
                contentDescription = "back icon",
            )
        }
        Text(
            text = title,
            modifier = Modifier.weight(1f),
            style = MaterialTheme.typography.titleMedium
        )
    }

}

@Preview(showBackground = true)
@Composable
fun TopBarPreview() {
    TopBar()
}