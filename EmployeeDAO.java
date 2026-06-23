package in.kce.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import in.kce.bean.Employee;
import in.kce.util.DBUtil;

public class EmployeeDAO {
	private ArrayList<Employee> list;
	//Store Employee
	public boolean saveEmployee(Employee employee) {
		//
		Connection connection=DBUtil.getConnection();
		String query="INSERT INTO employee (EmpId, EmpName, Designation) VALUES (?, ?, ?)";
		try {
			PreparedStatement preparedStatement=connection.prepareStatement(query);
			preparedStatement.setInt(1, employee.getEmpId());
			preparedStatement.setString(2, employee.getEmpName());
			preparedStatement.setString(3, employee.getDesignation());
			int row=preparedStatement.executeUpdate();
			if(row>=1) {
				return true;
			}
				
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return false;
		}
	//update Employee
	public boolean updateEmployee(Employee employee) {

		Connection connection=DBUtil.getConnection();
		 String query = "UPDATE employee SET EmpName = ?,  Designation = ? WHERE EmpId = ?";
	        try  {
	        	PreparedStatement preparedStatement = connection.prepareStatement(query);
	            
	        	preparedStatement.setString(1,employee.getEmpName());
	        	preparedStatement.setString(2,employee.getDesignation());
	        	preparedStatement.setInt(3, employee.getEmpId());
	        	int row=preparedStatement.executeUpdate();
				if(row>=1) {
					return true;
				}
			} catch (SQLException e) {
				e.printStackTrace();
			}
			return false;
			}
	//delete Employee
	
	public boolean deleteEmployee(int empId) {
		Connection connection=DBUtil.getConnection();
		 String query = "DELETE FROM employee WHERE EmpId = ?";
		 try  {
	        	PreparedStatement preparedStatement = connection.prepareStatement(query);
	        	preparedStatement.setInt(1, empId); 
	        	int row = preparedStatement.executeUpdate();
	            return row>0;
		    } catch (SQLException e) {
		        e.printStackTrace();
		        return false;
		    }
		}
	//fetch one employee
	public Employee getEmployee(int empId) {
		Connection connection=DBUtil.getConnection();
		String query = "SELECT EmpId, EmpName, Designation FROM employee WHERE EmpId = ?";
		try{
			PreparedStatement preparedStatement = connection.prepareStatement(query);
			preparedStatement.setInt(1, empId);  
    	ResultSet rs=preparedStatement.executeQuery();
		 while (rs.next()) {
			 Employee emp=new Employee();
             emp = new Employee();
             emp.setEmpId(rs.getInt(1));
             emp.setEmpName(rs.getString(2));
             emp.setDesignation(rs.getString(3));
             return emp;
            }
         } 
		catch (SQLException e) {
         e.printStackTrace();
     }
       return null; 
 
}
	//fetch all employees
	public ArrayList<Employee> getAllEmployees(){
		Connection connection=DBUtil.getConnection();
		String query = "SELECT * FROM employee ";
		ArrayList<Employee> al = new ArrayList <Employee>();
		try{
			PreparedStatement preparedStatement = connection.prepareStatement(query);
			ResultSet rs=preparedStatement.executeQuery();
			 while (rs.next()) {
				 Employee emp=new Employee();
	             emp = new Employee();
	             emp.setEmpId(rs.getInt(1));
	             emp.setEmpName(rs.getString(2));
	             emp.setDesignation(rs.getString(3));
	             al.add(emp);
	            }
	         } 
		catch (SQLException e) {
	         e.printStackTrace();
	     }
		
		return al;
	}
}
