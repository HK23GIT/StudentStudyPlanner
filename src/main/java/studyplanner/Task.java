package studyplanner;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.UUID;

/** Abstract superclass: shared data and behavior for academic tasks. */
public abstract class Task {
    private final String taskId;
    private String title;
    private String subject;
    private LocalDate dueDate;
    private boolean completed;

    protected Task(String title, String subject, LocalDate dueDate) {
        this(UUID.randomUUID().toString(), title, subject, dueDate, false);
    }

    protected Task(String taskId, String title, String subject, LocalDate dueDate, boolean completed) {
        if (taskId == null || taskId.isBlank()) throw new IllegalArgumentException("Task ID is required.");
        this.taskId = taskId;
        setTitle(title);
        setSubject(subject);
        setDueDate(dueDate);
        this.completed = completed;
    }

    public String getTaskId() { return taskId; }
    public String getTitle() { return title; }
    public String getSubject() { return subject; }
    public LocalDate getDueDate() { return dueDate; }
    public boolean isCompleted() { return completed; }

    public void setTitle(String title) {
        if (title == null || title.isBlank()) throw new IllegalArgumentException("Task title is required.");
        this.title = title.trim();
    }
    public void setSubject(String subject) {
        if (subject == null || subject.isBlank()) throw new IllegalArgumentException("Subject is required.");
        this.subject = subject.trim();
    }
    public void setDueDate(LocalDate dueDate) {
        if (dueDate == null) throw new IllegalArgumentException("Deadline is required.");
        this.dueDate = dueDate;
    }
    public void setCompleted(boolean completed) { this.completed = completed; }

    public long getDaysUntilDue() { return ChronoUnit.DAYS.between(LocalDate.now(), dueDate); }

    public String getStatus() {
        if (completed) return "Completed";
        long days = getDaysUntilDue();
        if (days < 0) return "Overdue";
        if (days == 0) return "Due today";
        if (days <= 3) return "Due soon";
        return "Upcoming";
    }

    public abstract String getType();
    public abstract String getExtraInfo();
    public abstract String getReminder(); // Overridden in subclasses (runtime polymorphism).
}
