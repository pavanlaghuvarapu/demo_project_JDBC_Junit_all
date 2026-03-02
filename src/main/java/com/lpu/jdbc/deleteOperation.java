package com.lpu.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class deleteOperation {
	
//	public static void main(String[] args) {
	 public boolean deleteStudent() {

	        String url = "jdbc:postgresql://localhost:5432/lpu";
	        String user = "postgres";
	        String password = "Pavan@123";

	        try {
	            Class.forName("org.postgresql.Driver");

	            Connection con = DriverManager.getConnection(url, user, password);
	            Statement stm = con.createStatement();

	            int rows = stm.executeUpdate(
	                "delete from student where id = 2"
	            );

	            con.close();
	            return rows > 0;   // ✅ success flag

	        } catch (Exception e) {
	            e.printStackTrace();
	            return false;
	        }
	    }
	
	public static void main(String[] args) {
		
		deleteOperation op = new deleteOperation();
		op.deleteStudent();
		}
}


