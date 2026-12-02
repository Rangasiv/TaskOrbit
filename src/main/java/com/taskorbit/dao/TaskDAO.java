package com.taskorbit.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.taskorbit.model.Task;
import com.taskorbit.util.DBConnection;

public class TaskDAO {
	
	boolean status = false ;
	
	
	public boolean createTask(Task task) {
		
		try {
		
		DBConnection db = new DBConnection();
		Connection con = db.getConnection();
		
		String query = "INSERT INTO tasks (task_name,task_description,story_points,assigned_to) VALUES(?,?,?,?)";
		PreparedStatement ps = con.prepareStatement(query);
		
		ps.setString(1, task.getTaskName());
		ps.setString(2, task.getTaskDescription());
		ps.setInt(3, task.getStoryPoints());
		ps.setString(4, task.getAssignedTo());
		
		
		int n = ps.executeUpdate();
		
		if (n > 0) {
			System.out.println("task created successfully");
			status = true;
		}
		
		
		
		}
		catch(Exception e) {
			System.out.println(e);
		}
		
		
		return status;
	}
	
	
	
	public Task findTaskById(int taskId) {
 
		Task task = null;

	    try {

	        DBConnection db = new DBConnection();
	        Connection con = db.getConnection();

		    String sql = "select * from tasks where task_id=?";

		     

	        PreparedStatement st = con.prepareStatement(sql);

	        st.setInt(1, taskId);

	        ResultSet rs = st.executeQuery();

	        while (rs.next()) {
	        	
	        	
	        		task = new Task();
	            task.setTaskId(rs.getInt("task_id"));
	            task.setTaskName(rs.getString("task_name"));
	            task.setTaskDescription(rs.getString("task_description"));
	            task.setStoryPoints(rs.getInt("story_points"));
	            task.setAssignedTo(rs.getString("assigned_to"));
	        }

	    } catch (SQLException e) {

	        e.printStackTrace();
	    }

	    return task;
	}

	
	 
	
	
	public boolean editTask(Task task) {

	    boolean status = false;

	    try {

	        DBConnection db = new DBConnection();
	        Connection con = db.getConnection();

	        String query = "UPDATE tasks SET task_name=?, task_description=?, story_points=?, assigned_to=? WHERE task_id=?";

	        PreparedStatement ps = con.prepareStatement(query);

	        ps.setString(1, task.getTaskName());
	        ps.setString(2, task.getTaskDescription());
	        ps.setInt(3, task.getStoryPoints());
	        ps.setString(4, task.getAssignedTo());
	        ps.setInt(5, task.getTaskId());

	        int n = ps.executeUpdate();

	        if (n > 0) {

	            System.out.println("task edited successfully");

	            status = true;
	        }

	    } catch (SQLException e) {

	        e.printStackTrace();
	    }

	    return status;
	}
	
	
	public boolean deleteTaskById(int taskId) {

	    boolean status = false;

	    try {
	        DBConnection db = new DBConnection();
	        Connection con = db.getConnection();

	        String query = "DELETE FROM tasks WHERE task_id=?";

	        PreparedStatement ps = con.prepareStatement(query);

	        ps.setInt(1, taskId);

	        int n = ps.executeUpdate();

	        if (n > 0) {
	            System.out.println("task deleted successfully");
	            status = true;
	        }

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }

	    return status;
	}
	
	
	
	public List<Task> getAllTasks() {
		List<Task> list=new ArrayList<>();
		 
		
		try {
			

			DBConnection db = new DBConnection();
			Connection con = db.getConnection();
			
			String query = "select * from tasks";
			PreparedStatement st = con.prepareStatement(query);
			 
			ResultSet rs = st.executeQuery();
			while (rs.next()) {
				Task task = new Task();//default
               task.setTaskId(rs.getInt("task_id"));
               task.setTaskName(rs.getString("task_name"));
               task.setTaskDescription(rs.getString("task_description"));
               task.setStoryPoints(rs.getInt("story_points"));
               task.setAssignedTo(rs.getString("assigned_to"));
               list.add(task);
			}
			System.out.println("in Task DAO==========");
			System.out.println(list);
			

		} catch (SQLException e) {
			e.printStackTrace();
		}
		

		return list;
	}
}