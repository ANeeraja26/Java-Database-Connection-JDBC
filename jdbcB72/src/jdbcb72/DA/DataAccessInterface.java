package jdbcb72.DA;

import com.b72.model.Stu;

public interface DataAccessInterface {
	
	public void insertStu(Stu s);
	public void selectstu();
	public void updateByStuId(int stno,Stu s);
	public void deleteByStudentId(int stno);
	



}
