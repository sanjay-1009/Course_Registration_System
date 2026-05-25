class Course {
    private int courseId;
    private String courseName;
    private int seatsAvailable;

    // Constructor
    public Course(int courseId, String courseName, int seatsAvailable) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.seatsAvailable = seatsAvailable;
    }

    // Getters
    public int getCourseId() {
        return courseId;
    }

    public String getCourseName() {
        return courseName;
    }

    public int getSeatsAvailable() {
        return seatsAvailable;
    }

    // Register student
    public boolean registerStudent() {
        if (seatsAvailable > 0) {
            seatsAvailable--;
            return true;
        }
        return false;
    }

    // Display course details
    public void displayCourse() {
        System.out.println(courseId + "\t" + courseName + "\t\t" + seatsAvailable);
    }
}