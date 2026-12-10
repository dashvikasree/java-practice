public class QuizResult {
    private String studentName;
    private String courseId;
    private int score;
    private int totalMarks;
    private double passPercentage;

    public QuizResult(String studentName, String courseId, int score, int totalMarks, double passPercentage) {
        this.studentName = studentName;
        this.courseId = courseId;
        this.totalMarks = Math.max(1, totalMarks);
        this.score = Math.max(0, Math.min(score, this.totalMarks));
        this.passPercentage = passPercentage;
    }

    public String getStudentName() { return studentName; }
    public String getCourseId() { return courseId; }
    public int getScore() { return score; }
    public int getTotalMarks() { return totalMarks; }

    public double getPercentage() {
        return (score * 100.0) / totalMarks;
    }

    public boolean isPassed() {
        return getPercentage() >= passPercentage;
    }

    @Override
    public String toString() {
        String status = isPassed() ? "PASSED" : "FAILED";
        return String.format("%s | Quiz (%s): %d/%d (%.1f%%) - %s",
                studentName, courseId, score, totalMarks, getPercentage(), status);
    }
}