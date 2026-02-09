package com.login;

import java.io.IOException;
import java.io.PrintWriter;

import com.login.DAO.EmployeeDAO;
import com.login.DAOImpl.EmployeeDAOImpl;
import com.login.models.Employee;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/callingUpdatePassword")
public class updateServlet extends HttpServlet{
	
	@Override
	protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
resp.setContentType("text/html");
		
		String name = req.getParameter("name");
		String password = req.getParameter("password");
		
		Employee e = new Employee(name, password);
		
		EmployeeDAO edao = new EmployeeDAOImpl();
		edao.updateEmployee(e);
		PrintWriter writer=resp.getWriter();
		writer.println("Hi, "+name+" update successfull");
		
		RequestDispatcher rd = req.getRequestDispatcher("index.html");
		rd.include(req, resp);
	}
}
