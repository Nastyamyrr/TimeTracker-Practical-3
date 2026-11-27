
package org.example.report;

import org.example.model.TimeEntry;
import java.util.List;

public class Report {
    private String title;
    private List<TimeEntry> entries;

    public Report(String title, List<TimeEntry> entries) {
        this.title = title;
        this.entries = entries;
    }

    public String getTitle() {
        return title;
    }

    public List<TimeEntry> getEntries() {
        return entries;
    }

    public void print() {
        System.out.println("\n===== " + title + " =====");

        if (entries.isEmpty()) {
            System.out.println("Записей пока нет.");
            return;
        }

        for (TimeEntry entry : entries) {
            System.out.println(
                    entry.getTask().getName()
                            + " — " + entry.getDurationMinutes() + " мин."
            );
        }
    }
}
