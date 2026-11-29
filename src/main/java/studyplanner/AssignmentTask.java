package studyplanner;

import java.time.LocalDate;

/** AssignmentTask inherits from Task and adds a priority. */
public class AssignmentTask extends Task {
    private String priority;

    public AssignmentTask(String title, String subject, LocalDate dueDate, String priority) {
        super(title, subject, dueDate);
        setPriority(priority);
    }

    public AssignmentTask(String id, String title, String subject, LocalDate dueDate, boolean completed, String priority) {
        super(id, title, subject, dueDate, completed);
        setPriority(priority);
    }

    public String getPriority() { return priority; }
    public void setPriority(String priority) {
        if (!"High".equals(priority) && !"Medium".equals(priority) && !"Low".equals(priority))
            throw new IllegalArgumentException("Priority must be High, Medium or Low.");
        this.priority = priority;
    }

    @Override public String getType() { return "Assignment"; }
    @Override public String getExtraInfo() { return "Priority: " + priority; }

    @Override public String getReminder() {
        if (isCompleted()) return "Assignment complete. Great work!";
        if (getDaysUntilDue() < 0) return "OVERDUE: Submit this assignment as soon as possible.";
        if ("High".equals(priority) || getDaysUntilDue() <= 3)
            return "Focus on this assignment now (" + priority + " priority; " + getDaysUntilDue() + " day(s) remaining).";
        return "Plan time for this assignment: " + getDaysUntilDue() + " day(s) remaining.";
    }
}
