import java.sql.*;

class CourseDAO {

    // View all courses
    public void viewCourses() {

        try {

            Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM courses";

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(query);

            System.out.println("\n===== Available Courses =====");

            System.out.println(
                "Course ID\tCourse Name\t\tSeats"
            );

            while (rs.next()) {

                int id = rs.getInt("course_id");

                String name =
                    rs.getString("course_name");

                int seats =
                    rs.getInt("seats_available");

                System.out.println(
                    id + "\t\t" +
                    name + "\t\t" +
                    seats
                );
            }

            con.close();

        } catch (Exception e) {

            System.out.println("Error : " + e);
        }
    }

    // Register for course
    public void registerCourse(int courseId) {

        try {

            Connection con = DBConnection.getConnection();

            // Check seats
            String checkQuery =
                "SELECT seats_available " +
                "FROM courses " +
                "WHERE course_id = ?";

            PreparedStatement checkPs =
                con.prepareStatement(checkQuery);

            checkPs.setInt(1, courseId);

            ResultSet rs =
                checkPs.executeQuery();

            if (rs.next()) {

                int seats =
                    rs.getInt("seats_available");

                // Seats available
                if (seats > 0) {

                    String updateQuery =
                        "UPDATE courses " +
                        "SET seats_available = " +
                        "seats_available - 1 " +
                        "WHERE course_id = ?";

                    PreparedStatement updatePs =
                        con.prepareStatement(updateQuery);

                    updatePs.setInt(1, courseId);

                    int rows =
                        updatePs.executeUpdate();

                    if (rows > 0) {

                        System.out.println(
                            "Registration Successful!"
                        );
                    }

                } else {

                    System.out.println(
                        "No seats available."
                    );
                }

            } else {

                System.out.println(
                    "Invalid Course ID."
                );
            }

            con.close();

        } catch (Exception e) {

            System.out.println("Error : " + e);
        }
    }

    // Add seats using stored procedure
    public void addSeats(
        int courseId,
        int seatsToAdd
    ) {

        try {

            Connection con = DBConnection.getConnection();

            CallableStatement cs =
                con.prepareCall(
                    "{CALL AddSeats(?, ?)}"
                );

            cs.setInt(1, courseId);

            cs.setInt(2, seatsToAdd);

            cs.executeUpdate();

            System.out.println(
                "Seats Added Successfully!"
            );

            con.close();

        } catch (Exception e) {

            System.out.println("Error : " + e);
        }
    }
}