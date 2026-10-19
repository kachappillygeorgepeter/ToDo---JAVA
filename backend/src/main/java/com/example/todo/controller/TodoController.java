// This .java file belongs to the controller package within the backend package. 
package com.example.todo.controller;

// Spring import
import com.example.todo.model.Todo;
import com.example.todo.service.TodoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

// Other imports
import java.util.List;
import java.util.Map;
import java.util.Optional;

// Handles REST requests for /api/todos
// Incoming JSON payloads are automatically mapped, and outgoing objects are serialized into JSON objects.
// This annotation marks the class as a REST controller.
@RestController
// Maps HTTP requests to handler methods.
@RequestMapping("/api/todos")
// Allows frontend (React) to call this controller.
@CrossOrigin(origins = "http://localhost:5173")
public class TodoController {

    // TodoService is injected using constructor injection
    private final TodoService todoService;

    // Constructor injection
    public TodoController(TodoService todoService) {
        this.todoService = todoService;
    }

    // GET /api/todos - Returns all todos.
    @GetMapping
    public ResponseEntity<List<Todo>> getAllTodos() {
        List<Todo> todos = todoService.getAll();
        return ResponseEntity.ok(todos);
    }

    // GET /api/todos/{id} - Returns a specific todo by ID
    @GetMapping("/{id}")
    public ResponseEntity<Todo> getTodoById(@PathVariable Long id) {
        return todoService.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST /api/todos - Body: { "title": "Buy groceries" }
    @PostMapping
    public ResponseEntity<Todo> createTodo(@RequestBody(required = false) Map<String, Object> body) {
        String title = (body != null && body.get("title") != null) ? body.get("title").toString() : "";
        Todo created = todoService.create(title);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    // PUT /api/todos/{id} - Body: { "title": "Updated Title" }
    @PutMapping("/{id}")
    public ResponseEntity<Todo> updateTodoTitle(
            @PathVariable Long id,
            @RequestBody(required = false) Map<String, Object> body) {

        String title = (body != null && body.get("title") != null) ? body.get("title").toString() : "";
        Optional<Todo> updated = todoService.update(id, title);

        return updated
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // PATCH /api/todos/{id}/toggle - Toggles the completed status.
    @PatchMapping("/{id}/toggle")
    public ResponseEntity<Todo> toggleTodoComplete(@PathVariable Long id) {
        Optional<Todo> updated = todoService.toggleComplete(id);

        return updated
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // DELETE /api/todos/{id} - Deletes a todo item by ID.
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTodo(@PathVariable Long id) {
        boolean deleted = todoService.delete(id);
        if (deleted) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
