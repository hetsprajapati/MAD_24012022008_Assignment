package com.example.myapplication.ui.preview

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.myapplication.data.ConsumptionItem
import com.example.myapplication.ui.screens.ConsumptionItemCard
import com.example.myapplication.ui.theme.MyApplicationTheme

@Preview(showBackground = true)
@Composable
fun ConsumptionItemCardPreview() {
    MyApplicationTheme {
        Surface {
            ConsumptionItemCard(
                item = ConsumptionItem(
                    id = 1,
                    title = "Lunch at Restaurant",
                    amount = 25.50,
                    category = "Food & Dining",
                    date = "2024-01-15"
                ),
                onDeleteClick = { }
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ConsumptionItemCardPreviewDark() {
    MyApplicationTheme(darkTheme = true) {
        Surface {
            ConsumptionItemCard(
                item = ConsumptionItem(
                    id = 2,
                    title = "Gas Station",
                    amount = 45.00,
                    category = "Transportation",
                    date = "2024-01-15"
                ),
                onDeleteClick = { }
            )
        }
    }
}