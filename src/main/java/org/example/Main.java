
package org.example;

import org.example.factory.DefaultTimeEntryFactory;
import org.example.repository.TaskRepository;
import org.example.repository.TimeEntryRepository;
import org.example.report.ReportService;
import org.example.report.SummaryReportStrategy;
import org.example.report.ByTaskReportStrategy;
import org.example.service.TaskService;
import org.example.service.TimerService;

public class Main {
    public static void main(String[] args) {

        TaskRepository taskRepository = new TaskRepository();
        TimeEntryRepository timeEntryRepository = new TimeEntryRepository();

        TaskService taskService = new TaskService(taskRepository);

        TimerService timerService = new TimerService(
                timeEntryRepository,
                new DefaultTimeEntryFactory()
        );

        var task = taskService.createTask(
                "Разработка проекта",
                "Работа над тайм-трекером"
        );

        timerService.start(task);

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        timerService.stop();

        ReportService reportService = new ReportService(
                new SummaryReportStrategy()
        );

        // Первый вариант — сводный отчёт
        reportService.generateReport(timerService.getAllEntries());

        // Переключение на другую стратегию
        reportService.setStrategy(new ByTaskReportStrategy());

        // Второй вариант — отчёт по задачам
        reportService.generateReport(timerService.getAllEntries());
    }
}
