package com.login.models;

public class Employee {

	String name;
	String email;
	String password;
	String phno;
	String address;
	
	public Employee() {
	}

	public Employee(String name, String email, String password, String phno, String address) {
		super();
		this.name = name;
		this.email = email;
		this.password = password;
		this.phno = phno;
		this.address = address;
	}

	
	public Employee(String name, String password) {
		super();
		this.name = name;
		this.password = password;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getPhno() {
		return phno;
	}

	public void setPhno(String phno) {
		this.phno = phno;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	@Override
	public String toString() {
		return "Employee [name=" + name + ", email=" + email + ", password=" + password + ", phno=" + phno
				+ ", address=" + address + "]";
	}
	
	
}
