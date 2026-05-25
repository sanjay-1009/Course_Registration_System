class CourseController {

    private Course[] courses;
    private CourseView view;

    // Constructor
    public CourseController(Course[] courses, CourseView view) {
        this.courses = courses;
        this.view = view;
    }

    // Show all courses
    public void showCourses() {
        view.displayCourses(courses);
    }

    // Register for course
    public void registerCourse(int courseId) {

        for (Course c : courses) {

            if (c.getCourseId() == courseId) {

                if (c.registerStudent()) {
                    view.showMessage("Registration Successful!");
                } else {
                    view.showMessage("No seats available.");
                }

                return;
            }
        }

        view.showMessage("Invalid Course ID.");
    }
}