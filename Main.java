import java.util.Scanner;

class Main {

    public static void main(String[] args) {

        // Create courses
        Course[] courses = {
            new Course(101, "Java", 3),
            new Course(102, "Python", 2),
            new Course(103, "Web Development", 1)
        };

        // MVC objects
        CourseView view = new CourseView();
        CourseController controller = new CourseController(courses, view);

        Scanner sc = new Scanner(System.in);

        int choice;

        do {

            System.out.println("\n===== Course Registration System =====");
            System.out.println("1. View Courses");
            System.out.println("2. Register Course");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    controller.showCourses();
                    break;

                case 2:
                    System.out.print("Enter Course ID: ");
                    int id = sc.nextInt();

                    controller.registerCourse(id);
                    break;

                case 3:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }

        } while (choice != 3);

        sc.close();
    }
}