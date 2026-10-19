package com.example.todo.service;

import com.example.todo.model.Todo;
import com.example.todo.repository.TodoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

// @Service marks this as the business logic component.
@Service
public class TodoService {

    private final TodoRepository todoRepository;

    // Constructor injection
    public TodoService(TodoRepository todoRepository) {
        this.todoRepository = todoRepository;
    }

    // Retrieve all todos.
    public List<Todo> getAll() {
        return todoRepository.findAll();
    }

    // Retrieve a specific todo by ID.
    public Optional<Todo> getById(Long id) {
        return todoRepository.findById(id);
    }

    // Create a new todo item with id=auto, title=given, completed=false.
    public Todo create(String title) {
        String sanitizedTitle = (title != null) ? title.trim() : "Untitled";
        Todo todo = new Todo(null, sanitizedTitle, false);
        return todoRepository.save(todo);
    }

    // Update the title of an existing todo.
    public Optional<Todo> update(Long id, String newTitle) {
        Optional<Todo> existingOpt = todoRepository.findById(id);
        if (existingOpt.isPresent()) {
            Todo todo = existingOpt.get();
            if (newTitle != null && !newTitle.trim().isEmpty()) {
                todo.setTitle(newTitle.trim());
            }
            Todo updated = todoRepository.save(todo);
            return Optional.of(updated);
        }
        return Optional.empty();
    }

    // Toggle the completion status (true <-> false).
    public Optional<Todo> toggleComplete(Long id) {
        Optional<Todo> existingOpt = todoRepository.findById(id);
        if (existingOpt.isPresent()) {
            Todo todo = existingOpt.get();
            todo.setCompleted(!todo.isCompleted());
            Todo updated = todoRepository.save(todo);
            return Optional.of(updated);
        }
        return Optional.empty();
    }

    // Delete a todo by ID.
    public boolean delete(Long id) {
        return todoRepository.deleteById(id);
    }
}
