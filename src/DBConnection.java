import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    private static final String URL =
        "jdbc:oracle:thin:@//localhost:1521/orcl";

    private static final String USER = "scott";

    private static final String PASSWORD = "tiger";

    public static Connection getConnection() {

        try {

            Class.forName("oracle.jdbc.driver.OracleDriver");

            Connection con =
                DriverManager.getConnection(URL, USER, PASSWORD);

            return con;

        } catch (Exception e) {

            e.printStackTrace();

            return null;
        }
    }
}