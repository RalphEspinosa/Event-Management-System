package eventmanagement.service;

import eventmanagement.dao.FeedbackDao;
import eventmanagement.dao.ReportDao;
import eventmanagement.model.EventReport;
import eventmanagement.model.Feedback;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;

public class ReportService {
    private final ReportDao reportDao = new ReportDao();
    private final FeedbackDao feedbackDao = new FeedbackDao();

    public String generateReport() {
        List<EventReport> reports = reportDao.getEventReports();
        StringBuilder reportText = new StringBuilder();
        reportText.append("EVENT MANAGEMENT SYSTEM - ATTENDANCE REPORT AND FEEDBACK REPORT\n");
        reportText.append("Generated: ").append(LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"))).append('\n');
        reportText.append("=".repeat(70)).append("\n\n");

        long totalCapacity = 0;
        long totalRegistered = 0;
        long totalCheckedIn = 0;
        long totalWaitlisted = 0;
        long totalFeedback = 0;
        double totalPoints = 0;

        if (reports.isEmpty()) {
            reportText.append("No events found.\n\n");
        }
        for (EventReport report : reports) {
            reportText.append("Event #").append(report.getEventId()).append(": ")
                    .append(report.getName()).append('\n');
            reportText.append("Date: ").append(report.getDate()).append('\n');
            reportText.append("Category: ").append(report.getCategory()).append('\n');
            reportText.append("Capacity: ").append(report.getCapacity()).append('\n');
            reportText.append("Registered: ").append(report.getRegistered()).append('\n');
            reportText.append("Checked in: ").append(report.getCheckedIn()).append('\n');
            reportText.append(String.format(Locale.ROOT, "Attendance rate: %.0f%%\n",
                    report.getAttendanceRate()));
            reportText.append("Waitlisted: ").append(report.getWaitlisted()).append('\n');
            reportText.append("Feedback entries: ").append(report.getFeedbackCount()).append('\n');
            if (report.getFeedbackCount() > 0) {
                reportText.append(String.format(Locale.ROOT, "Average rating: %.2f/5\n",
                        report.getAverageRating()));
                for (Feedback feedback : feedbackDao.getFeedbackByEvent(report.getEventId())) {
                    reportText.append("   ").append(feedback).append('\n');
                }
            }
            reportText.append('\n').append("-".repeat(70)).append("\n\n");

            totalCapacity += report.getCapacity();
            totalRegistered += report.getRegistered();
            totalCheckedIn += report.getCheckedIn();
            totalWaitlisted += report.getWaitlisted();
            totalFeedback += report.getFeedbackCount();
            totalPoints += report.getAverageRating() * report.getFeedbackCount();
        }

        reportText.append("SUMMARY\n");
        reportText.append("Total events: ").append(reports.size()).append('\n');
        reportText.append("Total capacity: ").append(totalCapacity).append('\n');
        reportText.append("Total registered: ").append(totalRegistered).append('\n');
        reportText.append("Total checked in: ").append(totalCheckedIn).append('\n');
        reportText.append("Total waitlisted: ").append(totalWaitlisted).append('\n');
        reportText.append("Total feedback entries: ").append(totalFeedback).append('\n');
        double overallRate = totalRegistered == 0 ? 0 : totalCheckedIn * 100.0 / totalRegistered;
        double overallRating = totalFeedback == 0 ? 0 : totalPoints / totalFeedback;
        reportText.append(String.format(Locale.ROOT, "Overall attendance rate: %.0f%%\n", overallRate));
        reportText.append(String.format(Locale.ROOT, "Overall average rating: %.2f/5\n", overallRating));
        return reportText.toString();
    }
}
