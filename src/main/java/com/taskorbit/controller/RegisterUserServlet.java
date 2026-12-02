package com.taskorbit.controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import com.taskorbit.dao.UserDAO;
import com.taskorbit.model.User;
 
@WebServlet("/register")
public class RegisterUserServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
   
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
 	
		System.out.println("request came for register user!!!");

		String username = req.getParameter("username");
		String email = req.getParameter("email");
		String password = req.getParameter("password");
		String role = req.getParameter("role");
		
		
		User user = new User();

		user.setUsername(username);
		user.setEmail(email);
		user.setPassword(password);
		user.setRole(role);
	    
	    
	    System.out.println(user);
	    
	    UserDAO userDAO = new UserDAO();

	    boolean status = userDAO.registerUser(user);
		
		if(status) {
			RequestDispatcher rd = req.getRequestDispatcher("login.jsp");
			rd.forward(req, resp);
		}
		else {
			RequestDispatcher rd = req.getRequestDispatcher("register.jsp");
			rd.forward(req, resp);
		}
	    
	}

}