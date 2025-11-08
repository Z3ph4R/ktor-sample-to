import io.ktor.client.call.bodyAsText
import io.ktor.server.testing.*
import io.ktor.client.request.*
import io.ktor.http.*
import kotlinx.serialization.json.Json
import kotlinx.serialization.decodeFromString
import kotlin.test.*

class TaskRoutesTest {
    private val json = Json { ignoreUnknownKeys = true }

    @Test
    fun testCreateAndList() = testApplication {
        application { registerTaskRoutes() }

        val createResponse = client.post("/tasks") {
            contentType(ContentType.Application.Json)
            setBody("""{"title":"Learn Ktor","description":"study web"}""")
        }
        assertEquals(HttpStatusCode.Created, createResponse.status)

        val listResponse = client.get("/tasks")
        assertEquals(HttpStatusCode.OK, listResponse.status)
        assertTrue(listResponse.bodyAsText().contains("Learn Ktor"))
    }

    @Test
    fun testInvalidCreate() = testApplication {
        application { registerTaskRoutes() }

        val createResponse = client.post("/tasks") {
            contentType(ContentType.Application.Json)
            setBody("""{"title":""}""")
        }
        assertEquals(HttpStatusCode.UnprocessableEntity, createResponse.status)
    }
}