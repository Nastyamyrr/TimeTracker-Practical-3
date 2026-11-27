
package org.example.service;

import org.example.model.Task;
import org.example.repository.TaskRepository;

import java.util.List;

public class TaskService {
    private final TaskRepository repository;
    private int nextId = 1;

    public TaskService(TaskRepository repository) {
        this.repository = repository;
    }

    public Task createTask(String name, String description) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException(
                    "Название задачи не может быть пустым."
            );
        }

        Task task = new Task(nextId++, name, description);
        repository.add(task);

        return task;
    }

    public List<Task> getAllTasks() {
        return repository.findAll();
    }

    public Task findTask(int id) {
        return repository.findById(id);
    }

    public void deleteTask(int id) {
        repository.delete(id);
    }
}
