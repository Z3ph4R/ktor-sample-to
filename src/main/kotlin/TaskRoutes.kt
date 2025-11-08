import io.ktor.server.application.*
import io.ktor.server.response.*
import io.ktor.server.request.*
import io.ktor.server.routing.*
import io.ktor.http.*

fun Application.registerTaskRoutes() {
    val repo = TaskRepository()

    routing {
        route("/tasks") {

            get {
                call.respond(repo.listTasks())
            }

            get("/{id}") {
                val id = call.parameters["id"]
                if (id == null) {
                    call.respond(HttpStatusCode.BadRequest, "Missing id")
                    return@get
                }

                val task = repo.getTask(id)
                if (task == null) {
                    call.respond(HttpStatusCode.NotFound, "Task not found")
                } else {
                    call.respond(task)
                }
            }

            post {
                val body = try {
                    call.receive<CreateTaskRequest>()
                } catch (e: Exception) {
                    call.respond(HttpStatusCode.BadRequest, "Invalid request: ${e.message}")
                    return@post
                }

                if (body.title.isBlank()) {
                    call.respond(HttpStatusCode.UnprocessableEntity, "Title must not be blank")
                    return@post
                }

                val created = repo.createTask(body.title.trim(), body.description?.trim())
                call.respond(HttpStatusCode.Created, created)
            }

            put("/{id}") {
                val id = call.parameters["id"]
                if (id == null) {
                    call.respond(HttpStatusCode.BadRequest, "Missing id")
                    return@put
                }

                val body = try {
                    call.receive<Task>()
                } catch (e: Exception) {
                    call.respond(HttpStatusCode.BadRequest, "Invalid request: ${e.message}")
                    return@put
                }

                if (body.title.isBlank()) {
                    call.respond(HttpStatusCode.UnprocessableEntity, "Title must not be blank")
                    return@put
                }

                val updated = repo.updateTask(id, body.copy(id = id))
                if (updated == null) {
                    call.respond(HttpStatusCode.NotFound, "Task not found")
                } else {
                    call.respond(updated)
                }
            }
        }
    }
}
