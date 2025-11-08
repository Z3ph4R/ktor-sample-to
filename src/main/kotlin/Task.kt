import kotlinx.serialization.Serializable
import java.util.UUID

@Serializable
data class Task(
    val id: String = UUID.randomUUID().toString(),
    val title: String,
    val description: String? = null,
    val done: Boolean = false
)

@Serializable
data class CreateTaskRequest(
    val title: String,
    val description: String? = null
)