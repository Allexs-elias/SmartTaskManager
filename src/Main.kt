// SMART TASK MANAGER
// Programación Funcional

data class Task(
    val name: String,
    val priority: Int,
    val estimatedHours: Int,
    val completed: Boolean
)

//  High-Order Function
fun processTasks(tasks: List<Task>, action: (Task) -> Unit) {
    tasks.forEach { action(it) }
}

// Función de impresión de tarea
fun printTask(task: Task) {
    val status = if (task.completed) "✅" else "⏳"
    println("  $status [P:${task.priority}] ${task.name} (${task.estimatedHours}h)")
}

fun main() {

    // 1. Lista de 10+ tareas (val = inmutabilidad)
    val tasks = listOf(
        Task("Design database schema",     priority = 9,  estimatedHours = 4,  completed = true),
        Task("Set up CI/CD pipeline",      priority = 8,  estimatedHours = 6,  completed = false),
        Task("Write unit tests",           priority = 7,  estimatedHours = 5,  completed = true),
        Task("Fix login bug",              priority = 10, estimatedHours = 2,  completed = true),
        Task("Create REST API endpoints",  priority = 9,  estimatedHours = 8,  completed = false),
        Task("Update documentation",       priority = 4,  estimatedHours = 3,  completed = false),
        Task("Code review PR #42",         priority = 6,  estimatedHours = 1,  completed = true),
        Task("Deploy to staging",          priority = 8,  estimatedHours = 2,  completed = false),
        Task("Optimize SQL queries",       priority = 7,  estimatedHours = 4,  completed = false),
        Task("Setup monitoring alerts",    priority = 5,  estimatedHours = 3,  completed = true),
        Task("Refactor auth module",       priority = 6,  estimatedHours = 5,  completed = false),
        Task("Security audit",             priority = 10, estimatedHours = 7,  completed = false)
    )

    println(" TASK MANAGER ")

    // ── 2. Todas las tareas con forEach ──────────
    println("\nAll Tasks:")
    processTasks(tasks) { printTask(it) }

    // ── 3. Tareas completadas ─────────────────────
    println("\nCompleted Tasks:")
    val completedTasks = tasks.filter { it.completed }
    completedTasks.forEach { printTask(it) }

    // ── 4. Tareas pendientes ──────────────────────
    println("\nPending Tasks:")
    val pendingTasks = tasks.filter { !it.completed }
    pendingTasks.forEach { printTask(it) }

    // ── 5. Solo nombres con map ───────────────────
    println("\nTask Names:")
    val taskNames = tasks.map { it.name }
    taskNames.forEach { println("  • $it") }

    // ── 6. Prioridad alta (>= 8) ──────────────────
    println("\nHigh Priority Tasks (priority >= 8):")
    val highPriority = tasks.filter { it.priority >= 8 }
    highPriority.forEach { printTask(it) }

    // ── 7. Ordenar por prioridad descendente ──────
    println("\nTasks Sorted by Priority:")
    val sortedTasks = tasks.sortedByDescending { it.priority }
    sortedTasks.forEach { printTask(it) }

    // ── 8. Total de horas con sumOf ───────────────
    val totalHours = tasks.sumOf { it.estimatedHours }
    println("\nTotal Estimated Hours: $totalHours h")

    // ── 9. Promedio de horas ──────────────────────
    val averageHours = totalHours.toDouble() / tasks.size
    println("\nAverage Estimated Hours: ${"%.2f".format(averageHours)} h")

    // ── 10. Buscar tarea con find ─────────────────
    val searchName = "Security audit"
    val found = tasks.find { it.name == searchName }
    println("\nSearch Result for \"$searchName\":")
    if (found != null) printTask(found) else println("  Task not found.")

    // ── 11. copy() — nueva versión sin mutar original
    val originalTask = tasks.first { !it.completed }
    val updatedTask  = originalTask.copy(completed = true)
    println("\nOriginal Task:")
    printTask(originalTask)
    println("Updated Task (via copy):")
    printTask(updatedTask)
}