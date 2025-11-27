package model;

public class Score {
    private int scoreId;
    private String studentId;
    private String subject;
    private double score;

    public Score(int scoreId, String studentId, String subject, double score) {
        this.scoreId = scoreId;
        this.studentId = studentId;
        this.subject = subject;
        this.score = score;
    }

    // ==== GETTER ====
    public int getScoreId() {
        return scoreId;
    }

    public String getStudentId() {
        return studentId;
    }

    public String getSubject() {
        return subject;
    }

    public double getScore() {
        return score;
    }

    // ==== SETTER (nếu cần) ====
    public void setScoreId(int scoreId) {
        this.scoreId = scoreId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public void setScore(double score) {
        this.score = score;
    }

    // Để hiển thị trong JTable
    public Object[] toObjectArray() {
        return new Object[]{scoreId, studentId, subject, score};
    }
}