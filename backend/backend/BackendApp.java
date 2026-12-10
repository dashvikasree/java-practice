public class BackendApp {
    public static void main(String[] args) {
        CourseService service = new CourseService();

        service.addCourse(new Course("C101", "Java Programming Basics", "Dashvika", "Programming", 6));
        service.addCourse(new Course("C102", "Web UI & Layout Design", "Marudhupandiyan", "Frontend", 5));
        service.addCourse(new Course("C103", "Interactive Quizzes & Certificates", "Team Member 3", "Features", 4));

        System.out.println("=== Available Courses ===");
        for (Course c : service.getAllCourses()) {
            System.out.println(c);
        }

        Enrollment enroll = service.enrollStudent("Dashvika", "C101");
        if (enroll != null) {
            enroll.markLessonCompleted();
            enroll.markLessonCompleted();
            System.out.println("\n=== Enrollment Status ===");
            System.out.println(enroll);
        }
    }
}