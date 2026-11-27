
package org.example.factory;

import org.example.model.Task;
import org.example.model.TimeEntry;
import java.time.LocalDateTime;

public class DefaultTimeEntryFactory implements TimeEntryFactory {

    @Override
    public TimeEntry create(int id, Task task, LocalDateTime startTime) {
        return new TimeEntry(id, task, startTime);
    }
}
