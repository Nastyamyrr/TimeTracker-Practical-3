
package org.example.repository;

import org.example.model.Task;
import java.util.ArrayList;
import java.util.List;

public class TaskRepository {
    private final List<Task> tasks = new ArrayList<>();

    public void add(Task task) {
        tasks.add(task);
    }

    public List<Task> findAll() {
        return new ArrayList<>(tasks);
    }

    public Task findById(int id) {
        for (Task task : tasks) {
            if (task.getId() == id) {
                return task;
            }
        }
        return null;
    }

    public void delete(int id) {
        tasks.removeIf(task -> task.getId() == id);
    }
}
