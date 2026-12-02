package com.taskorbit.controller;

import java.io.IOException;

import com.taskorbit.dao.TaskDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
 
@WebServlet("/DeleteTaskServlet")
public class DeleteTaskServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
 
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		  System.out.println("request came for delete task!!!!!");

	        int taskId = Integer.parseInt(req.getParameter("taskId"));

	        TaskDAO taskdao = new TaskDAO();

	        boolean status = taskdao.deleteTaskById(taskId);

	        if (status) {
	            System.out.println("task deleted successfully");
	        } else {
	            System.out.println("task delete failed");
	        }

	        resp.sendRedirect("TaskHomeServlet");
	    }
	}