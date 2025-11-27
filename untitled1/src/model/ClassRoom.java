package model;

public class ClassRoom {
    private String classId;
    private String className;

    public ClassRoom(String classId, String className) {
        this.classId = classId;
        this.className = className;
    }

    public String getClassId() { return classId; }
    public String getClassName() { return className; }

    @Override
    public String toString() {
        return className;
    }
}