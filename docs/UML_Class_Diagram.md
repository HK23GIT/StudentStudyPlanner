# UML class diagram — Student Study Planner

```mermaid
classDiagram
    class Main {
        +main(String[]) void
    }
    class Student {
        -String studentId
        -String name
        +getName() String
        +setName(String) void
    }
    class Task {
        <<abstract>>
        -String taskId
        -String title
        -String subject
        -LocalDate dueDate
        -boolean completed
        +getStatus() String
        +getReminder()* String
        +getType()* String
        +getExtraInfo()* String
    }
    class AssignmentTask {
        -String priority
        +getReminder() String
    }
    class ExamTask {
        -String location
        +getReminder() String
    }
    class TaskManager {
        -ArrayList~Task~ tasks
        +addTask(Task) void
        +completeTask(String) boolean
        +removeTask(String) boolean
        +getProgressPercentage() double
        +getRecommendation() String
    }
    class FileManager {
        -Path dataPath
        +save(TaskManager) void
        +load(TaskManager) void
    }
    class StudyPlannerGUI {
        -Student student
        -TaskManager manager
        -FileManager fileManager
        +refreshAll() void
    }
    Task <|-- AssignmentTask
    Task <|-- ExamTask
    TaskManager "1" o-- "many" Task
    StudyPlannerGUI --> Student
    StudyPlannerGUI --> TaskManager
    StudyPlannerGUI --> FileManager
    FileManager ..> TaskManager
    Main ..> StudyPlannerGUI
```

You can paste this diagram into https://mermaid.live/ to export an image for your PDF report. Verify the diagram against your final edited code before submitting.
