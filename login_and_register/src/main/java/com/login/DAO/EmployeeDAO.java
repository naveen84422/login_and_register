package com.login.DAO;

import com.login.models.Employee;

public interface EmployeeDAO {

	void addEmployee(Employee e);
	Employee viewEmployee(String name,String password);
	void updateEmployee(Employee e);
}
