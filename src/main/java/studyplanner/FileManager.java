package studyplanner;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.util.Base64;

/** File I/O persistence: saves tasks to disk and reloads them at startup. */
public class FileManager {
    private final Path dataPath = Paths.get(System.getProperty("user.home"), "StudentStudyPlanner", "tasks.txt");

    public Path getDataPath() { return dataPath; }

    private static String encode(String text) {
        return Base64.getEncoder().encodeToString(text.getBytes(StandardCharsets.UTF_8));
    }

    private static String decode(String encoded) {
        return new String(Base64.getDecoder().decode(encoded), StandardCharsets.UTF_8);
    }

    public void save(TaskManager manager) throws IOException {
        Files.createDirectories(dataPath.getParent());
        try (BufferedWriter writer = Files.newBufferedWriter(dataPath, StandardCharsets.UTF_8)) {
            for (Task task : manager.getAllTasks()) {
                writer.write(String.join("\t",
                        task.getType(), task.getTaskId(), encode(task.getTitle()),
                        encode(task.getSubject()), task.getDueDate().toString(),
                        Boolean.toString(task.isCompleted()),
                        encode(task instanceof AssignmentTask a ? a.getPriority() : ((ExamTask) task).getLocation())));
                writer.newLine();
            }
        }
    }

    public void load(TaskManager manager) throws IOException {
        if (!Files.exists(dataPath)) return;
        int lineNumber = 0;
        try (BufferedReader reader = Files.newBufferedReader(dataPath, StandardCharsets.UTF_8)) {
            String line;
            while ((line = reader.readLine()) != null) {
                lineNumber++;
                if (line.isBlank()) continue;
                String[] p = line.split("\t", -1);
                if (p.length != 7) throw new IOException("Invalid saved record at line " + lineNumber);
                try {
                    Task task;
                    LocalDate date = LocalDate.parse(p[4]);
                    boolean done = Boolean.parseBoolean(p[5]);
                    if ("Assignment".equals(p[0])) {
                        task = new AssignmentTask(p[1], decode(p[2]), decode(p[3]), date, done, decode(p[6]));
                    } else if ("Exam".equals(p[0])) {
                        task = new ExamTask(p[1], decode(p[2]), decode(p[3]), date, done, decode(p[6]));
                    } else {
                        throw new IOException("Unknown task type at line " + lineNumber);
                    }
                    manager.addTask(task);
                } catch (RuntimeException ex) {
                    throw new IOException("Invalid saved record at line " + lineNumber + ": " + ex.getMessage(), ex);
                }
            }
        }
    }
}
