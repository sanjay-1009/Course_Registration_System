import java.sql.*;

class CourseDAO {

    // View Courses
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

                System.out.println(
                    rs.getInt("course_id") + "\t\t" +
                    rs.getString("course_name") + "\t\t" +
                    rs.getInt("seats_available")
                );
            }

            con.close();

        } catch(Exception e) {

            System.out.println(e);
        }
    }

    // Register Course
    public void registerCourse(int courseId) {

        try {

            Connection con = DBConnection.getConnection();

            String query =
                "UPDATE courses " +
                "SET seats_available = seats_available - 1 " +
                "WHERE course_id = ? AND seats_available > 0";

            PreparedStatement ps =
                con.prepareStatement(query);

            ps.setInt(1, courseId);

            int rows = ps.executeUpdate();

            if(rows > 0) {

                System.out.println(
                    "Registration Successful!"
                );

            } else {

                System.out.println(
                    "No seats available or Invalid Course ID"
                );
            }

            con.close();

        } catch(Exception e) {

            System.out.println(e);
        }
    }

    // Add Seats
    public void addSeats(int courseId, int seatsToAdd) {

        try {

            Connection con = DBConnection.getConnection();

            String query =
                "UPDATE courses " +
                "SET seats_available = seats_available + ? " +
                "WHERE course_id = ?";

            PreparedStatement ps =
                con.prepareStatement(query);

            ps.setInt(1, seatsToAdd);
            ps.setInt(2, courseId);

            int rows = ps.executeUpdate();

            if(rows > 0) {

                System.out.println(
                    "Seats Added Successfully!"
                );

            } else {

                System.out.println(
                    "Invalid Course ID"
                );
            }

            con.close();

        } catch(Exception e) {

            System.out.println(e);
        }
    }

    // Delete Seats
    public void deleteSeats(int courseId, int seatsToDelete) {

        try {

            Connection con = DBConnection.getConnection();

            String query =
                "UPDATE courses " +
                "SET seats_available = seats_available - ? " +
                "WHERE course_id = ? " +
                "AND seats_available >= ?";

            PreparedStatement ps =
                con.prepareStatement(query);

            ps.setInt(1, seatsToDelete);
            ps.setInt(2, courseId);
            ps.setInt(3, seatsToDelete);

            int rows = ps.executeUpdate();

            if(rows > 0) {

                System.out.println(
                    "Seats Deleted Successfully!"
                );

            } else {

                System.out.println(
                    "Not enough seats or Invalid Course ID"
                );
            }

            con.close();

        } catch(Exception e) {

            System.out.println(e);
        }
    }

    // Add New Course
    // Add New Course
public void addCourse(
    int courseId,
    String courseName,
    int seats
) {

    try {

        Connection con = DBConnection.getConnection();

        // Check if Course ID already exists
        String checkQuery =
            "SELECT * FROM courses WHERE course_id = ?";

        PreparedStatement checkPs =
            con.prepareStatement(checkQuery);

        checkPs.setInt(1, courseId);

        ResultSet rs =
            checkPs.executeQuery();

        // If Course ID exists
        if(rs.next()) {

            System.out.println(
                "Course ID Already Exists!"
            );

        } else {

            // Insert new course
            String insertQuery =
                "INSERT INTO courses VALUES (?, ?, ?)";

            PreparedStatement insertPs =
                con.prepareStatement(insertQuery);

            insertPs.setInt(1, courseId);

            insertPs.setString(2, courseName);

            insertPs.setInt(3, seats);

            int rows =
                insertPs.executeUpdate();

            if(rows > 0) {

                System.out.println(
                    "Course Added Successfully!"
                );
            }
        }

        con.close();

    } catch(Exception e) {

        System.out.println(e);
    }
}
    // Delete Course
    public void deleteCourse(int courseId) {

        try {

            Connection con = DBConnection.getConnection();

            String query =
                "DELETE FROM courses WHERE course_id = ?";

            PreparedStatement ps =
                con.prepareStatement(query);

            ps.setInt(1, courseId);

            int rows = ps.executeUpdate();

            if(rows > 0) {

                System.out.println(
                    "Course Deleted Successfully!"
                );

            } else {

                System.out.println(
                    "Invalid Course ID"
                );
            }

            con.close();

        } catch(Exception e) {

            System.out.println(e);
        }
    }
}