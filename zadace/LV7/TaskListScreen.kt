@Composable
fun TaskListScreen(
    onTaskClick: (Task) -> Unit = {},
    modifier: Modifier = Modifier
) {
    var query by remember { mutableStateOf("") }
    val tasks = remember { allTasks.toMutableStateList() }

    val visibleTasks = tasks.filter { it.title.contains(query, ignoreCase = true) }

    val doneCount = tasks.count { it.isDone.value }
    val remaining = tasks.size - doneCount
    val progress = if (tasks.isEmpty()) 0f else doneCount.toFloat() / tasks.size

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Image(
                painter = painterResource(R.drawable.tasklist),
                contentDescription = null,
                modifier = Modifier.size(40.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "My Tasks",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )
        }

        TaskSummaryHeader(title = "Today", remaining = remaining, progress = progress)

        OutlinedTextField(
            value = query,
            onValueChange = { query = it },
            label = { Text("Search tasks") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        LazyColumn(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(visibleTasks, key = { it.id }) { task ->
                TaskItem(
                    task = task,
                    onClick = { onTaskClick(task) }
                )
            }
        }
    }
}

@Composable
fun TaskItem(
    task: Task,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val isDone = task.isDone.value

    Card(
        onClick = onClick,
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = colorResource(R.color.task_background)
        )
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox(
                checked = isDone,
                onCheckedChange = { task.isDone.value = it }
            )
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = task.title,
                    textDecoration = if (isDone) TextDecoration.LineThrough else TextDecoration.None
                )
                Text(
                    text = "Due: ${task.dueDate}",
                    textDecoration = if (isDone) TextDecoration.LineThrough else TextDecoration.None
                )
            }
        }
    }
}