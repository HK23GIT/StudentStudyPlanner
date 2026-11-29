package studyplanner;

import java.time.LocalDate;

/** ExamTask inherits from Task and keeps an exam location. */
public class ExamTask extends Task {
    private String location;

    public ExamTask(String title, String subject, LocalDate dueDate, String location) {
        super(title, subject, dueDate);
        setLocation(location);
    }

    public ExamTask(String id, String title, String subject, LocalDate dueDate, boolean completed, String location) {
        super(id, title, subject, dueDate, completed);
        setLocation(location);
    }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location == null ? "" : location.trim(); }

    @Override public String getType() { return "Exam"; }
    @Override public String getExtraInfo() { return "Venue: " + (location.isBlank() ? "Not specified" : location); }

    @Override public String getReminder() {
        if (isCompleted()) return "Exam marked complete.";
        if (getDaysUntilDue() < 0) return "This exam date has passed. Review your records.";
        if (getDaysUntilDue() <= 3) return "Exam approaching: revise and confirm your venue now.";
        return "Prepare a revision schedule: " + getDaysUntilDue() + " day(s) until this exam.";
    }
}
