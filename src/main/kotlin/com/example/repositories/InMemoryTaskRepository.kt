package com.example.repositories

import com.example.models.Task
import java.util.concurrent.ConcurrentHashMap
import java.util.concurrent.atomic.AtomicInteger

class InMemoryTaskRepository : TaskRepository {
    private val tasks = ConcurrentHashMap<Int, Task>()
    private val nextId = AtomicInteger(1)

    override fun findAll(): List<Task> = tasks.values.toList()

    override fun findById(id: Int): Task? = tasks[id]

    override fun create(title: String, description: String, priority: Int): Task {
        val task = Task(
            id = nextId.getAndIncrement(),
            title = title,
            description = description,
            priority = priority
        )
        tasks[task.id] = task
        return task
    }

    override fun update(id: Int, title: String, description: String, priority: Int): Task? {
        val existing = tasks[id] ?: return null
        val updated = existing.copy(
            title = title,
            description = description,
            priority = priority
        )
        tasks[id] = updated
        return updated
    }

    override fun toggleCompleted(id: Int): Task? {
        val existing = tasks[id] ?: return null
        val updated = existing.copy(completed = !existing.completed)
        tasks[id] = updated
        return updated
    }

    override fun delete(id: Int): Boolean = tasks.remove(id) != null

    override fun findByCompleted(completed: Boolean): List<Task> =
        tasks.values.filter { it.completed == completed }

    override fun findByPriorityGreaterThan(priority: Int): List<Task> =
        tasks.values.filter { it.priority > priority }
}
