package com.example.todo.repository;

import com.example.todo.model.Todo;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

// Marks this as a Spring Data Access component.
@Repository
public class TodoRepository {

    // Thread-safe ArrayList of Todo objects stored in memory
    private final List<Todo> todos = Collections.synchronizedList(new ArrayList<>());

    // Thread-safe incremental ID generator
    private final AtomicLong idGenerator = new AtomicLong(1);

    // Return all todos.
    public List<Todo> findAll() {
        synchronized (todos) {
            return new ArrayList<>(todos);
        }
    }

    // Find a todo by ID.
    public Optional<Todo> findById(Long id) {
        synchronized (todos) {
            return todos.stream()
                    .filter(item -> Objects.equals(item.getId(), id))
                    .findFirst();
        }
    }

    // Save a todo. Assigns an ID if not present, or updates existing entry.
    public Todo save(Todo todo) {
        synchronized (todos) {
            if (todo.getId() == null) {
                todo.setId(idGenerator.getAndIncrement());
                todos.add(todo);
                return todo;
            } else {
                for (int i = 0; i < todos.size(); i++) {
                    if (Objects.equals(todos.get(i).getId(), todo.getId())) {
                        todos.set(i, todo);
                        return todo;
                    }
                }
                todos.add(todo);
                return todo;
            }
        }
    }

    // Delete a todo by ID.
    public boolean deleteById(Long id) {
        synchronized (todos) {
            return todos.removeIf(item -> Objects.equals(item.getId(), id));
        }
    }
}
