import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    static Connection con;

    public static Connection getConnection() {

        try {

            String url = "jdbc:mysql://localhost:3306/bankdb";
            String username = "root";
            String password = "admin";

            Class.forName("com.mysql.cj.jdbc.Driver");

            con = DriverManager.getConnection(url, username, password);

        } catch(Exception e) {
            System.out.println(e);
        }

        return con;
    }
}