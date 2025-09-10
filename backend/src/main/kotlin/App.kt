import io.ktor.server.application.*
import io.ktor.http.*
import io.ktor.server.engine.*
import io.ktor.server.netty.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import io.ktor.server.plugins.contentnegotiation.*
import kotlinx.serialization.Serializable
import io.ktor.serialization.kotlinx.json.*

@Serializable
data class Hello(val message: String)

fun main() {
  val port = System.getenv("PORT")?.toIntOrNull() ?: 8080
  embeddedServer(Netty, port = port, module = Application::module).start(wait = true)
}

fun Application.module() {
  install(ContentNegotiation) { json() }
  routing {
    get("/health") { call.respondText("OK", ContentType.Text.Plain) }
    get("/api/hello") { call.respond(Hello("Hello from Ktor")) }
  }
}
