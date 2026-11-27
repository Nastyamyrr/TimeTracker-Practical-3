
package org.example.repository;

import org.example.model.TimeEntry;
import java.util.ArrayList;
import java.util.List;

public class TimeEntryRepository {
    private final List<TimeEntry> entries = new ArrayList<>();

    public void add(TimeEntry entry) {
        entries.add(entry);
    }

    public List<TimeEntry> findAll() {
        return new ArrayList<>(entries);
    }

    public TimeEntry findById(int id) {
        for (TimeEntry entry : entries) {
            if (entry.getId() == id) {
                return entry;
            }
        }
        return null;
    }
}
