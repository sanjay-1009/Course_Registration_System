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

            System.out.println("1. View Courses");
            System.out.println("2. Register Course");
            System.out.println("3. Add Seats");
            System.out.println("4. Delete Seats");
            System.out.println("5. Add New Course");
            System.out.println("6. Delete Course");
            System.out.println("7. Exit");

            System.out.print(
                "Enter Choice : "
            );

            choice = sc.nextInt();

            switch(choice) {

                case 1:

                    dao.viewCourses();

                    break;

                case 2:

                    System.out.print(
                        "Enter Course ID : "
                    );

                    int regId = sc.nextInt();

                    dao.registerCourse(regId);

                    dao.viewCourses();

                    break;

                case 3:

                    System.out.print(
                        "Enter Course ID : "
                    );

                    int addId = sc.nextInt();

                    System.out.print(
                        "Enter Seats To Add : "
                    );

                    int addSeats = sc.nextInt();

                    dao.addSeats(addId, addSeats);

                    dao.viewCourses();

                    break;

                case 4:

                    System.out.print(
                        "Enter Course ID : "
                    );

                    int delSeatId = sc.nextInt();

                    System.out.print(
                        "Enter Seats To Delete : "
                    );

                    int delSeats = sc.nextInt();

                    dao.deleteSeats(
                        delSeatId,
                        delSeats
                    );

                    dao.viewCourses();

                    break;

                case 5:

                    System.out.print(
                        "Enter Course ID : "
                    );

                    int newId = sc.nextInt();

                    sc.nextLine();

                    System.out.print(
                        "Enter Course Name : "
                    );

                    String name = sc.nextLine();

                    System.out.print(
                        "Enter Seats : "
                    );

                    int seats = sc.nextInt();

                    dao.addCourse(
                        newId,
                        name,
                        seats
                    );

                    dao.viewCourses();

                    break;

                case 6:

                    System.out.print(
                        "Enter Course ID : "
                    );

                    int deleteId = sc.nextInt();

                    dao.deleteCourse(deleteId);

                    dao.viewCourses();

                    break;

                case 7:

                    System.out.println(
                        "Thank You!"
                    );

                    break;

                default:

                    System.out.println(
                        "Invalid Choice"
                    );
            }

        } while(choice != 7);

        sc.close();
    }
}