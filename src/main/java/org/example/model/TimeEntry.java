
package org.example.model;

import java.time.Duration;
import java.time.LocalDateTime;

public class TimeEntry {
    private int id;
    private Task task;
    private LocalDateTime startTime;
    private LocalDateTime endTime;

    public TimeEntry(int id, Task task, LocalDateTime startTime) {
        this.id = id;
        this.task = task;
        this.startTime = startTime;
    }

    public void stop() {
        this.endTime = LocalDateTime.now();
    }

    public int getId() {
        return id;
    }

    public Task getTask() {
        return task;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public LocalDateTime getEndTime() {
        return endTime;
    }

    public long getDurationMinutes() {
        LocalDateTime end = endTime != null
                ? endTime
                : LocalDateTime.now();

        return Duration.between(startTime, end).toMinutes();
    }
}
