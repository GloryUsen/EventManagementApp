package com.glory.eventmanagementapp;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;

public class Register extends HelloServlet{

    public void doPost(HttpServletRequest request, HttpServletResponse response)throws IOException, ServletException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String a1 = request.getParameter("cardno");
        String a2 = request.getParameter("edate");
        String a3 = request.getParameter("enum");
        String a4 = request.getParameter("ename");
        String a5 = request.getParameter("cname");
        String a6 = request.getParameter("cvv");

        try {
            Class.forName("org.postgresql.Driver");
            //Connection conny = DriverManager.getConnection("jdbc:postgresql://localhost:5432:EventDataBase");
           // PreparedStatement prepared = conny.prepareStatement("")
            String conURL = "jdbc:postgresql://localhost:5432:EventDataBase";
            String user = "postgres";
            String password = "Crunches02";
            Connection connect = DriverManager.getConnection(conURL, user, password);
            Statement stmt = connect.createStatement();

            String Qs = "INSERT into card values('"+a1+", '"+a2+"', '"+a3+"', '"+a4+"' '"+a5+"', '"+a6+"')";
            ResultSet rs = stmt.executeQuery(Qs);
            connect.commit();
            connect.close();
            RequestDispatcher rd = request.getRequestDispatcher("Payment.html");
            rd.forward(request, response);
        } catch (Exception e) {
            System.out.println("Exception caught" +e);

        }
        }

    }
