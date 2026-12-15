import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class UserDao {

    public static ResultSet findCustomer(
            Connection connection,
            String customerName) throws SQLException {

        String query =
            "SELECT account_balance FROM user_data WHERE user_name = '"
            + customerName + "'";

        Statement statement = connection.createStatement();

        // SQL INJECTION SINK
        return statement.executeQuery(query);
    }
}
