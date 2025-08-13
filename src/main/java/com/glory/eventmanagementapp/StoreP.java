package com.glory.eventmanagementapp;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;

public class StoreP extends HttpServlet {
    public void doPost(HttpServletRequest request, HttpServletResponse response)throws IOException, ServletException {


        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

//        // Fetching data from PSignUp.html. Using HTML part to Fetch Data from user only.
//        String up = request.getParameter("PUsername");
//        String pp = request.getParameter("PPassword");
//        String cp = request.getParameter("CPassword");
//        String name = request.getParameter("CName");
//
//        String a1 = up;
//        String a2 = pp;
//        String a3 = cp;
//        String a4 = name;
//
//        if (a2.equalsIgnoreCase(a3)){ // if a2(that is our password == to the confirmed password
//            try {
//                Class.forName("org.postgresql.Driver");
//                String conURL = "jdbc:postgresql://localhost:5432/EventDataBase";
//                String user = "postgres";
//                String password = "Crunches02";
//
//                Connection con = DriverManager.getConnection(conURL, user, password);
//                Statement stmt = con.createStatement();
//
//                String Qs = "insert into plogindetails values ('" +a1+"', '"+a2+"', '"+a4+"')";
//                ResultSet re = stmt.executeQuery(Qs);
//
//                RequestDispatcher rd = request.getRequestDispatcher("Plogin.html");
//                rd.forward(request, response);
//                stmt.close();
//                con.close();
//
//            } catch (Exception exe) {
//                System.out.println(exe);
//            }
//        }
//        else {
//            out.println("<center><h1>!! Please Enter Password And Confirm Password same !! </h1></center>");
//            RequestDispatcher rd = request.getRequestDispatcher("Psignup.html");
//            rd.forward(request, response);
//        }
//


        String username = request.getParameter("PUsername");
        String password = request.getParameter("PPassword");
        String confirmPassword = request.getParameter("CPassword");
        String name = request.getParameter("PName");

        if (password.equalsIgnoreCase(confirmPassword)){
            try {
                Class.forName("org.postgresql.Driver");
                String conURL = "jdbc:postgresql://localhost:5432/EventDataBase";
                String user = "postgres";
                String dbPassword = "Crunches02";

                try(Connection conny = DriverManager.getConnection(conURL, user, dbPassword)) {
                    String sql = "INSERT INTO plogindetails (username, password, name) VALUES (?, ?, ?)";


                    try (PreparedStatement pstmt = conny.prepareStatement(sql)) {

                        pstmt.setString(1, username);
                        pstmt.setString(2, password);
                        pstmt.setString(3, name);
                        pstmt.executeUpdate();
                        conny.close();
                    }
                }

                RequestDispatcher rd = request.getRequestDispatcher("Plogin.html");
                rd.forward(request, response);



                    } catch (Exception e) {
                       e.printStackTrace();
                       out.println("<center><h1>Error occurd: " + e.getMessage() + "</h1></center>");
                    }
        } else {
            out.println("<center><h1> !! Please Enter Password And Confirm Password same !! <h1></center>");
            RequestDispatcher rd = request.getRequestDispatcher("Psignup.html");
            rd.forward(request, response);


        }

    }
}
