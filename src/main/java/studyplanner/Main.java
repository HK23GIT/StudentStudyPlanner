package studyplanner;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

/** Entry point for the SDG 4 Student Study Planner. */
public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception ignored) {
                // The default Swing look-and-feel is a safe fallback.
            }
            TaskManager manager = new TaskManager();
            FileManager storage = new FileManager();
            try {
                storage.load(manager);
            } catch (Exception e) {
                javax.swing.JOptionPane.showMessageDialog(null,
                        "Could not load saved tasks: " + e.getMessage(),
                        "Data Warning", javax.swing.JOptionPane.WARNING_MESSAGE);
            }
            StudyPlannerGUI window = new StudyPlannerGUI(new Student("STU001", "Student"), manager, storage);
            window.setVisible(true);
        });
    }
}
