public class BackendApp {
    public static void main(String[] args) {
        CourseService service = new CourseService();
        CertificateService certService = new CertificateService();

        Course c1 = new Course("C101", "Java Programming Basics", "Dashvika", "Programming", 3);
        Course c2 = new Course("C102", "Web UI & Layout Design", "Marudhupandiyan", "Frontend", 5);
        Course c3 = new Course("C103", "Interactive Quizzes & Certificates", "Team Member 3", "Features", 4);

        service.addCourse(c1);
        service.addCourse(c2);
        service.addCourse(c3);

        System.out.println("=== Available Courses ===");
        for (Course c : service.getAllCourses()) {
            System.out.println(c);
        }

        Enrollment enroll = service.enrollStudent("Dashvika", "C101");
        if (enroll != null) {
            for (int i = 0; i < c1.getTotalLessons(); i++) {
                enroll.markLessonCompleted();
            }
            System.out.println("\n=== Enrollment Status ===");
            System.out.println(enroll);

            QuizResult quiz = new QuizResult("Dashvika", "C101", 8, 10, 60.0);
            System.out.println("\n=== Quiz Result ===");
            System.out.println(quiz);

            System.out.println("\n" + certService.generateCertificate(c1, enroll, quiz));
        }
    }
}