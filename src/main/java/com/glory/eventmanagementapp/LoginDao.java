package com.glory.eventmanagementapp;

import java.sql.*;

public class LoginDao {
    public static boolean validate(String User_name, String pass_word){
        boolean status = false;

        try {
            Class.forName("org.postgresql.Driver");
            Connection con = DriverManager.getConnection("jdbc:postgresql://localhost:5432:EventDataBase");
            PreparedStatement prep = con.prepareStatement("SELECT * FROM plogindetails WHERE ");
            prep.setString(1, User_name);
            prep.setString(2, pass_word);
            ResultSet rs = prep.executeQuery();
            status = rs.next();
            con.close();
        } catch (Exception e) {
            System.out.println(e);

        }
        return status;
    }
}
