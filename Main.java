import java.util.Scanner;

class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        CourseDAO dao = new CourseDAO();

        int choice;

        do {

            System.out.println(
                "\n===== Course Registration System ====="
            );

            System.out.println(
                "1. View Courses"
            );

            System.out.println(
                "2. Register Course"
            );

            System.out.println(
                "3. Add Seats"
            );

            System.out.println(
                "4. Exit"
            );

            System.out.print(
                "Enter Choice : "
            );

            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    dao.viewCourses();

                    break;

                case 2:

                    System.out.print(
                        "Enter Course ID : "
                    );

                    int registerId =
                        sc.nextInt();

                    dao.registerCourse(
                        registerId
                    );

                    System.out.println(
                        "\nUpdated Courses:"
                    );

                    dao.viewCourses();

                    break;

                case 3:

                    System.out.print(
                        "Enter Course ID : "
                    );

                    int courseId =
                        sc.nextInt();

                    System.out.print(
                        "Enter Seats To Add : "
                    );

                    int seats =
                        sc.nextInt();

                    dao.addSeats(
                        courseId,
                        seats
                    );

                    System.out.println(
                        "\nUpdated Courses:"
                    );

                    dao.viewCourses();

                    break;

                case 4:

                    System.out.println(
                        "Thank You!"
                    );

                    break;

                default:

                    System.out.println(
                        "Invalid Choice"
                    );
            }

        } while (choice != 4);

        sc.close();
    }
}