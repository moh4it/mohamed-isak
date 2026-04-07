import java.util.ArrayList;

    public class OnlineCourse extends Course implements Enroll, Trackable {

        private String platform;
        private ArrayList<String> students = new ArrayList<>();
        private DiscountStrategy discountStrategy;

        public OnlineCourse(String courseId, String title, int duration, double baseFee, String platform) {
            super(courseId, title, duration, baseFee);
            this.platform = platform;
        }

        public void setDiscountStrategy(DiscountStrategy discountStrategy) {
            this.discountStrategy = discountStrategy;
        }

        @Override
        public double calculateFee() {
            double fee = getBaseFee() * getDuration() * 0.8; // cheaper per hour

            if (getDuration() > 20) {
                fee *= 0.9; // long duration discount
            }

            if (discountStrategy != null) {
                fee = discountStrategy.applyDiscount(fee);
            }

            return fee;
        }

        @Override
        public void enrollStudent(String studentName) {
            students.add(studentName);
            System.out.println(studentName + " enrolled in online course.");
        }

        @Override
        public void enrollStudent(String studentName, String email) {
            students.add(studentName);
            System.out.println(studentName + " enrolled with email: " + email);
        }

        @Override
        public void trackProgress(String studentName, int progressPercentage) {
            System.out.println(studentName + " progress: " + progressPercentage + "%");
        }
    }

