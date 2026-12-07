package jdbcb72.DA;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.Statement;

public class Operations2PreparedSqlInjection {

	public static void main(String[] args) {
		try {

			Class.forName("com.mysql.cj.jdbc.Driver");

			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/neeraja", "root", "root");

			PreparedStatement ps=con.prepareStatement("insert into stu(stname,marks)values(?,?)");
			ps.setString(1, "Ram");
			ps.setInt(2,100);
			
		int n=	ps.executeUpdate();


			if (n > 0) {
				System.out.println("data inserted sucessfully");

			} else {
				System.out.println("something went wrong");
			}

		} catch (Exception e) {
			System.out.println(e);
		}

	}

}
