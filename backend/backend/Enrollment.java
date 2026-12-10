public class Enrollment {
    private String studentName;
    private String courseId;
    private int completedLessons;
    private int totalLessons;

    public Enrollment(String studentName, String courseId, int completedLessons, int totalLessons) {
        this.studentName = studentName;
        this.courseId = courseId;
        this.completedLessons = Math.max(0, completedLessons);
        this.totalLessons = Math.max(1, totalLessons);
    }

    public String getStudentName() { return studentName; }
    public String getCourseId() { return courseId; }
    public int getCompletedLessons() { return completedLessons; }
    public int getTotalLessons() { return totalLessons; }

    public void markLessonCompleted() {
        if (completedLessons < totalLessons) {
            completedLessons++;
        }
    }

    public double getProgressPercentage() {
        return (completedLessons * 100.0) / totalLessons;
    }

    public boolean isCompleted() {
        return completedLessons >= totalLessons;
    }

    @Override
    public String toString() {
        return String.format("%s | Course: %s | Progress: %.1f%% (%d/%d)",
                studentName, courseId, getProgressPercentage(), completedLessons, totalLessons);
    }
}