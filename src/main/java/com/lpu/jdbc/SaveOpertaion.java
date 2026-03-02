package com.lpu.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

public class SaveOpertaion {

    public boolean insertStudent() {

        String url = "jdbc:postgresql://localhost:5432/lpu";
        String user = "postgres";
        String password = "Pavan@123";

        try {
            Class.forName("org.postgresql.Driver");

            Connection con = DriverManager.getConnection(url, user, password);
            Statement stm = con.createStatement();
//            PreparedStatement ps = con.prepareStatement("insert into student values(?,?,?,?)");
//            ps.setInt(1,5);
//            ps.setString(2, "deva");
//            ps.setLong(3,26262L);
//            ps.setDouble(4, 92.0);
            
            //
//            ps.execute();
//            int rows = ps.executeUpdate();

            

            int rows = stm.executeUpdate(
                "insert into student values(2,'pavan',9912,95.5)"
            );

            con.close();
            return rows > 0;   // ✅ success flag

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // main just calls the method
    public static void main(String[] args) {
        SaveOpertaion op = new SaveOpertaion();
        op.insertStudent();
    }
}
