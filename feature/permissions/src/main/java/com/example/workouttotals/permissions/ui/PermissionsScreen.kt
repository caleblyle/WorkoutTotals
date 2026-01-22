package com.example.workouttotals.permissions.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun PermissionsScreen(
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier,
    ) {
        Button(
            content = {
                Text(text = "Request Permissions")
            },
            onClick = { /*TODO*/ }
        )
    }
}

@Composable
@Preview
private fun PermissionsScreenPreview() {
    PermissionsScreen()
}
