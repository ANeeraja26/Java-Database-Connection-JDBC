package jdbcb72.DA;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class JdbcOperations {

	public static void main(String[] args) {
		try {
		
		// loading/registering the driver
		
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		
		// connection establishment
	Connection con=	DriverManager.getConnection("jdbc:mysql://localhost:3306/neeraja","root","root");
		
		
		// statements
		Statement st=con.createStatement();
		
		// execute and result
		
		int n=st.executeUpdate("insert into stu(stname,marks) values('Neeraja',100)");
		
	if(n>0) {
		System.out.println("data inserted sucessfully");
		
	}else {			
		System.out.println("something went wrong");		
		}
		
		
		// close the connection

	}
		catch(Exception e) {
			System.out.println(e);
		}

}
}
