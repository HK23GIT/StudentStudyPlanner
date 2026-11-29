package studyplanner;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;

/** Java Swing GUI: users create, inspect, finish, and remove tasks. */
public class StudyPlannerGUI extends JFrame {
    private final Student student;
    private final TaskManager manager;
    private final FileManager fileManager;
    private final JTabbedPane tabs = new JTabbedPane();
    private final JLabel statsLabel = new JLabel();
    private final JTextArea dashboardArea = new JTextArea();
    private final JTextArea progressArea = new JTextArea();
    private final JProgressBar progressBar = new JProgressBar(0, 100);
    private final DefaultTableModel tableModel = new DefaultTableModel(
            new String[]{"Type", "Title", "Subject", "Deadline", "Status", "Details"}, 0) {
        @Override public boolean isCellEditable(int row, int column) { return false; }
    };
    private final JTable taskTable = new JTable(tableModel);
    private List<Task> visibleTasks;

    public StudyPlannerGUI(Student student, TaskManager manager, FileManager fileManager) {
        this.student = student;
        this.manager = manager;
        this.fileManager = fileManager;
        setTitle("Student Study Planner | SDG 4: Quality Education");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(920, 650);
        setMinimumSize(new Dimension(740, 490));
        setLocationRelativeTo(null);

        tabs.addTab("Dashboard", makeDashboard());
        tabs.addTab("Add Task", makeAddTaskPanel());
        tabs.addTab("Task List", makeTaskListPanel());
        tabs.addTab("Progress", makeProgressPanel());
        add(tabs);
        refreshAll();
    }

    private JPanel panelWithTitle(String title) {
        JPanel panel = new JPanel(new BorderLayout(12, 12));
        panel.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
        JLabel label = new JLabel(title);
        label.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 22));
        panel.add(label, BorderLayout.NORTH);
        return panel;
    }

    private JPanel makeDashboard() {
        JPanel panel = panelWithTitle("Welcome, " + student.getName() + " — SDG 4: Quality Education");
        JPanel body = new JPanel(new BorderLayout(10, 10));
        statsLabel.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 16));
        body.add(statsLabel, BorderLayout.NORTH);
        dashboardArea.setEditable(false);
        dashboardArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 14));
        dashboardArea.setMargin(new Insets(12, 12, 12, 12));
        body.add(new JScrollPane(dashboardArea), BorderLayout.CENTER);
        JButton refresh = new JButton("Refresh Dashboard");
        refresh.addActionListener(e -> refreshAll());
        body.add(refresh, BorderLayout.SOUTH);
        panel.add(body, BorderLayout.CENTER);
        return panel;
    }

    private JPanel makeAddTaskPanel() {
        JPanel panel = panelWithTitle("Add a new assignment or exam");
        JPanel form = new JPanel(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(8, 8, 8, 8);
        c.fill = GridBagConstraints.HORIZONTAL;
        c.weightx = 1;
        JComboBox<String> type = new JComboBox<>(new String[]{"Assignment", "Exam"});
        JTextField title = new JTextField(25);
        JTextField subject = new JTextField(25);
        JTextField dueDate = new JTextField(LocalDate.now().plusDays(2).toString(), 25);
        JLabel extraLabel = new JLabel("Priority:");
        JComboBox<String> priority = new JComboBox<>(new String[]{"High", "Medium", "Low"});
        JTextField location = new JTextField("Room A1");
        JPanel extraPanel = new JPanel(new BorderLayout());
        extraPanel.add(priority, BorderLayout.CENTER);
        type.addActionListener(e -> {
            boolean assignment = "Assignment".equals(type.getSelectedItem());
            extraLabel.setText(assignment ? "Priority:" : "Exam venue:");
            extraPanel.removeAll();
            extraPanel.add(assignment ? priority : location, BorderLayout.CENTER);
            extraPanel.revalidate();
            extraPanel.repaint();
        });
        addFormRow(form, c, 0, "Task type:", type);
        addFormRow(form, c, 1, "Task title:", title);
        addFormRow(form, c, 2, "Subject:", subject);
        addFormRow(form, c, 3, "Deadline (YYYY-MM-DD):", dueDate);
        addFormRow(form, c, 4, extraLabel, extraPanel);
        JButton save = new JButton("Save Task");
        c.gridx = 1; c.gridy = 5;
        form.add(save, c);
        save.addActionListener(e -> {
            try {
                LocalDate date = LocalDate.parse(dueDate.getText().trim());
                Task task;
                if ("Assignment".equals(type.getSelectedItem())) {
                    task = new AssignmentTask(title.getText(), subject.getText(), date, (String) priority.getSelectedItem());
                } else {
                    task = new ExamTask(title.getText(), subject.getText(), date, location.getText());
                }
                manager.addTask(task);
                saveChanges();
                refreshAll();
                title.setText("");
                subject.setText("");
                dueDate.setText(LocalDate.now().plusDays(2).toString());
                tabs.setSelectedIndex(2);
                JOptionPane.showMessageDialog(this, "Task added successfully!");
            } catch (DateTimeParseException ex) {
                JOptionPane.showMessageDialog(this, "Enter date as YYYY-MM-DD (example 2026-11-30).", "Invalid Date", JOptionPane.ERROR_MESSAGE);
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Missing Information", JOptionPane.ERROR_MESSAGE);
            }
        });
        JPanel formContainer = new JPanel(new BorderLayout());
        formContainer.add(form, BorderLayout.NORTH);
        panel.add(formContainer, BorderLayout.CENTER);
        JLabel hint = new JLabel("Tip: Add a task due yesterday to demonstrate automatic overdue detection.");
        panel.add(hint, BorderLayout.SOUTH);
        return panel;
    }

    private void addFormRow(JPanel panel, GridBagConstraints c, int row, String label, JComponent input) {
        addFormRow(panel, c, row, new JLabel(label), input);
    }

    private void addFormRow(JPanel panel, GridBagConstraints c, int row, JComponent label, JComponent input) {
        c.gridy = row;
        c.gridx = 0;
        c.weightx = 0;
        panel.add(label, c);
        c.gridx = 1;
        c.weightx = 1;
        panel.add(input, c);
    }

    private JPanel makeTaskListPanel() {
        JPanel panel = panelWithTitle("Manage academic tasks");
        taskTable.setRowHeight(26);
        taskTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        taskTable.setAutoCreateRowSorter(true);
        panel.add(new JScrollPane(taskTable), BorderLayout.CENTER);
        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton complete = new JButton("Mark Completed");
        JButton delete = new JButton("Delete Selected");
        JButton reminder = new JButton("View Reminder");
        JButton refresh = new JButton("Refresh");
        buttons.add(complete);
        buttons.add(delete);
        buttons.add(reminder);
        buttons.add(refresh);
        panel.add(buttons, BorderLayout.SOUTH);
        complete.addActionListener(e -> {
            Task task = selectedTask();
            if (task == null) return;
            manager.completeTask(task.getTaskId());
            saveChanges();
            refreshAll();
        });
        delete.addActionListener(e -> {
            Task task = selectedTask();
            if (task == null) return;
            int answer = JOptionPane.showConfirmDialog(this, "Delete '" + task.getTitle() + "'?", "Confirm", JOptionPane.YES_NO_OPTION);
            if (answer == JOptionPane.YES_OPTION) {
                manager.removeTask(task.getTaskId());
                saveChanges();
                refreshAll();
            }
        });
        reminder.addActionListener(e -> {
            Task task = selectedTask();
            if (task != null) JOptionPane.showMessageDialog(this,
                    task.getReminder(), // Runtime polymorphism: calls AssignmentTask/ExamTask override.
                    task.getType() + " Reminder", JOptionPane.INFORMATION_MESSAGE);
        });
        refresh.addActionListener(e -> refreshAll());
        return panel;
    }

    private Task selectedTask() {
        int viewRow = taskTable.getSelectedRow();
        if (viewRow < 0) {
            JOptionPane.showMessageDialog(this, "Please select a row first.");
            return null;
        }
        int modelRow = taskTable.convertRowIndexToModel(viewRow);
        return visibleTasks.get(modelRow);
    }

    private JPanel makeProgressPanel() {
        JPanel panel = panelWithTitle("Study progress and recommendations");
        JPanel body = new JPanel(new BorderLayout(12, 12));
        progressBar.setStringPainted(true);
        progressBar.setPreferredSize(new Dimension(100, 32));
        body.add(progressBar, BorderLayout.NORTH);
        progressArea.setEditable(false);
        progressArea.setLineWrap(true);
        progressArea.setWrapStyleWord(true);
        progressArea.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 16));
        progressArea.setMargin(new Insets(15, 15, 15, 15));
        body.add(new JScrollPane(progressArea), BorderLayout.CENTER);
        JButton refresh = new JButton("Recalculate Progress");
        refresh.addActionListener(e -> refreshAll());
        body.add(refresh, BorderLayout.SOUTH);
        panel.add(body, BorderLayout.CENTER);
        return panel;
    }

    private void saveChanges() {
        try {
            fileManager.save(manager);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Could not save tasks: " + ex.getMessage(), "File Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void refreshAll() {
        statsLabel.setText("Total: " + manager.getTotalTasks() + "  |  Completed: " + manager.getCompletedCount()
                + "  |  Pending: " + manager.getPendingCount() + "  |  Overdue: " + manager.getOverdueCount());
        StringBuilder output = new StringBuilder();
        output.append("UPCOMING / PENDING TASKS\n");
        output.append("-----------------------------------------------\n");
        int shown = 0;
        for (Task t : manager.getTasksSortedByDeadline()) {
            if (t.isCompleted()) continue;
            output.append(t.getDueDate()).append("  [").append(t.getStatus()).append("] ")
                    .append(t.getTitle()).append(" (" ).append(t.getType()).append(")\n");
            shown++;
        }
        if (shown == 0) output.append("No pending tasks yet. Add a task to begin!\n");
        output.append("\nAUTOMATIC STUDY ADVICE\n");
        output.append("-----------------------------------------------\n");
        output.append(manager.getRecommendation()).append("\n");
        dashboardArea.setText(output.toString());
        dashboardArea.setCaretPosition(0);

        visibleTasks = manager.getTasksSortedByDeadline();
        tableModel.setRowCount(0);
        for (Task t : visibleTasks) {
            tableModel.addRow(new Object[]{t.getType(), t.getTitle(), t.getSubject(),
                    t.getDueDate().toString(), t.getStatus(), t.getExtraInfo()});
        }

        int percentage = (int) Math.round(manager.getProgressPercentage());
        progressBar.setValue(percentage);
        progressBar.setString(percentage + "% completed");
        progressArea.setText("Total academic tasks: " + manager.getTotalTasks()
                + "\nCompleted: " + manager.getCompletedCount()
                + "\nPending: " + manager.getPendingCount()
                + "\nOverdue: " + manager.getOverdueCount()
                + "\nDue today or within 3 days: " + manager.getDueSoonCount()
                + "\n\nCompletion = (completed tasks / total tasks) × 100"
                + "\n\nRecommended action:\n" + manager.getRecommendation()
                + "\n\nData is saved automatically to:\n" + fileManager.getDataPath());
        progressArea.setCaretPosition(0);
    }
}
