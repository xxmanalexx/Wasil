package com.waseloman.ui.screens

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.waseloman.ui.theme.WaselOmanTheme

@Preview(showBackground = true)
@Composable
private fun HomePreview() {
    WaselOmanTheme {
        HomeScreen(onRequestDelivery = {}, onDeliverItem = {})
    }
}
