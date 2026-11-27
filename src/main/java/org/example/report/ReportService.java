
package org.example.report;

import org.example.model.TimeEntry;
import java.util.List;

public class ReportService {
    private ReportStrategy strategy;

    public ReportService(ReportStrategy strategy) {
        this.strategy = strategy;
    }

    public void setStrategy(ReportStrategy strategy) {
        this.strategy = strategy;
    }

    public void generateReport(List<TimeEntry> entries) {
        strategy.generateReport(entries);
    }
}
