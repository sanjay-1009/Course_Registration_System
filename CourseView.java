class CourseView {

    // Display all courses
    public void displayCourses(Course[] courses) {
        System.out.println("\nAvailable Courses");
        System.out.println("ID\tCourse Name\tSeats");

        for (Course c : courses) {
            c.displayCourse();
        }
    }

    // Display registration result
    public void showMessage(String msg) {
        System.out.println(msg);
    }
}