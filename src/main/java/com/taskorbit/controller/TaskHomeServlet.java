package com.taskorbit.controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

import com.taskorbit.dao.TaskDAO;
import com.taskorbit.model.Task;
 
@WebServlet("/TaskHomeServlet")
public class TaskHomeServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
 
	protected void doGet(HttpServletRequest req, HttpServletResponse resp)
	        throws ServletException, IOException {

	    System.out.println("request came for tasks list!!!!!");

	    // Check whether user is logged in
	    Object user = req.getSession().getAttribute("user");

	    if (user == null) {
	        System.out.println("user is not logged in!!!!!");
	        resp.sendRedirect("login.jsp");
	        return;
	    }

	    TaskDAO taskdao = new TaskDAO();

	    List<Task> allTasks = taskdao.getAllTasks();

	    System.out.println("inTaskListServlet====== ");
	    System.out.println(allTasks);

	    req.setAttribute("allTasks", allTasks);
	    req.setAttribute("user", "Ranga");

	    RequestDispatcher rd =
	            req.getRequestDispatcher("task-home.jsp");

	    rd.forward(req, resp);
	}

}