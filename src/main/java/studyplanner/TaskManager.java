package studyplanner;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/** Business logic using the Java ArrayList collection. */
public class TaskManager {
    private final ArrayList<Task> tasks = new ArrayList<>();

    public void addTask(Task task) {
        if (task == null) throw new IllegalArgumentException("Task cannot be null.");
        tasks.add(task);
    }

    public boolean removeTask(String taskId) { return tasks.removeIf(t -> t.getTaskId().equals(taskId)); }

    public boolean completeTask(String taskId) {
        for (Task task : tasks) {
            if (task.getTaskId().equals(taskId)) {
                task.setCompleted(true);
                return true;
            }
        }
        return false;
    }

    public List<Task> getAllTasks() { return new ArrayList<>(tasks); }

    public List<Task> getTasksSortedByDeadline() {
        List<Task> result = getAllTasks();
        result.sort(Comparator.comparing(Task::isCompleted).thenComparing(Task::getDueDate));
        return result;
    }

    public int getTotalTasks() { return tasks.size(); }
    public int getCompletedCount() {
        int count = 0;
        for (Task t : tasks) if (t.isCompleted()) count++;
        return count;
    }
    public int getPendingCount() { return getTotalTasks() - getCompletedCount(); }
    public int getOverdueCount() {
        int count = 0;
        for (Task t : tasks) if ("Overdue".equals(t.getStatus())) count++;
        return count;
    }
    public int getDueSoonCount() {
        int count = 0;
        for (Task t : tasks) if ("Due soon".equals(t.getStatus()) || "Due today".equals(t.getStatus())) count++;
        return count;
    }

    public double getProgressPercentage() {
        if (tasks.isEmpty()) return 0.0;
        return 100.0 * getCompletedCount() / tasks.size();
    }

    /** Example of decision support beyond plain CRUD: choose the most urgent pending task. */
    public String getRecommendation() {
        Task recommended = null;
        for (Task t : getTasksSortedByDeadline()) {
            if (t.isCompleted()) continue;
            if (recommended == null || rank(t) < rank(recommended)) recommended = t;
        }
        if (recommended == null) return "No pending tasks. Keep up the good work!";
        return "Recommended next: " + recommended.getTitle() + " (" + recommended.getSubject()
                + ", due " + recommended.getDueDate() + "). " + recommended.getReminder();
    }

    private int rank(Task t) {
        int score = (int) Math.max(-10000, Math.min(10000, t.getDaysUntilDue())) * 10;
        if (t instanceof AssignmentTask a && "High".equals(a.getPriority())) score -= 5;
        return score;
    }
}
