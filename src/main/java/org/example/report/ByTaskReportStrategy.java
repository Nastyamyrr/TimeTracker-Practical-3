
package org.example.report;

import org.example.model.TimeEntry;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ByTaskReportStrategy implements ReportStrategy {

    @Override
    public void generateReport(List<TimeEntry> entries) {
        System.out.println("\n===== ОТЧЁТ ПО ЗАДАЧАМ =====");

        if (entries.isEmpty()) {
            System.out.println("Записей пока нет.");
            return;
        }

        Map<String, Long> taskTimes = new HashMap<>();

        for (TimeEntry entry : entries) {
            String taskName = entry.getTask().getName();

            taskTimes.put(
                    taskName,
                    taskTimes.getOrDefault(taskName, 0L)
                            + entry.getDurationMinutes()
            );
        }

        for (Map.Entry<String, Long> item : taskTimes.entrySet()) {
            System.out.println(
                    item.getKey() + " — " + item.getValue() + " мин."
            );
        }
    }
}
