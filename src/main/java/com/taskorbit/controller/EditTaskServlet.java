package com.taskorbit.controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import com.taskorbit.dao.TaskDAO;
import com.taskorbit.model.Task;
 
@WebServlet("/EditTaskServlet")
public class EditTaskServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
 
	 protected void doGet(HttpServletRequest req, HttpServletResponse resp)
	            throws ServletException, IOException {

	        System.out.println("request came for edit task!!!!!");

	        int taskId = Integer.parseInt(req.getParameter("taskId"));

	        TaskDAO taskdao = new TaskDAO();

	        Task task = taskdao.findTaskById(taskId);

	        req.setAttribute("task", task);

	        RequestDispatcher rd =
	                req.getRequestDispatcher("EditTask.jsp");

	        rd.forward(req, resp);
	    }
	 
	  @Override
	    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
	            throws ServletException, IOException {

	        System.out.println("request came for update task!!!!!");

	        int taskId = Integer.parseInt(req.getParameter("taskId"));

	        String taskName = req.getParameter("taskName");

	        String taskDescription =
	                req.getParameter("taskDescription");

	        int storyPoints =
	                Integer.parseInt(req.getParameter("storyPoints"));

	        String assignedTo =
	                req.getParameter("assignedTo");


	        Task task = new Task(
	                taskName,
	                taskDescription,
	                storyPoints,
	                assignedTo
	        );

	        task.setTaskId(taskId);

	        System.out.println(task);


	        TaskDAO taskdao = new TaskDAO();

	        boolean status = taskdao.editTask(task);


	        if (status) {

	            System.out.println("task updated successfully");

	            resp.sendRedirect("TaskHomeServlet");

	        } else {

	            System.out.println("task update failed");

	            resp.sendRedirect("TaskHomeServlet");
	        }
	    }
	}