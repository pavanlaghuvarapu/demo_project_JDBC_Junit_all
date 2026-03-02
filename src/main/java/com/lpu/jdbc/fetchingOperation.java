package com.lpu.jdbc;

//import java.beans.Statement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class fetchingOperation {
	
	public boolean fetch() {
		String url = "jdbc:postgresql://localhost:5432/lpu";
		String user = "postgres";
		String pass = "Pavan@123";
		
		try {
			
			Class.forName("org.postgresql.Driver");
			Connection con = DriverManager.getConnection(url,user,pass);
//			Statement st = con.createStatement();
			Statement stm = con.createStatement();
//			int rows = stm.executeQuery("select * from student);
			ResultSet rs = stm.executeQuery(
	                "SELECT * FROM student " 
	            );

	            while (rs.next()) {
	                // fetching columns
	                int sid = rs.getInt("id");
	                String name = rs.getString("name");
	                double marks = rs.getDouble("marks");
//	                double percentage = rs.getDouble("percentage");
	                double phno = rs.getLong("phno");

	                System.out.println(sid + " " + name + " " + marks);

	                con.close();
	                return true;   // ✅ record found
	            }
			
			con.close();
			return false;
			
			
			
			
			
		}catch(Exception e) {
			e.printStackTrace();
			return false;
		}
	}
	public static void main(String[] args) {
		fetchingOperation fo = new fetchingOperation();
		fo.fetch();
	}

}
