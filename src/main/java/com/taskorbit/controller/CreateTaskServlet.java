package com.taskorbit.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import com.taskorbit.dao.TaskDAO;
import com.taskorbit.model.Task;

@WebServlet("/CreateTaskServlet")
public class CreateTaskServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	 
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
 
		
		System.out.println("request came for create new task!!!");
		String taskName = req.getParameter("taskName");
		int storyPoints =Integer.parseInt(req.getParameter("storyPoints"));
		String assignedTo = req.getParameter("assignedTo");
		String taskDescription = req.getParameter("taskDescription");
		
		
		Task task = new Task(taskName,  taskDescription, storyPoints, assignedTo);
		
		System.out.println(task);
		
		TaskDAO taskdao = new TaskDAO();
		boolean status = taskdao.createTask(task);
		
		if(status) {
			resp.sendRedirect("TaskHomeServlet");
		}
		
		 else {
	            resp.sendRedirect("create-task.jsp");
	            
		 }		
		
	}

}