data class Task(
val id: Int,
val title: String,
val dueDate: String,
var isDone: MutableState<Boolean> = mutableStateOf(false)
)