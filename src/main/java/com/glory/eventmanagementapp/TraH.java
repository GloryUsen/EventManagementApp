package com.glory.eventmanagementapp;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;

public class TraH extends HttpServlet {
    public void doGet(HttpServletRequest request, HttpServletResponse response)throws IOException, ServletException {
        response.setContentType("text/html");

        PrintWriter out = response.getWriter();
        out.println("<DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");
        out.println("<title> Transaction Page </title>");
        out.println("<link rel=\"stylesheet\" href=\"Style.css\">");
        out.println("<link href=\"https://fonts.googleapis.com/css2?family=Balsamiq+Sans&display=swap\" rel=\"stylesheet\">");
        out.println("</head>");
        out.println("<body>");

        try {
            Class.forName("org.postgresql.Driver");
            String conURL = "jdbc:postgresql://localhost:5432:EventDataBase";
            String username = "postgres";
            String password = "Crunches02";
            Connection connecting = DriverManager.getConnection(conURL, username, password);

            Statement state = connecting.createStatement();
            ResultSet rs = state.executeQuery("SELECT * FROM card");

            out.println("<center><h1> Transaction Details </h1> </center> ");
            out.println("<div>");

            out.println("<center> ");
            out.println("<table border=1 width=50% height50%>");
            out.println("<tr><th>Event No</tr><th>Event Name</th><th>Name</th><th>Payment Date</th>");

            while (rs.next()){
                String en = rs.getString("enum");
                String re = rs.getString("ename");
                String pd = rs.getString("edate");
                String name = rs.getString("cname");

                out.println("<tr><td>" + en + "</td><td>" + re + "</td><td>" + name +"</td>td>" + pd + "</td></tr>");
            }

            connecting.commit();
            connecting.close();
            out.println("</table>");
            out.println("</h3></center>");
            out.println("</div>");
            out.println("</body>");
            out.println("<html>");


        } catch (Exception exe) {
            System.out.println("Exception caught");

        }
    }
}
