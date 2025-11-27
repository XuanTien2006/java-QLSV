package model;

public class Student {
    private String studentId;
    private String fullName;
    private boolean gender;
    private String classId;

    public Student(String studentId, String fullName, boolean gender, String classId) {
        this.studentId = studentId;
        this.fullName = fullName;
        this.gender = gender;
        this.classId = classId;
    }

    // getter
    public String getStudentId() { return studentId; }
    public String getFullName() { return fullName; }
    public String getGender() { return gender ? "Nam" : "Nữ"; }
    public boolean isMale() { return gender; }
    public String getClassId() { return classId; }
}