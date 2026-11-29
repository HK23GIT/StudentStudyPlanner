package studyplanner;

/** Encapsulates basic student profile information. */
public class Student {
    private String studentId;
    private String name;

    public Student(String studentId, String name) {
        setStudentId(studentId);
        setName(name);
    }

    public String getStudentId() { return studentId; }
    public String getName() { return name; }

    public void setStudentId(String studentId) {
        if (studentId == null || studentId.isBlank()) throw new IllegalArgumentException("Student ID is required.");
        this.studentId = studentId.trim();
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Student name is required.");
        this.name = name.trim();
    }
}
