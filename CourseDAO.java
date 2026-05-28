import java.sql.*;

class CourseDAO {

    public void viewCourses() {

        try {

            Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM courses";

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(query);

            System.out.println("\nAvailable Courses");

            while (rs.next()) {

                System.out.println(
                    rs.getInt("course_id") + " " +
                    rs.getString("course_name") + " " +
                    rs.getInt("seats_available")
                );
            }

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}