
package org.example.report;

import org.example.model.TimeEntry;
import java.util.List;

public class SummaryReportStrategy implements ReportStrategy {

    @Override
    public void generateReport(List<TimeEntry> entries) {
        System.out.println("\n===== СВОДНЫЙ ОТЧЁТ =====");

        if (entries.isEmpty()) {
            System.out.println("Записей пока нет.");
            return;
        }

        long totalMinutes = 0;

        for (TimeEntry entry : entries) {
            long minutes = entry.getDurationMinutes();
            totalMinutes += minutes;

            System.out.println(
                    entry.getTask().getName()
                            + " — " + minutes + " мин."
            );
        }

        System.out.println("------------------------");
        System.out.println("Всего минут: " + totalMinutes);
        System.out.println("Всего часов: " + totalMinutes / 60.0);
    }
}
