import java.util.ArrayList;

public class OfflineCourse extends Course implements Enroll, Certifiable, Schedulable {

    private String location;
    private double materialFee;
    private ArrayList<String> students = new ArrayList<>();

    public OfflineCourse(String courseId, String title, int duration, double baseFee,
                         String location, double materialFee) {
        super(courseId, title, duration, baseFee);
        this.location = location;
        this.materialFee = materialFee;
    }

    @Override
    public double calculateFee() {
        return getBaseFee() * getDuration() + materialFee + 200; // instructor cost
    }

    @Override
    public void enrollStudent(String studentName) {
        students.add(studentName);
        System.out.println(studentName + " enrolled in offline course.");
    }

    @Override
    public void enrollStudent(String studentName, String email) {
        students.add(studentName);
        System.out.println(studentName + " enrolled (offline) with email: " + email);
    }

    @Override
    public void issueCertificate(String studentName) {
        System.out.println("Certificate issued to " + studentName);
    }

    @Override
    public void scheduleClass(String date, String time) {
        System.out.println("Class scheduled on " + date + " at " + time);
    }
}
