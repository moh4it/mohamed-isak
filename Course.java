public abstract class Course {
    private String courseId;
    private String title;
    private int duration;
    private double baseFee;

    // Constructor
    public Course(String courseId, String title, int duration, double baseFee) {
        this.courseId = courseId;
        this.title = title;
        this.duration = duration;
        this.baseFee = baseFee;
    }

    // Getters and Setters
    public String getCourseId() { return courseId; }
    public void setCourseId(String courseId) { this.courseId = courseId; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public int getDuration() { return duration; }
    public void setDuration(int duration) { this.duration = duration; }

    public double getBaseFee() { return baseFee; }
    public void setBaseFee(double baseFee) { this.baseFee = baseFee; }

    // Abstract Method
    public abstract double calculateFee();

    // Concrete Method
    public void displayCourseDetails() {
        System.out.println("Course ID: " + courseId);
        System.out.println("Title: " + title);
        System.out.println("Duration: " + duration + " hours");
        System.out.println("Base Fee: $" + baseFee);
    }
}