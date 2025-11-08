import java.util.concurrent.ConcurrentHashMap

class TaskRepository {
    private val storage = ConcurrentHashMap<String, Task>()

    fun createTask(title: String, description: String?): Task {
        val task = Task(title = title, description = description)
        storage[task.id] = task
        return task
    }

    fun listTasks(): List<Task> = storage.values.sortedBy { it.title }

    fun getTask(id: String): Task? = storage[id]

    fun updateTask(id: String, updated: Task): Task? {
        return if (storage.containsKey(id)) {
            storage[id] = updated
            updated
        } else null
    }

    fun clear() = storage.clear()
}