package cm.lida.cadence.ui.components

import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import cm.lida.cadence.R

@Composable
fun Button(
    modifier: Modifier = Modifier,
    text: String,
    backgroundColor: Color = MaterialTheme.colorScheme.primary,
    textColor: Color = MaterialTheme.colorScheme.onPrimary,
    textStyle: TextStyle = MaterialTheme.typography.titleMedium,
    fontSize: Int = 14,
    isEnabled: Boolean = true,
    isLoading: Boolean = false,
    onClick: () -> Unit
) {
    Button(
        onClick = onClick,
        modifier = modifier,
        colors = ButtonDefaults.buttonColors(
            containerColor = backgroundColor,
            contentColor = textColor
        ),
        shape = RoundedCornerShape(dimensionResource(R.dimen.size_normal_radius)),
        enabled = isEnabled
    ) {
        if (isLoading) {
            CircularProgressIndicator(
                modifier = Modifier.size(dimensionResource(R.dimen.circular_progress_indicator_size)),
                strokeWidth = dimensionResource(R.dimen.circular_progress_indicator_stroke_width)
            )
        } else {
            Text(
                text,
                style = textStyle,
                fontSize = fontSize.sp
            )
        }
    }
}

@Preview
@Composable
fun ButtonPreviewWithBackGround() {
    Button(text = "Next", onClick = {})
}

@Preview
@Composable
fun ButtonPreviewWithOutBackGround() {
    Button(
        text = "Next",
        backgroundColor = Color.Transparent,
        textColor = MaterialTheme.colorScheme.primary,
        onClick = {})
}