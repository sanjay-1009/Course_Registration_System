import java.sql.Connection;
import java.sql.DriverManager;

class DBConnection {

    static Connection getConnection() {

        Connection con = null;

        try {

            con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/course_db",
                "root",
                "admin"
            );

        } catch (Exception e) {
            System.out.println(e);
        }

        return con;
    }
}