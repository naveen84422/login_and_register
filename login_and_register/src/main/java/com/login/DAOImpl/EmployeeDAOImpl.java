package com.login.DAOImpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.login.DAO.EmployeeDAO;
import com.login.models.Employee;
import com.login.util.DBconnection;

public class EmployeeDAOImpl implements EmployeeDAO{
	
	private String VIEW_EMP = "SELECT * from employee where name=? and password=?;" ;
	private String INSERT = "INSERT into employee(name, email, password, phno, address) values(?,?,?,?,?);  ";
	private String UPDATE = "update employee set password=? where name=? ;";

	@Override
	public void addEmployee(Employee e) {

		try(Connection connection = DBconnection.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(INSERT);)
		{
			preparedStatement.setString(1, e.getName());
			preparedStatement.setString(2, e.getEmail());
			preparedStatement.setString(3, e.getPassword());
			preparedStatement.setString(4, e.getPhno());
			preparedStatement.setString(5, e.getAddress());
			
			int res = preparedStatement.executeUpdate();
			System.out.println(res);
		}
		catch(SQLException e1)
		{
			e1.printStackTrace();
		}
	}

	@Override
	public Employee viewEmployee(String names,String password) {
		
		Employee emp=null;
		try(Connection connection = DBconnection.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(VIEW_EMP);)
		{
			preparedStatement.setString(1, names);
			preparedStatement.setString(2, password);
			
			ResultSet res = preparedStatement.executeQuery();
			
			while(res.next())
			{
				String name = res.getString("name");
				String email = res.getString("email");
				String pass = res.getString("password");
				String phno = res.getString("phno");
				String address = res.getString("address");
				
				emp = new Employee(name, email, pass, phno, address);
			}
			
		}
		catch(SQLException e)
		{
			e.printStackTrace();
		}
		return emp;
	}

	@Override
	public void updateEmployee(Employee e) {

		try(Connection connection = DBconnection.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(UPDATE);)
		{
			preparedStatement.setString(1, e.getPassword());
			
			preparedStatement.setString(2, e.getName());
			preparedStatement.executeUpdate();
		} 
		catch (SQLException e1) {
			e1.printStackTrace();
		}
	}
	
}
