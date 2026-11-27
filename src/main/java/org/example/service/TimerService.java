
package org.example.service;

import org.example.factory.TimeEntryFactory;
import org.example.model.Task;
import org.example.model.TimeEntry;
import org.example.repository.TimeEntryRepository;

import java.time.LocalDateTime;
import java.util.List;

public class TimerService {
    private final TimeEntryRepository repository;
    private final TimeEntryFactory factory;
    private TimeEntry activeEntry;
    private int nextId = 1;

    public TimerService(TimeEntryRepository repository,
                        TimeEntryFactory factory) {
        this.repository = repository;
        this.factory = factory;
    }

    public void start(Task task) {
        if (activeEntry != null) {
            throw new IllegalStateException(
                    "Сначала остановите текущий таймер."
            );
        }

        activeEntry = factory.create(
                nextId++, task, LocalDateTime.now()
        );

        System.out.println("Таймер запущен: " + task.getName());
    }

    public void stop() {
        if (activeEntry == null) {
            throw new IllegalStateException("Сейчас таймер не запущен.");
        }

        activeEntry.stop();
        repository.add(activeEntry);

        System.out.println(
                "Таймер остановлен. Затрачено минут: "
                        + activeEntry.getDurationMinutes()
        );

        activeEntry = null;
    }

    public List<TimeEntry> getAllEntries() {
        return repository.findAll();
    }

    public boolean isRunning() {
        return activeEntry != null;
    }
}
