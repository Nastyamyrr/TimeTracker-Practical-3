
package org.example.report;

import org.example.model.TimeEntry;
import java.util.List;

public interface ReportStrategy {
    void generateReport(List<TimeEntry> entries);
}
