package com.example

import com.example.repositories.InMemoryTaskRepository
import com.example.routes.taskRoutes
import com.example.services.TaskService
import io.ktor.serialization.kotlinx.json.*
import io.ktor.server.application.*
import io.ktor.server.engine.*
import io.ktor.server.netty.*
import io.ktor.server.plugins.contentnegotiation.*

fun main() {
    val repository = InMemoryTaskRepository()
    val service = TaskService(repository)

    embeddedServer(Netty, port = 8080, host = "0.0.0.0") {
        install(ContentNegotiation) { json() }
        taskRoutes(service)
    }.start(wait = true)
}
