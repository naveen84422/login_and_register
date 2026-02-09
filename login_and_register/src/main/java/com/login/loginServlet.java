package com.login;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.login.DAO.EmployeeDAO;
import com.login.DAOImpl.EmployeeDAOImpl;
import com.login.models.Employee;

@WebServlet("/callingServlet1")
public class loginServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        resp.setContentType("text/html");
        PrintWriter writer = resp.getWriter();

        String name = req.getParameter("name");
        String password = req.getParameter("password");

        HttpSession session = req.getSession();

        // Get remaining attempts from session
        Integer count = (Integer) session.getAttribute("count");
        if (count == null) {
            count = 3;
        }

        EmployeeDAO dao = new EmployeeDAOImpl();
        Employee emp = dao.viewEmployee(name, password);

        // ✅ Successful login
        if (emp != null) {
            session.removeAttribute("count");
            session.setAttribute("employee", emp); // optional
            writer.println("Hi, " + emp.getName() + " welcome to Home Page");
            return;
        }

        // ❌ Failed login
        count--;
        session.setAttribute("count", count);

        if (count > 0) {
            writer.println("Invalid Username or Password, " + count + " attempts left");
            RequestDispatcher rd = req.getRequestDispatcher("index.html");
            rd.include(req, resp);
        } else {
            writer.println("Hi " + name + ", attempts are over. Contact Admin.");
            session.invalidate(); // end session after max attempts
        }
    }
}
