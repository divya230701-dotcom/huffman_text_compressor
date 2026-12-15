
import java.sql.Connection;

public class TestConnection {

    public static void main(String[] args) {

        try (Connection connection =
                     DatabaseConnection.getConnection()) {

            System.out.println("================================");
            System.out.println(" MYSQL DATABASE CONNECTED!");
            System.out.println("================================");

        } catch (Exception e) {
            System.out.println("Database connection failed!");
            e.printStackTrace();
        }
    }
}
