package jdbcb72.DA;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class JdbcTask1 {

	public static void main(String[] args) {

		try {

			Class.forName("com.mysql.cj.jdbc.Driver");

			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/neeraja", "root", "root");

			PreparedStatement ps = con.prepareStatement("select * from employee10 where  salary>=? and salary<=?");

			ps.setInt(1, 20000);
			ps.setInt(2, 50000);

			ResultSet rs = ps.executeQuery();

			while (rs.next()) {
				System.out.println(rs.getInt(1));
			}

			con.close();

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
