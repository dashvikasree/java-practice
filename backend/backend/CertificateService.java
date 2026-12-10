public class CertificateService {

    public String generateCertificate(Course course, Enrollment enrollment, QuizResult quizResult) {
        if (course == null || enrollment == null || quizResult == null) {
            return "Certificate not issued: Missing course, enrollment, or quiz details.";
        }

        if (!enrollment.isCompleted()) {
            return "Certificate not issued: Complete all lessons first (" +
                    enrollment.getCompletedLessons() + "/" + enrollment.getTotalLessons() + " done).";
        }

        if (!quizResult.isPassed()) {
            return "Certificate not issued: Minimum pass percentage not met (" +
                    String.format("%.1f%%", quizResult.getPercentage()) + ").";
        }

        String certId = "CERT-" + course.getCourseId() + "-" +
                enrollment.getStudentName().toUpperCase().replaceAll("\\s+", "");

        return "=== CERTIFICATE GENERATED ===\n" +
                "Certificate ID : " + certId + "\n" +
                "Student Name   : " + enrollment.getStudentName() + "\n" +
                "Course Title   : " + course.getTitle() + "\n" +
                "Quiz Score     : " + quizResult.getScore() + "/" + quizResult.getTotalMarks() +
                " (" + String.format("%.1f%%", quizResult.getPercentage()) + ")\n" +
                "Status         : VERIFIED & COMPLETED";
    }
}