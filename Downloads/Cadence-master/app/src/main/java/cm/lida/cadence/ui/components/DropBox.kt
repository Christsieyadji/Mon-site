package cm.lida.cadence.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.unit.dp
import cm.lida.cadence.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DropBoxOutLine(modifier: Modifier = Modifier, list: List<String>, selectedIndex: Int, onSelectedIndexChange: (Int) -> Unit) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        var expandedValue by remember { mutableStateOf(false) }
        ExposedDropdownMenuBox(
            expanded = expandedValue,
            onExpandedChange = { expandedValue = !expandedValue }
        ) {
            OutlinedTextField(
                modifier = modifier.padding(horizontal = dimensionResource(R.dimen.padding_normal)).menuAnchor(),
                value = list[selectedIndex],
                onValueChange = {},
                readOnly = true,
                shape = RoundedCornerShape(size = dimensionResource(R.dimen.size_normal_radius)),
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expandedValue) },
                colors = ExposedDropdownMenuDefaults.textFieldColors(),
            )

            ExposedDropdownMenu(
                expanded = expandedValue,
                onDismissRequest = { expandedValue = false }
            ) {
                list.forEach { item ->
                    DropdownMenuItem(
                        text = { Text(text = item) },
                        onClick = {
                            onSelectedIndexChange(list.indexOf(item))
                            expandedValue = false
                        }
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DropBoxInline(modifier: Modifier = Modifier, list: List<String>) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        var expandedValue by remember { mutableStateOf(false) }
        var selectedIndex by remember { mutableIntStateOf(0) }
        ExposedDropdownMenuBox(
            expanded = expandedValue,
            onExpandedChange = { expandedValue = !expandedValue }
        ) {
            TextField(
                modifier = modifier.menuAnchor(),
                value = list[selectedIndex],
                onValueChange = {},
                readOnly = true,
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expandedValue) },
                colors = ExposedDropdownMenuDefaults.textFieldColors(),
            )

            ExposedDropdownMenu(
                expanded = expandedValue,
                onDismissRequest = { expandedValue = false }
            ) {
                list.forEach { item ->
                    DropdownMenuItem(
                        text = { Text(text = item) },
                        onClick = {
                            selectedIndex = list.indexOf(item)
                            expandedValue = false
                        }
                    )
                }
            }
        }
    }
}