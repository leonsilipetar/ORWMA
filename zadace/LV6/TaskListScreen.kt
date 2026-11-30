package com.example.orwma_lv_silipetar

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.Checkbox
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.focusModifier
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Preview(showBackground = true)
@Composable
fun TaskListScreen(
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {
        Text(
            text = "My Tasks",
            modifier = Modifier
                .padding(all = 10.dp)
                .padding(top = 20.dp)
        )
        TaskSummaryHeader(
            title = "Today",
            remaining = 2,
            progress = 0.2f
        )
        TaskItem(
            isDone = false,
            title = "Zadatak 1",
            dueDay = "Tomorrow"
        )
        TaskItem(
            isDone = true,
            title = "Zadatak 2",
            dueDay = "Today"
        )
        TaskItem(
            isDone = false,
            title = "Zadatak 3",
            dueDay = "Friday"
        )
    }
}

@Composable
fun TaskItem(
    modifier: Modifier = Modifier,
    title: String,
    dueDay: String,
    isDone: Boolean = false,
    onCheckedChange: (Boolean) -> Unit = {}
) {
    Card(
        modifier = modifier
            .padding(top = 10.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth()
                .padding(all = 10.dp)
        ) {
            Checkbox(
                modifier = Modifier,
                checked = isDone,
                onCheckedChange = onCheckedChange
            )
            Column() {
                Text(
                    text = title,
                    textDecoration = if (isDone) TextDecoration.LineThrough else TextDecoration.None,
                    modifier = Modifier
                )
                Text(
                    text = "Due: $dueDay",
                    modifier = Modifier
                        .padding(top = 3.dp)
                )
            }
        }
    }
}

@Composable
fun TaskSummaryHeader(
    title: String,
    remaining: Int,
    progress: Float,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = Modifier
    ) {
        Column(
            modifier = modifier
                .padding(all = 10.dp)
        ) {
            Text(
                text = title,
                modifier = Modifier
                    .padding(all = 5.dp)
            )
            Text(
                text = "Remaining tasks: $remaining",
                modifier = Modifier
                    .padding(all = 5.dp)
            )
            LinearProgressIndicator(
                progress = { progress },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(all = 5.dp)
            )
        }
    }

}
