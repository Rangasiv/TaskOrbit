package com.taskorbit.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.taskorbit.model.User;
import com.taskorbit.util.DBConnection;

public class UserDAO {
	
	 
	
	public boolean registerUser(User user) {
		
		boolean status = false;
		
		try {
			
			DBConnection db = new DBConnection();
			Connection con = db.getConnection(); 
			
			String query = "insert into users(username,email,password,role) values(?,?,?,?)";
			
			PreparedStatement ps = con.prepareStatement(query); 
			
			ps.setString(1, user.getUsername());
			ps.setString(2, user.getEmail());
			ps.setString(3, user.getPassword());
			ps.setString(4, user.getRole());
			
			int n = ps.executeUpdate();
			
			if(n>0) {
				System.out.println("user registered successfully");
				status = true;
			}
		}
		catch(Exception e) {
			System.out.println(e);
		}
		
		return status;
	}
	
	
	public boolean validateUser(User user) {
		
		boolean status = false;
		
		try {
			
			DBConnection db = new DBConnection();
			Connection con = db.getConnection(); 
			
			String query = "select * from users where email=? and password =?";
			
			PreparedStatement ps = con.prepareStatement(query); 
			
			ps.setString(1, user.getEmail());
			ps.setString(2, user.getPassword());
			 
			 ResultSet rs = ps.executeQuery();
			
			while(rs.next()) {
				
				System.out.println("valid user data from user DAO");
				status = true;
			}
		}
		catch(Exception e) {
			System.out.println(e);
		}
		
		return status;
	}
	
	

}