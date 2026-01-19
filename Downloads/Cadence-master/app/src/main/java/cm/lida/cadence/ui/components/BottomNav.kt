package cm.lida.cadence.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AccountCircle
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import cm.lida.cadence.R

@Composable
fun BottomNav(currentItem: Int = 0, onCurrentItemChange: (Int) -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = dimensionResource(R.dimen.padding_small), horizontal = dimensionResource(R.dimen.padding_small))
    ) {
        Column(
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .weight(1f)
                .clickable(enabled = true, onClick = { onCurrentItemChange(0) })
        ) {
            Icon(
                imageVector = Icons.Outlined.Home,
                contentDescription = "home icon",
                tint = if(currentItem == 0){MaterialTheme.colorScheme.primary}else{
                    Color.Gray}
            )
            Text(
                "",
                style = MaterialTheme.typography.labelMedium,
                color = if(currentItem == 0){MaterialTheme.colorScheme.primary}else{
                    Color.Gray}
            )
        }

//        Column(
//            verticalArrangement = Arrangement.Center,
//            horizontalAlignment = Alignment.CenterHorizontally,
//            modifier = Modifier
//                .weight(1f)
//                .clickable(enabled = true, onClick = { onCurrentItemChange(2) })
//        ) {
////            Icon(
////                painter = painterResource(R.drawable.ic_outline_book_ribbon),
////                contentDescription = "exercise icon",
////                tint = if(currentItem == 2){MaterialTheme.colorScheme.primary}else{
////                    Color.Gray}
////            )
//            Text(
//                stringResource(R.string.bottom_nav_exercise),
//                style = MaterialTheme.typography.labelMedium,
//                color = if(currentItem == 2){MaterialTheme.colorScheme.primary}else{
//                    Color.Gray}
//            )
//        }

        Column(
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .weight(1f)
                .clickable(enabled = true, onClick = { onCurrentItemChange(0) })
        ) {
            Icon(
                imageVector = Icons.Outlined.AccountCircle,
                contentDescription = "account icon",
                tint = if(currentItem == 3){MaterialTheme.colorScheme.primary}else{
                    Color.Gray}
            )
            Text(
                "",
                style = MaterialTheme.typography.labelMedium,
                color = if(currentItem == 3){MaterialTheme.colorScheme.primary}else{
                    Color.Gray}
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun BottomNavPreview() {
    BottomNav {}
}