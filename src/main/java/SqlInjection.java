import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.servlet.http.HttpServletRequest;

public class SqlInjection {

	public static ResultSet doQuery(
			HttpServletRequest request,
			Connection connection) throws SQLException {

		// TAINT SOURCE
		String customerName = request.getParameter("customerName");

		return UserDao.findCustomer(connection, customerName);
	}
}
