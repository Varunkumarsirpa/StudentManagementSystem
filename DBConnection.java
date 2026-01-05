import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
    public static Connection getConnection() {
        try {
            return DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/student_db", // XAMPP MySQL port
                "root", // XAMPP default username
                ""      // XAMPP default password is empty
            );
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
