package com.b72.utility;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
	Connection con=null;
	
	public Connection getConnetion() {
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			 con = DriverManager.getConnection("jdbc:mysql://localhost:3306/neeraja", 
					 "root", 
					 "root"
					 );

			
		} catch(Exception e) {
			System.out.println(e);
			
		}
		
		return con;
	}

}
