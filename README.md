# Student Study Planner — SDG 4: Quality Education

Java Swing desktop application for tracking assignments and exams, checking deadlines, calculating completion progress, and suggesting the next task to prioritise.

## Open in Apache NetBeans 32
1. Extract the ZIP.
2. Open NetBeans → File → Open Project.
3. Select the **StudentStudyPlanner** folder containing `pom.xml` → Open Project.
4. Right-click the project → Run. If NetBeans asks for a main class, choose `studyplanner.Main`.
5. If Maven needs to download plugins, allow an internet connection for the first build.

Requires JDK 21 or newer. Project targets Java 21 compatibility.

## Features
- Java Swing tabs: Dashboard, Add Task, Task List, Progress.
- Add an Assignment (with priority) or Exam (with venue).
- Automatic statuses: Completed, Overdue, Due today, Due soon, Upcoming.
- Mark a task complete or delete a task.
- View polymorphic reminders (different logic for exams and assignments).
- Dashboard recommendation based on due date and high priority.
- Progress percentage and task counts; refresh and table sorting.
- Saves and loads data from `~/StudentStudyPlanner/tasks.txt` automatically.

## OOP classes (8)
1. `Main` — application entry point.
2. `Student` — student data and encapsulation.
3. `Task` — abstract parent, private fields, shared status calculation.
4. `AssignmentTask` — subclass, assignment-specific priority/reminder.
5. `ExamTask` — subclass, exam-specific venue/reminder.
6. `TaskManager` — manages `ArrayList<Task>` and calculation/decisions.
7. `FileManager` — file persistence (save/load).
8. `StudyPlannerGUI` — Swing user interface.

## How to test and demonstrate
1. Open application. Observe dashboard initially has zero tasks if this is first use.
2. Add an Assignment, e.g. `Java Final`, subject `OOP`, date tomorrow, High priority.
3. Add an Exam, e.g. `Math Quiz`, subject `Discrete Math`, with a future date and location.
4. In Task List, select each task and click `View Reminder`: text differs by task type.
5. Add a third task with yesterday's date. Notice it is automatically marked `Overdue`.
6. Mark one task `Completed`; the completion percentage should increase.
7. Close/reopen the application and verify saved tasks remain.
8. Explain how the diagram in `docs/UML_Class_Diagram.md` maps to the Java classes.

## GitHub
Create a public repo, then upload this project's source (`pom.xml`, `src`, `README.md`, `docs`). **Do not upload personal or sensitive information.** Copy its URL into the report.

## Academic integrity
The assessment permits Level 2 collaborative AI assistance. Review and understand the code; test it yourself; declare relevant AI assistance as required by the course instructions. Include each member's own details in your submitted report.
