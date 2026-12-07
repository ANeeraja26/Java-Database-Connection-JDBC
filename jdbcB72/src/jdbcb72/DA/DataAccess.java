package jdbcb72.DA;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.b72.model.Stu;
import com.b72.utility.DBConnection;

public class DataAccess implements DataAccessInterface {
	Connection con = null;

	DBConnection db = new DBConnection();

	public void insertStu(Stu s) {
		try {
			con = db.getConnetion();
			PreparedStatement ps = con.prepareStatement("insert into stu(stname,marks)values(?,?)");

			ps.setString(1, s.getStname());

			ps.setInt(2, s.getMarks());
			int n = ps.executeUpdate();
			if (n > 0) {
				System.out.println(n + "rows affected");

			} else {
				System.out.println("something went wrong");

			}

		} catch (Exception e) {
			System.out.println(e);

		}

	}

	public void selectstu() {

		try {
			con = db.getConnetion();
			PreparedStatement ps = con.prepareStatement("Select * from stu");
			ResultSet rs = ps.executeQuery();

			while (rs.next()) {
				System.out.println(rs.getInt(1) + ":" + rs.getString(2) + ":" + rs.getInt(3));
			}

		} catch (Exception e) {
			System.out.println(e);

		}
	}

	public void updateByStuId(int stno, Stu s) {
		try {
			con = db.getConnetion();
			PreparedStatement ps = con.prepareStatement("Select * from stu where stno=?");
			ps.setInt(1, stno);
			ResultSet rs = ps.executeQuery();
			int count = 0;
			while (rs.next()) {
				count++;

			}

			if (count > 0) {
				PreparedStatement ps1 = con.prepareStatement("update stu set stname=?,marks=? where stno=?");
				ps1.setString(1, s.getStname());
				ps1.setInt(2, s.getMarks());
				ps1.setInt(3, stno);
				int n = ps1.executeUpdate();
				if (n > 0) {
					System.out.println(n + " rows affected");

				} else {
					System.out.println("something went wrong");
				}

			} else {
				System.out.println("given stno not found");
			}

		} catch (Exception e) {
			System.out.println(e);

		}

	}
	
	public void deleteByStudentId(int stno) {
		
		try {
			con = db.getConnetion();
			PreparedStatement ps = con.prepareStatement("Select * from stu where stno=?");
			ps.setInt(1, stno);
			ResultSet rs = ps.executeQuery();
			int count = 0;
			while (rs.next()) {
				count++;

			}

			if (count > 0) {
				PreparedStatement ps1 = con.prepareStatement("delete from  stu  where stno=?");
			
				ps1.setInt(1, stno);
				int n = ps1.executeUpdate();
				if (n > 0) {
					System.out.println(n + " rows affected");

				} else {
					System.out.println("something went wrong");
				}

			} else {
				System.out.println("given stno not found");
			}

		} catch (Exception e) {
			System.out.println(e);

		}

	}

		
	}



