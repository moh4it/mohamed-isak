
public class Main {
        public static void main(String[] args) {

            try {
                Course c1 = new OnlineCourse("C101", "Java Programming", 25, 10, "Zoom");
                Course c2 = new OfflineCourse("C102", "Data Structures", 15, 20, "Campus A", 50);

                Student s1 = new Student("S1", "Ali");
                Student s2 = new Student("S2", "Amina");

                // Enroll students
                s1.enroll(c1);
                s2.enroll(c2);

                ((Enroll) c1).enrollStudent("Ali");
                ((Enroll) c2).enrollStudent("Amina", "amina@email.com");

                // Track progress
                ((Trackable) c1).trackProgress("Ali", 80);

                // Schedule class
                ((Schedulable) c2).scheduleClass("2026-04-10", "10:00 AM");

                // Issue certificate
                ((Certifiable) c2).issueCertificate("Amina");

                // Display details
                c1.displayCourseDetails();
                System.out.println("Fee: " + c1.calculateFee());

                c2.displayCourseDetails();
                System.out.println("Fee: " + c2.calculateFee());

            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }


