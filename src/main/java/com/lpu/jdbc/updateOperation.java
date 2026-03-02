package com.lpu.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class updateOperation {
	
//	public static void main(String[] args) {
	public boolean update() {
		String url = "jdbc:postgresql://localhost:5432/lpu";
		String user = "postgres";
		String pass = "Pavan@123";
		
		
		
		try {
			
			//step-1
			Class.forName("org.postgresql.Driver");
			
			 //step-2
			Connection con = DriverManager.getConnection(url,user,pass);
			
			//step-3 
			Statement stm = con.createStatement();
			
			int rows = stm.executeUpdate("update  student set name = 'amma'  where id = 1");
			
			con.close();
			return rows>0;
			
			
			
			
			
			
			
			
			
			
			
			
			
		} catch (ClassNotFoundException  | SQLException e) {
			e.printStackTrace();
			return false;
		}
	}
	public static void main(String[] args) {
		
		updateOperation op = new updateOperation();
		op.update();
	}

}
