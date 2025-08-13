package com.glory.eventmanagementapp;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;

public class AddEvent extends HttpServlet {
    public void doPost(HttpServletRequest request, HttpServletResponse response)throws IOException, ServletException {
        response.setContentType("text/html");

        PrintWriter rw = response.getWriter();

        String a1 = request.getParameter("EventNo");
        String a2 = request.getParameter("EventName");
        String a3 = request.getParameter("coordinatorName");
        String a4 = request.getParameter("coordinatorNo");
        String a5 = request.getParameter("fee");
        String a6 = request.getParameter("venue");
        String a7 = request.getParameter("date");

        try {
            Class.forName("org.postgresql.Driver");
            String conURL = "jdbc:postgresql://localhost:5432:EventDataBase";
            String username = "postgres";
            String password = "Crunches02";

            Connection con = DriverManager.getConnection(conURL, username, password);

            Statement state = con.createStatement();
            String Qs = "insert into Event values('"+a1+"', '"+a2+"', '"+a3+"', '"+a4+"', '"+a5+"', '"+a6+"', '"+a7+"')";
            ResultSet rs = state.executeQuery(Qs);

            RequestDispatcher rd = request.getRequestDispatcher("CreateEvent.html");
            rd.include(request, response);

            rw.println("<br><center><h3> Event Added </h3></center>");
            System.out.println("Added to database!");
            con.commit();
            con.close();
        } catch (Exception e) {
            System.out.println(e);

        }
    }
}
