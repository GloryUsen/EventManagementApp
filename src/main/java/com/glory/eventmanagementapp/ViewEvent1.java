package com.glory.eventmanagementapp;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class ViewEvent1 extends HttpServlet {
    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<html>");
        out.println("<head>");
        out.println("<title>Event  Page</title>");
        out.println("<link rel=\"stylesheet\" href=\"total.css\">");
        out.println("<link href=\"https://fonts.googleapis.com/css2?family=Balsamiq+Sans&display=swap\" rel=\"stylesheet\">");
        out.println("</head>");
        out.println("<body>");

        try {
            Class.forName("org.postgresql.Driver");
            String conURL = "jdbc:postgresql://localhost:5432:EventDataBase";
            String username = "postgres";
            String password = "Crunches02";
            Connection connection = DriverManager.getConnection(conURL, username, password);

            response.setContentType("text/html");
            Statement statement = connection.createStatement();
            ResultSet rp = statement.executeQuery("SELECT * FROM event");

            out.println("<center><h1>Event Details</h1></center>");
            out.println("<br>");
            out.println("<div>");

            out.println("<center>");
            out.println("<table border = 1 width=50% height=50%>");
            out.println("<tr><th>EventNumber</th><th>EventName</th><th>Coordinator</th><th>Coordinator Contact</th><th>Fees</th><th>Venue</th><th>Date</th>");



            while (rp.next())
            {
                String n = rp.getString("enum");
                String nm = rp.getString("ename");
                String co = rp.getString("coord");
                String cono = rp.getString("coordnum");
                String f = rp.getString("fee");
                String v = rp.getString("venue");
                String d = rp.getString("edate");
                out.println("<tr><td>" + n + "</td><td>" + nm + "</td><td>" + co + "</td><td>" + cono + "</td><td>" + f + "</td><td>" + v + "</td><td>" + d + "</td></tr>");
            }


            connection.commit();
            out.close();
            out.println("</table>");
            out.println("</center>");
            out.print("</body>");
            out.print("</html>");


        } catch (Exception exe) {
            System.out.println("Exception caught" + exe);
        }
    }
}




