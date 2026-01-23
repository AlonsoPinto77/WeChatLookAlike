package com.thoughtworks.moments.screen.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

@Composable
fun Grid(
    columns: Int,
    itemCount: Int,
    content: @Composable() RowScope.(index: Int) -> Unit,
    modifier: Modifier = Modifier,
    verticalPadding: Dp = 0.dp,
    horizontalPadding: Dp = 0.dp,

) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(verticalPadding)
    ) {
        val rows = (itemCount + columns - 1) / columns

        for (rowId in 0 until rows) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(horizontalPadding)
            ) {
                for (columnId in 0 until columns) {
                    val index = (rowId * columns) + columnId
                    if (index < itemCount) {
                        content(index)
                    } else {
                        Spacer(modifier = Modifier.weight(1f))
                    }
                }
            }
        }
    }
}

@Preview
@Composable
fun GridPreview() {
    Grid(
        columns = 3,
        itemCount = 9,
        verticalPadding = 8.dp,
        horizontalPadding = 8.dp,
        content = { index ->
            Box(
                modifier = Modifier
                    .background(Color.Blue)
                    .size(48.dp)
            ) {
                Text("Item: $index", modifier = Modifier.align(Alignment.Center))
            }
        }
    )
}
