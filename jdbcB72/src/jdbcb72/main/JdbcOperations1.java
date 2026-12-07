package jdbcb72.main;

import com.b72.model.Stu;

import jdbcb72.DA.DataAccess;

public class JdbcOperations1 {

	public static void main(String[] args) {
		
		try {
			DataAccess da=new DataAccess();
			Stu s=new Stu();
			s.setStname("Ram");
			s.setMarks(99);
		//	 da.insertStu(s);
		//	da.updateByStuId(7, s);
			
		da.	deleteByStudentId(9);
			 da.selectstu();
			
			
		}catch(Exception e) {
			System.out.println(e);
			
		}

	}

}
