package com.taskorbit.controller;

//import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import com.taskorbit.dao.UserDAO;
import com.taskorbit.model.User;
 
@WebServlet("/login")
public class LoginUserServlet extends HttpServlet {
	 
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest req , HttpServletResponse resp ) throws ServletException, IOException {

		System.out.println("request came from login!!!!");
		
		String email = req.getParameter("email");
		String password = req.getParameter("password");
		
		User user = new User();
		
		user.setEmail(email);
		user.setPassword(password);
		
		System.out.println(email+" " +password);
		
		UserDAO userDAO = new UserDAO();
		
		boolean status = userDAO.validateUser(user);
	
		if(status) {
			System.out.println("login successfully!!! ");
			req.getSession().setAttribute("user", user);
			resp.sendRedirect("TaskHomeServlet");
		}
		else {
			resp.sendRedirect("login.jsp");
		}
	}

}