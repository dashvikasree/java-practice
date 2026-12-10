public class Course {
    private String courseId;
    private String title;
    private String instructor;
    private String category;
    private int totalLessons;

    public Course(String courseId, String title, String instructor, String category, int totalLessons) {
        this.courseId = courseId;
        this.title = title;
        this.instructor = instructor;
        this.category = category;
        this.totalLessons = totalLessons;
    }

    public String getCourseId() { return courseId; }
    public String getTitle() { return title; }
    public String getInstructor() { return instructor; }
    public String getCategory() { return category; }
    public int getTotalLessons() { return totalLessons; }

    @Override
    public String toString() {
        return courseId + " - " + title + " (" + category + ") by " + instructor + " [" + totalLessons + " lessons]";
    }
}