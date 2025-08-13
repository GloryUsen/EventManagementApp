package com.glory.eventmanagementapp;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

public class VaPa extends HelloServlet{
    public void doPost(HttpServletRequest request, HttpServletResponse response)throws IOException, ServletException{

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        // Fetching the data from HTML form

        String n = request.getParameter("PaUsername");
        String p = request.getParameter("PaPassword");

        if (LoginDao.validate(n, p)){
            RequestDispatcher rd = request.getRequestDispatcher("ParticipantEvent.html");

            rd.forward(request, response);

        }
        else {
            out.println("<center><h1> Sorry username or password is incorrect</h1></center>");
            RequestDispatcher rd = request.getRequestDispatcher("Plogin.html");
            rd.include(request, response);
        }

        out.close();

    }


}
