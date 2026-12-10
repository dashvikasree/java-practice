import java.util.ArrayList;
import java.util.List;

public class CourseService {
    private List<Course> courses = new ArrayList<>();
    private List<Enrollment> enrollments = new ArrayList<>();

    public void addCourse(Course course) {
        courses.add(course);
    }

    public List<Course> getAllCourses() {
        return courses;
    }

    public List<Course> searchByCategory(String category) {
        List<Course> result = new ArrayList<>();
        for (Course c : courses) {
            if (c.getCategory().equalsIgnoreCase(category)) {
                result.add(c);
            }
        }
        return result;
    }

    public Course findCourseById(String courseId) {
        for (Course c : courses) {
            if (c.getCourseId().equalsIgnoreCase(courseId)) {
                return c;
            }
        }
        return null;
    }

    public Enrollment enrollStudent(String studentName, String courseId) {
        Course course = findCourseById(courseId);
        if (course == null) {
            return null;
        }
        Enrollment enrollment = new Enrollment(studentName, course.getCourseId(), 0, course.getTotalLessons());
        enrollments.add(enrollment);
        return enrollment;
    }

    public List<Enrollment> getEnrollmentsByStudent(String studentName) {
        List<Enrollment> result = new ArrayList<>();
        for (Enrollment e : enrollments) {
            if (e.getStudentName().equalsIgnoreCase(studentName)) {
                result.add(e);
            }
        }
        return result;
    }
}